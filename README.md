# Data Penelitian: Test Bawaan Repositori vs Test Hasil GitHub Copilot Mode Agent

Repositori ini berisi data pendukung untuk naskah **"Evaluasi Test Hasil GitHub Copilot Mode Agent terhadap Test Bawaan Repositori pada Proyek Java"** (Wilda Maulida dan Novi Setiani, Universitas Islam Indonesia).

Penelitian ini membandingkan dua sumber test pada dua proyek Java open source:

- **Test bawaan repositori**, yaitu test yang sudah ada di proyek aslinya.
- **Test hasil GitHub Copilot mode Agent** (GPT-6 Luna, penalaran Medium). Folder `src/test` dikosongkan dulu, lalu agen menulis ulang semua test dari awal. Pembangkitan diulang 3 kali per proyek dengan satu prompt yang sama.

Proyek yang dipakai:

| Label | Proyek | Keterangan |
|---|---|---|
| `petclinic` | spring-petclinic-rest | Aplikasi REST berbasis Spring Boot 4.0.6 |
| `algo` | TheAlgorithms/Java | 11 package algoritma dan struktur data, tanpa framework |

Run dijalankan pada 15–16 Desember 2026.

## Data tambahan untuk tugas akhir

Data di atas dipakai untuk naskah artikel. Folder berikut ditambahkan untuk tugas akhir, dengan run pada 22–23 Desember 2026:

| Label | Keterangan |
|---|---|
| `petclinic_int_run1`–`run3` | Test integrasi hasil Copilot untuk spring-petclinic-rest, dengan `prompt/prompt-petclinic-integrasi.md` |
| `kidney_run1`–`run3`, `praventa_run1`–`run3` | Unit test hasil Copilot untuk dua proyek mahasiswa, dengan `prompt/prompt-mahasiswa.md` |
| `kidney_junior`, `praventa_junior` | Unit test yang ditulis junior developer, satu peserta per proyek. Identitas dianonimkan: nama peserta yang muncul sebagai data test pada `kidney_junior` diganti menjadi `peserta`. |

`_analisis/analisis_mahasiswa.py` membandingkan junior developer dengan Copilot. Untuk Kidney Buddy, naskah tugas akhir memakai hasil `_analisis/kidney_14kelas_*.csv` dari `analisis_kidney_14kelas.py`, yaitu tanpa LabResult dan SessionManager karena keduanya tidak ditugaskan kepada peserta. Berkas `kidney_*.csv` lainnya memuat seluruh 16 kelas. Kode sumber kedua proyek mahasiswa tidak disertakan.

Untuk petclinic, tugas akhir menganalisis `petclinic_int_run1`–`run3`. Tiga run sebelumnya dengan prompt umum (`petclinic_run1`–`run3`, 15–16 Desember 2026) tidak dianalisis di tugas akhir karena hasilnya masih mencampur unit test dan test integrasi.

## Isi repositori

| Berkas / folder | Isi |
|---|---|
| `prompt/prompt-v2.md` | Prompt lengkap yang diberikan ke Copilot. Isinya sama persis untuk kedua proyek dan keenam run. |
| `pom/` | `pom.xml` pengukuran (`pom-petclinic.xml`, `pom-thealgorithms.xml`). Satu proyek memakai satu pom yang sama untuk semua sumber test. Isinya JaCoCo 0.8.16, PIT 1.22.1 + pitest-junit5-plugin 1.2.3 (mutator DEFAULTS), dan pengecualian tag `suspected-bug` di Surefire dan PIT. |
| `ukur.ps1` | Skrip PowerShell untuk mengukur satu test suite: `mvn clean test` (JaCoCo, Surefire), lalu `mvn clean test-compile org.pitest:pitest-maven:mutationCoverage` (PIT). Skrip ini juga menyalin hasil dan mencatat lingkungan uji. |
| `log-run.csv` | Catatan setiap run Copilot: tanggal, jam mulai dan selesai, model, versi VS Code dan Copilot Chat, jumlah dorongan, alasan berhenti, dan pengamatan peneliti. Disimpan dengan encoding Windows-1252. |
| `chat/<proyek>_run<n>/` | Ekspor sesi chat Copilot (`chat.json`) dan screenshot pemilih model atau laporan agen untuk setiap run. Dari berkas ini diperoleh durasi, kredit, token, dan daftar perintah agen. |
| `hasil/<label>/` | Hasil pengukuran setiap sumber test (lihat di bawah). |
| `_analisis/` | `analisis.py` (skrip analisis), `hasil_analisis.json` (keluaran skrip), dan `data.tgz` (salinan data yang dipakai skrip). |

