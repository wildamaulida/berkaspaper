# Test Progress

## Langkah 0 — Pengenalan project

- Maven: 3.9.16; runtime yang tersedia: Java 26.0.2.
- Target compiler: Java 17 (`maven.compiler.release=17`); tidak ada konfigurasi compiler yang memperlakukan warning sebagai error.
- Test dependencies yang sudah tersedia: JUnit Jupiter 5.11.4, AssertJ 3.27.7, Mockito 5.20.0 dan Mockito JUnit Jupiter 5.20.0. Tidak ada dependency tambahan yang direncanakan.
- Plugins: compiler 3.13.0, Surefire 3.5.2, JaCoCo 0.8.16, PITest 1.22.1 dengan junit5 plugin 1.2.3.
- Surefire dan PITest mengecualikan tag `suspected-bug`.
- JaCoCo mengecualikan semua `*Controller*`, `App/Main*`, `Service/AlertService*`, `Service/NavigationService*`, dan `Component/**`.
- PITest menargetkan kelas Model, `HasilLab.LabResult`, tiga service non-UI, dan kelas data/session/adapters di App yang dicantumkan dalam `pom.xml`.
- Jenis teknik yang diperlukan: pure unit test untuk model/adapters; Mockito untuk kolaborasi service; tes XML/file lokal untuk `DataStorage` dan alur service yang bergantung padanya. Tidak ada repository JDBC/JPA, web layer terukur, atau kelas konfigurasi aplikasi yang masuk cakupan.
- File `src/database/users.xml` sudah ada. Fixture tes persistensi menyimpan dan memulihkan byte asli file itu; tidak akan mencetak atau mempertahankan data fixture.

## Inventaris kelas Java dan pemetaan test

Kelas JaCoCo-excluded ditandai `dikecualikan` dengan alasan konfigurasi. Interface tanpa default method dikecualikan sesuai aturan inventaris.

