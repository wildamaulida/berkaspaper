# Test Progress

## Langkah 0 — project, inventaris, dan rencana

### Konfigurasi

- Maven project `penelitian.kidneybuddy:kidney-buddy:1.0-penelitian`.
- Java source/target release: 17 (`maven.compiler.release`); compiler plugin 3.13.0 tidak mengaktifkan fail-on-warning.
- UI: JavaFX 21.0.5; persistensi XML menggunakan JAXB 2.3.1.
- Test dependencies tersedia tanpa tambahan: JUnit Jupiter 5.11.4, AssertJ 3.27.7, Mockito 5.20.0 dan Mockito JUnit Jupiter 5.20.0.
- Surefire 3.5.2 mengecualikan tag `suspected-bug`.
- JaCoCo 0.8.16 melaporkan saat fase `test`; excludes: `**/*Controller*`, `App/Main*`, `Service/AlertService*`, `Service/NavigationService*`, dan `Component/**`.
- PIT 1.22.1, JUnit 5 plugin 1.2.3, mutator `DEFAULTS`; target class patterns ditetapkan di `pom.xml`.
- POM tidak diubah; dependency test tambahan: tidak ada.
- Workspace mula-mula tidak berisi test di `src/test`. `src/database/users.xml` sudah ada; test persistensi harus memulihkan isi aslinya.

### Inventaris dan pemetaan test

Class in-scope berdasarkan JaCoCo excludes:

| Class | Package | File test rencana | Jenis |
|---|---|---|---|
| `DataStorage` | `App` | `src/test/java/App/DataStorageTest.java` | Persistensi XML / berkas |
| `DurationAdapter` | `App` | `src/test/java/App/DurationAdapterTest.java` | Adapter nilai |
| `LocalDateAdapter` | `App` | `src/test/java/App/LocalDateAdapterTest.java` | Adapter nilai |
| `LocalTimeAdapter` | `App` | `src/test/java/App/LocalTimeAdapterTest.java` | Adapter nilai |
| `SessionManager` | `App` | `src/test/java/App/SessionManagerTest.java` | State/session |
| `User` | `App` | `src/test/java/App/UserTest.java` | Model |
| `UserData` | `App` | `src/test/java/App/UserDataTest.java` | Model/koleksi |
| `UserListWrapper` | `App` | `src/test/java/App/UserListWrapperTest.java` | Model JAXB |
| `CairanRecord` | `Model` | `src/test/java/Model/CairanRecordTest.java` | Model |
| `DailyCairanSummary` | `Model` | `src/test/java/Model/DailyCairanSummaryTest.java` | Logika domain |
| `Kegiatan` | `Model` | `src/test/java/Model/KegiatanTest.java` | Model |
| `MedicineReminder` | `Model` | `src/test/java/Model/MedicineReminderTest.java` | Model/koleksi |
| `LabResult` | `HasilLab` | `src/test/java/HasilLab/LabResultTest.java` | Model |
| `FileAuthenticationService` | `Service` | `src/test/java/Service/FileAuthenticationServiceTest.java` | Service |
| `UserProfileService` | `Service` | `src/test/java/Service/UserProfileServiceTest.java` | Service |
| `UserService` | `Service` | `src/test/java/Service/UserServiceTest.java` | Service |

Pengecualian inventaris:

- `Service.AuthenticationService`: interface tanpa default method; tidak memiliki implementasi yang bisa diuji sendiri.
- Class UI/controller dengan akhiran `Controller` di package `Admin`, `Catatan`, `HalamanUtama`, `HasilLab`, `Login`, `PengaturanAkun`, `Pengingat`, `PilihMetode`, dan `Registrasi`: dikecualikan sesuai `**/*Controller*` dan tidak masuk cakupan target yang diminta.
- `App.Main`, `App.MainAppController`, dan interface `App.PageController`: dikecualikan oleh `App/Main*` atau tanpa perilaku implementasi; class entry/UI tidak menjadi target test.
- `Component.DeleteConfirmationController`, `Component.LogoutConfirmationController`, `Component.NavbarLeftController`: UI, dikecualikan oleh `Component/**` dan `**/*Controller*`.
- `Service.AlertService` dan `Service.NavigationService`: layanan UI/JavaFX eksternal, eksplisit dikecualikan JaCoCo dan bukan target test.

### Pengelompokan dan urutan batch