### Isi setiap folder `hasil/<label>/`

| Berkas | Isi |
|---|---|
| `jacoco.csv`, `jacoco.xml` | Laporan coverage JaCoCo per kelas |
| `mutations.xml` | Laporan mutation testing PIT per mutan |
| `surefire/` | Laporan Surefire (jumlah test, lulus, gagal, waktu) |
| `src-test/` | Kode test yang diukur |
| `TEST_PROGRESS.md` | Catatan kerja yang ditulis agen (khusus run Copilot) |
| `pom.agen.xml` | `pom.xml` proyek sebelum diganti pom pengukuran, untuk memastikan agen tidak mengubah konfigurasi plugin |
| `log-test.txt`, `log-pit.txt` | Log Maven |
| `meta.json` | Waktu pengukuran, durasi, kode keluar, dan spesifikasi mesin |

### Label sumber test

| Label | Keterangan |
|---|---|
| `petclinic_bawaan`, `algo_bawaan` | Test bawaan repositori |
| `petclinic_run1`–`run3`, `algo_run1`–`run3` | Test hasil Copilot, run 1 sampai 3 |
| `petclinic_lama`, `algo_lama` | Test Copilot dari percobaan awal dengan prompt yang berbeda. Diukur ulang dengan pom yang sama, tetapi tidak dipakai dalam analisis naskah. |
| `petclinic_run1_gagal`, `algo_run1_gagal` | Percobaan pengukuran pertama yang gagal. Pada petclinic, PIT gagal compile karena build inkremental. Pada algo, pengukuran terputus di tengah PIT sehingga hasilnya tidak lengkap (tanpa `mutations.xml` dan `meta.json`). Run yang sama kemudian diukur ulang dan hasilnya ada di `petclinic_run1` dan `algo_run1`. Folder ini disimpan hanya sebagai catatan. |

## Lingkungan uji

| Komponen | Versi / spesifikasi |
|---|---|
| Prosesor | Intel Core i5-1035G1 (4 inti, 8 thread) |
| Memori | 20 GB |
| Sistem operasi | Windows 11 Home (build 26300) |
| JDK yang dipakai Maven | 26.0.2 |
| Maven | 3.9.16 |
| VS Code / GitHub Copilot Chat | 1.150.0 / 0.41 |

## Mengulang pengukuran

Kode sumber kedua proyek tidak disertakan di repositori ini. Untuk mengulang pengukuran:

1. Ambil kode sumber spring-petclinic-rest atau TheAlgorithms/Java. Untuk TheAlgorithms/Java, pakai hanya 11 package yang disebut di naskah.
2. Salin `src-test/` dari `hasil/<label>/` ke `src/test/` proyek.
3. Jalankan dari PowerShell:

```powershell
powershell -ExecutionPolicy Bypass -File .\ukur.ps1 -ProjectDir <folder proyek> -Label <label> -PomFile .\pom\pom-petclinic.xml
```

Gunakan `pom-thealgorithms.xml` untuk TheAlgorithms/Java. Setiap pengukuran wajib diawali `mvn clean`, karena kompilasi oleh compiler lain (misalnya ekstensi Java di VS Code) dapat mengubah jumlah line yang dihitung JaCoCo.

## Metrik

- **Line / branch coverage** = line atau branch yang dijalankan ÷ seluruh line atau branch × 100% (JaCoCo)
- **Mutation score** = (killed + timed out) ÷ seluruh mutan × 100% (PIT)
- **Test strength** = (killed + timed out) ÷ (killed + timed out + survived) × 100% (PIT)

Perbandingan per kelas pada TheAlgorithms/Java memakai uji Wilcoxon signed-rank (α = 0,05) antara test bawaan dan median 3 run Copilot. Pada petclinic, hasil disajikan secara deskriptif karena sebagian besar test bawaannya adalah test integrasi.
