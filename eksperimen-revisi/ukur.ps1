<#
  ukur.ps1 - pengukuran satu test suite (JaCoCo + Surefire + PIT)

  Contoh:
    powershell -ExecutionPolicy Bypass -File .\ukur.ps1 -ProjectDir .\run\petclinic_run1 -Label petclinic_run1 -PomFile .\pom\pom-petclinic.xml
    powershell -ExecutionPolicy Bypass -File .\ukur.ps1 -ProjectDir .\run\petclinic_bawaan -Label petclinic_bawaan -PomFile .\pom\pom-petclinic.xml

  Yang dilakukan:
    1. Membandingkan dependency di pom proyek dengan pom pengukuran. Kalau proyek punya
       dependency yang tidak ada di pom pengukuran, skrip BERHENTI supaya dependency itu
       ditambahkan dulu ke pom pengukuran (agar semua sumber diukur dengan pom yang sama).
    2. Menyimpan pom proyek sebagai pom.agen.xml di folder hasil, lalu memasang pom pengukuran.
    3. mvn clean test  -> jacoco.csv, jacoco.xml, laporan Surefire
    4. mvn clean test-compile pitest:mutationCoverage -> mutations.xml (clean wajib: build
       inkremental petclinic bisa gagal compile setelah OpenAPI generator berjalan ulang)
    5. Menyalin src/test dan TEST_PROGRESS.md, lalu mencatat lingkungan dan durasi.

  Hasil: <HasilDir>\<Label>\
#>
param(
    [Parameter(Mandatory = $true)] [string] $ProjectDir,
    [Parameter(Mandatory = $true)] [string] $Label,
    [Parameter(Mandatory = $true)] [string] $PomFile,
    [string] $HasilDir = ".\hasil",
    [switch] $LewatiPit
)

$ErrorActionPreference = "Stop"

function Get-DepKeys([string] $path) {
    [xml] $x = Get-Content -Raw -LiteralPath $path
    $ns = New-Object System.Xml.XmlNamespaceManager($x.NameTable)
    $ns.AddNamespace("m", "http://maven.apache.org/POM/4.0.0")
    $nodes = $x.SelectNodes("/m:project/m:dependencies/m:dependency", $ns)
    $keys = @()
    foreach ($n in $nodes) {
        $g = $n.SelectSingleNode("m:groupId", $ns).InnerText.Trim()
        $a = $n.SelectSingleNode("m:artifactId", $ns).InnerText.Trim()
        $keys += "$($g):$($a)"
    }
    return $keys
}