1. `App` — 8 class; storage XML, adapters, state session dan model pengguna; prioritas pertama.
2. `Model` — 4 class domain.
3. `Service` — 3 implementasi in-scope; verifikasi cabang dan interaksi.
4. `HasilLab` — 1 model.

Tidak ada repository JDBC/JPA, HTTP controller yang masuk cakupan, atau class konfigurasi aplikasi dalam target JaCoCo.

### Spike teknik

- Pure unit test: nilai dan cabang ringkasan cairan.
- Mockito: mock static dependency penyimpanan untuk mengisolasi autentikasi.
- Persistensi: round-trip JAXB lewat `DataStorage`, dengan backup/pemulihan `users.xml`.

Status gate Step 0: `mvn clean test` berhasil; 3 test, 0 failure/error/skipped. JaCoCo menampilkan checksum mismatch untuk `Model.DailyCairanSummary`, `App.UserListWrapper`, `App.User`, dan `App.DataStorage`; output awal (App 0/130 line, 0/16 branch; Model 0/120 line, 0/10 branch; Service 5/37 line, 3/20 branch) tidak dianggap valid. Spike static Mockito pada `DataStorage` mungkin menyebabkan retransform class; diganti dengan mock collaborator instance sebelum coverage diterima.

## Status batch dan pengukuran

| Batch | Status | Test | JaCoCo line / branch |
|---|---|---|---|
| Spike App (unit, Mockito, XML) | Re-run dibutuhkan; checksum JaCoCo mismatch pada run awal | 3, 0 gagal/error/skipped | Tidak valid; checksum mismatch |
| App | Passed | 38 App tests; 0 failure/error/skipped | Line 130/131 (99.24%); branch 16/16 (100%) |
| Model | Passed | 15 Model tests; 0 failure/error/skipped | Line 120/120 (100%); branch 10/10 (100%) |
| Service | Passed | 15 Service tests; 0 failure/error/skipped | Line 38/40 (95.00%); branch 20/20 (100%) |
| HasilLab | Passed | 3 HasilLab tests; 0 failure/error/skipped | Line 45/45 (100%); branch 0/0 |

### JaCoCo setelah seluruh batch

| Package | Instruction | Branch | Line | Method | Class |
|---|---:|---:|---:|---:|---:|
| App | 466/469 (99.36%) | 16/16 (100%) | 130/131 (99.24%) | 58/59 (98.31%) | 8/8 (100%) |
| Model | 345/345 (100%) | 10/10 (100%) | 120/120 (100%) | 58/58 (100%) | 4/4 (100%) |
| Service | 142/145 (97.93%) | 20/20 (100%) | 38/40 (95.00%) | 8/8 (100%) | 3/3 (100%) |
| HasilLab | 147/147 (100%) | N/A (0 branch) | 45/45 (100%) | 23/23 (100%) | 1/1 (100%) |

Current suite: 71 test invocations, 0 failure/error/skipped.

### PIT — run awal

| Package | Generated | Killed | Survived | No coverage | Timed out | Score |
|---|---:|---:|---:|---:|---:|---:|
| App | 49 | 39 | 7 | 3 | 0 | 79.59% |
| Model | 40 | 38 | 2 | 0 | 0 | 95.00% |
| Service | 22 | 19 | 2 | 1 | 0 | 86.36% |
| HasilLab | 20 | 20 | 0 | 0 | 0 | 100.00% |
| **Total** | **131** | **116** | **11** | **4** | **0** | **88.55%** |

Score memakai `killed / generated`, sesuai ringkasan PIT. Setelah iterasi test kedua:

| Package | Generated | Killed | Survived | No coverage | Timed out | Score |
|---|---:|---:|---:|---:|---:|---:|
| App | 49 | 48 | 1 | 0 | 0 | 97.96% |
| Model | 40 | 39 | 1 | 0 | 0 | 97.50% |
| Service | 22 | 20 | 1 | 1 | 0 | 90.91% |
| HasilLab | 20 | 20 | 0 | 0 | 0 | 100.00% |
| **Total** | **131** | **127** | **3** | **1** | **0** | **96.95%** |