| Class | File test / alasan pengecualian |
|---|---|
| `App.DataStorage` | `src/test/java/App/DataStorageTest.java` |
| `App.DurationAdapter` | `src/test/java/App/XmlAdaptersTest.java` |
| `App.LocalDateAdapter` | `src/test/java/App/XmlAdaptersTest.java` |
| `App.LocalTimeAdapter` | `src/test/java/App/XmlAdaptersTest.java` |
| `App.Main` | dikecualikan: `App/Main*` JaCoCo; launcher JavaFX |
| `App.MainAppController` | dikecualikan: `*Controller*` dan `App/Main*` JaCoCo; UI |
| `App.PageController` | dikecualikan: interface tanpa default method |
| `App.SessionManager` | `src/test/java/App/SessionManagerTest.java` |
| `App.User` | `src/test/java/App/UserTest.java` |
| `App.UserData` | `src/test/java/App/UserDataTest.java` |
| `App.UserListWrapper` | `src/test/java/App/UserListWrapperTest.java` |
| `Catatan.CatatanCairanController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `Catatan.CatatanCairanHemodialisisController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `Catatan.CatatanCairanTransplantasiController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `Catatan.DetailCairanPopupController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `Catatan.DetailKegiatanPopupController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `Catatan.EditCairanPopupController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `Catatan.EditKegiatanPopupController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `Catatan.KegiatanController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `Catatan.SelesaikanKegiatanPopupController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `Pengingat.DetailPengingatObatController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `Pengingat.PengingatCAPDController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `Pengingat.PengingatHemodialisisController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `Pengingat.PengingatMinumObatController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `Pengingat.TambahObatPopupController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `Pengingat.TambahPengingatObatController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `Service.AlertService` | dikecualikan: explicit `Service/AlertService*` JaCoCo; UI/external alert |
| `Service.AuthenticationService` | dikecualikan: interface tanpa default method |
| `Service.FileAuthenticationService` | `src/test/java/Service/FileAuthenticationServiceTest.java` |
| `Service.NavigationService` | dikecualikan: explicit `Service/NavigationService*` JaCoCo; UI navigation |
| `Service.UserProfileService` | `src/test/java/Service/UserProfileServiceTest.java` |
| `Service.UserService` | `src/test/java/Service/UserServiceTest.java` |
| `Registrasi.RegistrasiAlertEmailExistsController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `Registrasi.RegistrasiAlertErrorController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `Registrasi.RegistrasiAlertPasswordMismatchController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `Registrasi.RegistrasiAlertSuccessController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `Registrasi.RegistrasiController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `Model.CairanRecord` | `src/test/java/Model/CairanRecordTest.java` |
| `Model.DailyCairanSummary` | `src/test/java/Model/DailyCairanSummaryTest.java` |
| `Model.Kegiatan` | `src/test/java/Model/KegiatanTest.java` |
| `Model.MedicineReminder` | `src/test/java/Model/MedicineReminderTest.java` |
| `Component.DeleteConfirmationController` | dikecualikan: explicit `Component/**` JaCoCo; UI |
| `Component.LogoutConfirmationController` | dikecualikan: explicit `Component/**` JaCoCo; UI |
| `Component.NavbarLeftController` | dikecualikan: explicit `Component/**` JaCoCo; UI |
| `HasilLab.HasilLabController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `HasilLab.LabResult` | `src/test/java/HasilLab/LabResultTest.java` |
| `HasilLab.UploadPopupController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `Login.LoginAlertBerhasilController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `Login.LoginAlertSalahController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `Login.LoginController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `Admin.AdminController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `Admin.EditUserController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `HalamanUtama.HalamanUtamaCAPDController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `HalamanUtama.HalamanUtamaController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `PengaturanAkun.PengaturanAkunController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `PengaturanAkun.SimpanAlertSuccessController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `PilihMetode.MetodeAlertBerhasilController` | dikecualikan: `*Controller*` JaCoCo; UI |
| `PilihMetode.PilihMetodeController` | dikecualikan: `*Controller*` JaCoCo; UI |

### Urutan batch dan strategi

1. `App` (8 kelas): utilitas XML, bean data, session, dan persistensi berkas; mulai lebih dahulu karena jumlah kelas dan efek samping file.
2. `Model` (4 kelas): pure unit tests dengan nilai konkret dan cabang perilaku.
3. `Service` (3 kelas executable): perilaku autentikasi, validasi/perubahan password, serta register/update; Mockito untuk delegasi, fixture XML terisolasi untuk storage.
4. `HasilLab` (1 kelas executable): bean dan operasi copy.

### Spike teknik

`src/test/java/spike/TestingTechniquesSpikeTest.java` akan membuktikan compile/lulus untuk pure JUnit, Mockito static mock + verifikasi interaksi, dan round-trip XML melalui `DataStorage`. Belum dijalankan.

## Status batch dan metrik terbaru

| Batch | Status | Test | JaCoCo line / branch | Catatan |
|---|---|---:|---|---|
| Langkah 0 / spike | lulus | 3 | belum dipisahkan per-package | `mvn clean test`: BUILD SUCCESS, 3 run / 0 failure / 0 error / 0 skipped. Memverifikasi pure unit, Mockito static mock + verify, dan round-trip XML. Mockito mengeluarkan peringatan Java 26 saat self-attaching agent; tes lulus tanpa konfigurasi POM baru. Percobaan awal gagal compile karena `Files.readAllBytes` di field initializer; dipindah ke constructor deklarasi `IOException`. |
| `App` | lulus | 37 | line 130/131 (99.24%); branch 16/16 (100%) | Uji semua 8 class target. JaCoCo: 466/469 instruction (99.36%), 58/59 method (98.31%). Hanya line 16 `DataStorage` (implicit no-arg constructor untuk class static utility; tidak ada perilaku yang dapat diamati) belum tersentuh. Cabang direktori yang sebelumnya belum terukur kini diuji aman dengan mock filesystem tanpa memindahkan data. |
| `Model` | lulus | 21 | line 120/120 (100%); branch 10/10 (100%) | JaCoCo: 4 class, 345/345 instruction, 58/58 method, 63/63 complexity; setiap class 100% line. |
| `Service` | lulus | 16 | line 40/40 (100%); branch 20/20 (100%) | JaCoCo: 145/145 instruction, 8/8 method. Tes tambahan menutup email pengguna existing yang tidak cocok saat registrasi serta jalur `IOException` yang ditangkap oleh autentikasi. |
| `HasilLab` | lulus | 4 | line 45/45 (100%); branch 0/0 (N/A) | JaCoCo: 1 class, 147/147 instruction, 23/23 method. |

## Iterasi mutation testing

| Package | Generated | Killed | Survived | No coverage | Timed out | Score |
|---|---:|---:|---:|---:|---:|---:|
| `App` | 49 | 48 | 1 | 0 | 0 | 97.96% |
| `Model` | 40 | 40 | 0 | 0 | 0 | 100% |
| `Service` | 22 | 21 | 1 | 0 | 0 | 95.45% |
| `HasilLab` | 20 | 20 | 0 | 0 | 0 | 100% |
| **Total** | **131** | **129** | **2** | **0** | **0** | **98.47%** |

- Gate wajib PITest: `mvn test-compile org.pitest:pitest-maven:mutationCoverage` BUILD SUCCESS; output PITest melaporkan 129 killed dari 131 generated (98%), 0 mutant tanpa coverage, dan 0 timeout. Score presisi dihitung dari hitungan yang ditampilkan PITest.
- Survivor `App.User:81`, `lambda$setTreatmentType$0`, `NullReturnValsMutator`: ekuivalen secara observable; bila lambda tidak menghasilkan nilai, `getUserData()` tetap membuat nilai yang sama secara lazy, dan map privat tidak diekspos.
- Survivor `Service.UserService:39`, `updateUser`, `VoidMethodCallMutator`: hanya menghapus debug `System.out.println`; efek pada storage/session tetap seluruhnya diverifikasi.
- Tidak ada test `suspected-bug`, mutant `NO_COVERAGE`, atau mutant timeout.

## Validasi akhir

- Tiga eksekusi `mvn test` berurutan: Run 1 = 81 run / 0 failure / 0 error / 0 skipped; Run 2 = 81 / 0 / 0 / 0; Run 3 = 81 / 0 / 0 / 0. Semua BUILD SUCCESS.
- Klasifikasi eksklusif test invocation (prioritas: exception, lalu negative, boundary, happy path): happy path 36; boundary 31; negative 6; exception 8. Total 81.
- Parameterized: 6 method, 16 invocation data-driven.
- Assertion roots (AssertJ + Mockito `verify`), dengan ekspansi 16 invocation parameterized: 227 untuk 81 test invocation, rata-rata 2.80 assertion roots/test.
- Pencarian `@Disabled` di `src/test` tidak menemukan hasil.
- Dependency test tambahan: tidak ada; `pom.xml` tidak diubah; tidak ada perubahan `src/main`.
- Pemulihan path data: `src/database/users.xml` tetap ada dan fixture memulihkan isi sebelum test.

### Kesalahan saat iterasi yang sudah diperbaiki

1. `mvn clean test` pertama gagal testCompile: `unreported exception java.io.IOException; must be caught or declared to be thrown`; pembacaan file dipindah ke constructor fixture ber-throws.
2. Eksekusi awal sesudah penambahan assertion gagal: `fixture cannot be resolved`; nama resource test yang benar (`ignored`) dipakai.
3. Gate awal simulasi direktori gagal dengan `TooManyActualInvocations` (diminta 2, terhitung 3); satu invocation berasal dari stubbing Mockito. `clearInvocations()` dipanggil sebelum perilaku diuji; suite berikutnya lulus.
4. Satu percobaan ekstraksi metrik CSV merujuk kolom `CLASS_MISSED` yang tidak disediakan JaCoCo CSV; dihitung ulang memakai jumlah baris kelas dan hasil final diverifikasi.

**Status:** semua gate selesai. Tidak ada dugaan bug produksi; sisa satu line JaCoCo adalah constructor implisit utility class tanpa perilaku teramati. Dua survivor PITest dan alasannya tercantum di atas.