function Invoke-Maven([string] $argsLine, [string] $logFile) {
    $mulai = Get-Date
    & cmd /c "mvn $argsLine > `"$logFile`" 2>&1"
    $kode = $LASTEXITCODE
    $selesai = Get-Date
    return [pscustomobject]@{
        Kode   = $kode
        Mulai  = $mulai.ToString("yyyy-MM-dd HH:mm:ss")
        Detik  = [math]::Round(($selesai - $mulai).TotalSeconds, 1)
    }
}

$ProjectDir = (Resolve-Path -LiteralPath $ProjectDir).Path
$PomFile    = (Resolve-Path -LiteralPath $PomFile).Path
if (-not (Test-Path -LiteralPath $HasilDir)) { New-Item -ItemType Directory -Path $HasilDir | Out-Null }
$out = Join-Path (Resolve-Path -LiteralPath $HasilDir).Path $Label
if (Test-Path -LiteralPath $out) {
    Write-Host "Folder hasil $out sudah ada. Pakai label lain atau pindahkan folder itu dulu." -ForegroundColor Red
    exit 1
}
New-Item -ItemType Directory -Path $out | Out-Null

$pomProyek = Join-Path $ProjectDir "pom.xml"

# 1. Cek dependency
$depProyek = Get-DepKeys $pomProyek
$depUkur   = Get-DepKeys $PomFile
$kurang = $depProyek | Where-Object { $depUkur -notcontains $_ }
if ($kurang) {
    Write-Host "Pom proyek punya dependency yang TIDAK ada di pom pengukuran:" -ForegroundColor Yellow
    $kurang | ForEach-Object { Write-Host "  - $_" }
    Write-Host "Tambahkan dependency itu ke $PomFile (scope test), lalu ukur ulang SEMUA sumber dengan pom yang sama." -ForegroundColor Yellow
    Copy-Item -LiteralPath $pomProyek -Destination (Join-Path $out "pom.agen.xml")
    $kurang | Set-Content -LiteralPath (Join-Path $out "DEPENDENCY_KURANG.txt")
    exit 2
}

# 2. Pasang pom pengukuran
Copy-Item -LiteralPath $pomProyek -Destination (Join-Path $out "pom.agen.xml")
Copy-Item -LiteralPath $PomFile -Destination $pomProyek -Force

Push-Location -LiteralPath $ProjectDir
try {
    # 3. Test + JaCoCo + Surefire
    Write-Host "[$Label] mvn clean test ..." -ForegroundColor Cyan
    $test = Invoke-Maven "-B clean test -Dmaven.test.failure.ignore=true" (Join-Path $out "log-test.txt")
    Write-Host "  selesai dalam $($test.Detik) detik, kode keluar $($test.Kode)"

    $jacocoDir = Join-Path $ProjectDir "target\site\jacoco"
    foreach ($f in @("jacoco.csv", "jacoco.xml")) {
        $p = Join-Path $jacocoDir $f
        if (Test-Path -LiteralPath $p) { Copy-Item -LiteralPath $p -Destination $out }
        else { Write-Host "  PERINGATAN: $f tidak ditemukan" -ForegroundColor Yellow }
    }
    $sf = Join-Path $ProjectDir "target\surefire-reports"
    if (Test-Path -LiteralPath $sf) {
        $sfOut = Join-Path $out "surefire"
        New-Item -ItemType Directory -Path $sfOut | Out-Null
        Get-ChildItem -LiteralPath $sf -Filter "TEST-*.xml" | Copy-Item -Destination $sfOut
    }

    # 4. PIT
    $pit = $null
    if (-not $LewatiPit) {
        Write-Host "[$Label] mvn clean test-compile pitest:mutationCoverage ..." -ForegroundColor Cyan
        $pit = Invoke-Maven "-B clean test-compile org.pitest:pitest-maven:mutationCoverage" (Join-Path $out "log-pit.txt")
        Write-Host "  selesai dalam $($pit.Detik) detik, kode keluar $($pit.Kode)"
        $m = Join-Path $ProjectDir "target\pit-reports\mutations.xml"
        if (Test-Path -LiteralPath $m) { Copy-Item -LiteralPath $m -Destination $out }
        else { Write-Host "  PERINGATAN: mutations.xml tidak ditemukan, cek log-pit.txt" -ForegroundColor Yellow }
    }

    # 5. Salin kode test dan catatan agen
    $st = Join-Path $ProjectDir "src\test"
    if (Test-Path -LiteralPath $st) { Copy-Item -LiteralPath $st -Destination (Join-Path $out "src-test") -Recurse }
    $tp = Join-Path $ProjectDir "TEST_PROGRESS.md"
    if (Test-Path -LiteralPath $tp) { Copy-Item -LiteralPath $tp -Destination $out }
}
finally {
    Pop-Location
}

# Lingkungan
$cpu = Get-CimInstance Win32_Processor | Select-Object -First 1
$cs  = Get-CimInstance Win32_ComputerSystem
$os  = Get-CimInstance Win32_OperatingSystem
$javaV = (& cmd /c "java -version 2>&1") -join " | "
$mvnV  = (& cmd /c "mvn -v 2>&1" | Select-Object -First 3) -join " | "

$meta = [ordered]@{
    label            = $Label
    project_dir      = $ProjectDir
    pom_pengukuran   = $PomFile
    test_mulai       = $test.Mulai
    test_detik       = $test.Detik
    test_kode_keluar = $test.Kode
    pit_mulai        = if ($pit) { $pit.Mulai } else { "" }
    pit_detik        = if ($pit) { $pit.Detik } else { "" }
    pit_kode_keluar  = if ($pit) { $pit.Kode } else { "" }
    cpu              = $cpu.Name.Trim()
    cpu_core         = $cpu.NumberOfCores
    cpu_logical      = $cpu.NumberOfLogicalProcessors
    ram_gb           = [math]::Round($cs.TotalPhysicalMemory / 1GB, 1)
    os               = "$($os.Caption) $($os.Version)"
    java             = $javaV
    maven            = $mvnV
}
$meta | ConvertTo-Json | Set-Content -LiteralPath (Join-Path $out "meta.json") -Encoding UTF8

Write-Host "Selesai. Hasil ada di $out" -ForegroundColor Green
if ($test.Kode -ne 0) { Write-Host "Perhatian: mvn test keluar dengan kode $($test.Kode). Cek log-test.txt." -ForegroundColor Yellow }