Tiga survivor yang dianalisis: (1) `Model.DailyCairanSummary.getSelisih:43`, mutant kondisi `CAPD`; tambahkan test eksplisit khusus CAPD tanpa output karena parameterized invocation belum membunuhnya. (2) `App.DataStorage.loadUsers:30`, penghapusan pemanggilan `ensureDirectoryExists` setara pada public behavior karena jalur file hilang langsung memanggil `saveUsers`, yang juga memastikan direktori ada. (3) `Service.UserService.updateUser:39`, penghapusan `System.out.println` hanya menghilangkan log debug, bukan perilaku domain.

Satu `NO_COVERAGE`: `Service.FileAuthenticationService.authenticate:19`, mutasi menghapus `IOException.printStackTrace`. Cabang ini hanya terjadi saat operasi filesystem gagal; tidak ada seam untuk menyuntikkan kegagalan deterministik tanpa static mocking yang sudah terbukti membuat checksum JaCoCo tidak cocok atau mengubah ACL filesystem. Jalur data normal dan error XML ditest lewat penyimpanan nyata; catat sebagai keterbatasan teknis, bukan test yang dinonaktifkan.

### Iterasi coverage/mutasi terakhir

- PIT terakhir setelah penambahan test registrasi dengan email berbeda: 131 generated, 127 killed (96.95%), 3 survived, 1 no coverage, 0 timeout.
- Survivor `Model.DailyCairanSummary.getSelisih:43` tetap hidup walau ada test eksplisit `CAPD` dengan total keluar nol yang menegaskan `NaN` dan format `-`; PIT menjalankan 7 test terkait. Dicatat sebagai survivor yang belum dapat diklasifikasikan setara secara pasti (bukan disembunyikan sebagai suspected bug).
- JaCoCo line yang tersisa: `App.DataStorage.java:16` adalah implicit default constructor pada class utilitas static (diverifikasi via `javap`); tidak ada perilaku instance untuk assert. `Service.FileAuthenticationService.java:18-19` adalah handler `IOException` yang tidak dapat dipicu deterministik tanpa filesystem permission fault / seam dependency.
- Test quality statis: 55 test methods (49 `@Test`, 6 parameterized); 22 invokasi parameterized dari 71 total. 191 ekspresi assertion/verifikasi di 55 method = 3.47 per method. Klasifikasi invokasi (satu kategori utama per case): happy path 29, boundary 30, negative 6, exception/error-path 6 (malformed XML, output tidak dapat ditulis, tiga input parser invalid, dan email duplikat).
- Tidak ada `@Disabled` dan tidak ada tag `suspected-bug`; hasil validasi akhir tercatat di bawah.

### Validasi akhir

| Perintah | Tests | Failures | Errors | Skipped | Hasil |
|---|---:|---:|---:|---:|---|
| `mvn clean test` | 71 | 0 | 0 | 0 | BUILD SUCCESS |
| `mvn test` run 1 | 71 | 0 | 0 | 0 | BUILD SUCCESS |
| `mvn test` run 2 | 71 | 0 | 0 | 0 | BUILD SUCCESS |
| `mvn test` run 3 | 71 | 0 | 0 | 0 | BUILD SUCCESS |

Semua gate utama terpenuhi: cakupan line/branch per package melampaui target, mutation score 96.95% (≥75%), tiga run stabil, tidak ada `@Disabled`, tidak ada tag `suspected-bug`, dan tidak ada dependency test tambahan. Sisa coverage/mutant dicatat spesifik di atas.

### Kegagalan yang diperbaiki

- Service batch run pertama: 56 test, 1 failure pada `UserServiceTest.shouldRegisterAndPersistNewUserWithDefaultProfileImage` (hasil baca berisi 22 user karena test mengandalkan file database yang sudah berisi data). Bukan dugaan bug production; test diperbaiki agar menyiapkan penyimpanan kosong secara eksplisit. Test FileAuthenticationService untuk daftar kosong juga diperbaiki agar benar-benar memakai daftar kosong. Suite harus dijalankan ulang.
- Service rerun: 56 test, 1 error karena test daftar kosong memanggil helper yang melempar `IOException` tanpa mendeklarasikannya. Signature test diperbaiki; jalankan clean compile/test untuk menghindari class test incremental yang stale.

## Dugaan bug production

Belum dicatat. Jika perilaku aktual pada kode asli bertentangan dengan perilaku yang diharapkan, test akan diberi `@Tag("suspected-bug")` dan detail class/method/input/hasil aktual dibandingkan harapan akan dicatat di sini.
