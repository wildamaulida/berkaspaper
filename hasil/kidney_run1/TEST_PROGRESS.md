# Test Progress

## Langkah 0: project dan inventaris

- Maven project `penelitian.kidneybuddy:kidney-buddy:1.0-penelitian`; source/target release Java 17.
- Maven runtime terdeteksi Java 26.0.2; perintah `java -version` dari PATH menunjukkan Java 11.0.32.1. Maven build dijalankan melalui runtime Maven, bukan executable `java` dari PATH.
- Test library yang sudah tersedia: JUnit Jupiter 5.11.4, AssertJ 3.27.7, Mockito 5.20.0 dan Mockito JUnit Jupiter 5.20.0. Tidak ada dependency test baru.
- Tidak ada compiler setting yang menjadikan warning sebagai error. Konfigurasi Surefire, JaCoCo dan PITest yang ada tidak diubah.
- JaCoCo mengecualikan `*Controller*`, `App/Main*`, `Service/AlertService*`, `Service/NavigationService*`, dan seluruh `Component/**`.
- PITest menargetkan kelas `Model.*`, `HasilLab.LabResult*`, layanan user/authentication, storage/session dan adapter App yang disebutkan di `pom.xml`.

### Inventaris class dan pemetaan test

| Class | File sumber | File test / alasan pengecualian |
|---|---|---|
| AdminController | `src/main/java/Admin/AdminController.java` | Dikecualikan: UI/controller (`*Controller*`) |
| EditUserController | `src/main/java/Admin/EditUserController.java` | Dikecualikan: UI/controller (`*Controller*`) |
| DataStorage | `src/main/java/App/DataStorage.java` | `src/test/java/App/DataStorageTest.java` |
| DurationAdapter | `src/main/java/App/DurationAdapter.java` | `src/test/java/App/XmlAdapterTest.java` |
| LocalDateAdapter | `src/main/java/App/LocalDateAdapter.java` | `src/test/java/App/XmlAdapterTest.java` |
| LocalTimeAdapter | `src/main/java/App/LocalTimeAdapter.java` | `src/test/java/App/XmlAdapterTest.java` |
| Main | `src/main/java/App/Main.java` | Dikecualikan: entry point/UI (`App/Main*`) |
| MainAppController | `src/main/java/App/MainAppController.java` | Dikecualikan: UI/controller |
| PageController | `src/main/java/App/PageController.java` | Dikecualikan: UI/controller |
| SessionManager | `src/main/java/App/SessionManager.java` | `src/test/java/App/SessionManagerTest.java` |
| User | `src/main/java/App/User.java` | `src/test/java/App/UserTest.java` |
| UserData | `src/main/java/App/UserData.java` | `src/test/java/App/UserDataTest.java` |
| UserListWrapper | `src/main/java/App/UserListWrapper.java` | `src/test/java/App/DataStorageTest.java` (perilaku XML diuji lewat JAXB) |
| CatatanCairanController | `src/main/java/Catatan/CatatanCairanController.java` | Dikecualikan: UI/controller |
| CatatanCairanHemodialisisController | `src/main/java/Catatan/CatatanCairanHemodialisisController.java` | Dikecualikan: UI/controller |
| CatatanCairanTransplantasiController | `src/main/java/Catatan/CatatanCairanTransplantasiController.java` | Dikecualikan: UI/controller |
| DetailCairanPopupController | `src/main/java/Catatan/DetailCairanPopupController.java` | Dikecualikan: UI/controller |
| DetailKegiatanPopupController | `src/main/java/Catatan/DetailKegiatanPopupController.java` | Dikecualikan: UI/controller |
| EditCairanPopupController | `src/main/java/Catatan/EditCairanPopupController.java` | Dikecualikan: UI/controller |
| EditKegiatanPopupController | `src/main/java/Catatan/EditKegiatanPopupController.java` | Dikecualikan: UI/controller |
| KegiatanController | `src/main/java/Catatan/KegiatanController.java` | Dikecualikan: UI/controller |
| SelesaikanKegiatanPopupController | `src/main/java/Catatan/SelesaikanKegiatanPopupController.java` | Dikecualikan: UI/controller |
| DeleteConfirmationController | `src/main/java/Component/DeleteConfirmationController.java` | Dikecualikan: UI/component (`Component/**`) |
| LogoutConfirmationController | `src/main/java/Component/LogoutConfirmationController.java` | Dikecualikan: UI/component (`Component/**`) |
| NavbarLeftController | `src/main/java/Component/NavbarLeftController.java` | Dikecualikan: UI/component (`Component/**`) |
| HalamanUtamaCAPDController | `src/main/java/HalamanUtama/HalamanUtamaCAPDController.java` | Dikecualikan: UI/controller |
| HalamanUtamaController | `src/main/java/HalamanUtama/HalamanUtamaController.java` | Dikecualikan: UI/controller |
| HasilLabController | `src/main/java/HasilLab/HasilLabController.java` | Dikecualikan: UI/controller |
| LabResult | `src/main/java/HasilLab/LabResult.java` | `src/test/java/HasilLab/LabResultTest.java` |
| UploadPopupController | `src/main/java/HasilLab/UploadPopupController.java` | Dikecualikan: UI/controller |
| LoginAlertBerhasilController | `src/main/java/Login/LoginAlertBerhasilController.java` | Dikecualikan: UI/controller |
| LoginAlertSalahController | `src/main/java/Login/LoginAlertSalahController.java` | Dikecualikan: UI/controller |
| LoginController | `src/main/java/Login/LoginController.java` | Dikecualikan: UI/controller |
| CairanRecord | `src/main/java/Model/CairanRecord.java` | `src/test/java/Model/CairanRecordTest.java` |
| DailyCairanSummary | `src/main/java/Model/DailyCairanSummary.java` | `src/test/java/Model/DailyCairanSummaryTest.java` |
| Kegiatan | `src/main/java/Model/Kegiatan.java` | `src/test/java/Model/KegiatanTest.java` |
| MedicineReminder | `src/main/java/Model/MedicineReminder.java` | `src/test/java/Model/MedicineReminderTest.java` |
| PengaturanAkunController | `src/main/java/PengaturanAkun/PengaturanAkunController.java` | Dikecualikan: UI/controller |
| SimpanAlertSuccessController | `src/main/java/PengaturanAkun/SimpanAlertSuccessController.java` | Dikecualikan: UI/controller |
| DetailPengingatObatController | `src/main/java/Pengingat/DetailPengingatObatController.java` | Dikecualikan: UI/controller |
| PengingatCAPDController | `src/main/java/Pengingat/PengingatCAPDController.java` | Dikecualikan: UI/controller |
| PengingatHemodialisisController | `src/main/java/Pengingat/PengingatHemodialisisController.java` | Dikecualikan: UI/controller |
| PengingatMinumObatController | `src/main/java/Pengingat/PengingatMinumObatController.java` | Dikecualikan: UI/controller |
| TambahObatPopupController | `src/main/java/Pengingat/TambahObatPopupController.java` | Dikecualikan: UI/controller |
| TambahPengingatObatController | `src/main/java/Pengingat/TambahPengingatObatController.java` | Dikecualikan: UI/controller |
| MetodeAlertBerhasilController | `src/main/java/PilihMetode/MetodeAlertBerhasilController.java` | Dikecualikan: UI/controller |
| PilihMetodeController | `src/main/java/PilihMetode/PilihMetodeController.java` | Dikecualikan: UI/controller |
| RegistrasiAlertEmailExistsController | `src/main/java/Registrasi/RegistrasiAlertEmailExistsController.java` | Dikecualikan: UI/controller |
| RegistrasiAlertErrorController | `src/main/java/Registrasi/RegistrasiAlertErrorController.java` | Dikecualikan: UI/controller |
| RegistrasiAlertPasswordMismatchController | `src/main/java/Registrasi/RegistrasiAlertPasswordMismatchController.java` | Dikecualikan: UI/controller |
| RegistrasiAlertSuccessController | `src/main/java/Registrasi/RegistrasiAlertSuccessController.java` | Dikecualikan: UI/controller |
| RegistrasiController | `src/main/java/Registrasi/RegistrasiController.java` | Dikecualikan: UI/controller |
| AlertService | `src/main/java/Service/AlertService.java` | Dikecualikan: layanan UI (`Service/AlertService*`) |
| AuthenticationService | `src/main/java/Service/AuthenticationService.java` | Dikecualikan: interface tanpa default method; tidak memiliki perilaku untuk diuji |
| FileAuthenticationService | `src/main/java/Service/FileAuthenticationService.java` | `src/test/java/Service/FileAuthenticationServiceTest.java` |
| NavigationService | `src/main/java/Service/NavigationService.java` | Dikecualikan: layanan UI (`Service/NavigationService*`) |
| UserProfileService | `src/main/java/Service/UserProfileService.java` | `src/test/java/Service/UserProfileServiceTest.java` |
| UserService | `src/main/java/Service/UserService.java` | `src/test/java/Service/UserServiceTest.java` |

Target pengujian: 16 class berperilaku. Urutan batch: `App` (8 class, persistence/session/user); `Service` (3 class dengan static storage/singleton); `Model` (4 class data/domain); `HasilLab` (1 class domain). Controller/UI dan layanan yang telah dikecualikan di pom tidak masuk coverage scope.

### Spike dan baseline

- Pure unit test: lulus (3 test `DailyCairanSummary`).
- Mocking dependency/static storage: lulus (1 test `UserService` dengan static mock `DataStorage`). Kelas layanan diinisialisasi sebelum mock dibuka.
- JAXB/file persistence dan adapter XML: lulus (2 test); `DataStorageTest` memulihkan `src/database/users.xml` setelah setiap test.
- `mvn test` spike: lulus, 6 test, 0 gagal, 0 error, 0 skipped.
- `mvn clean test` awal: lulus, 6 test, 0 gagal, 0 error, 0 skipped.

## Progres batch dan hasil pengukuran

| Batch | Status test | JaCoCo | PITest |
|---|---|---|---|
| App | Lulus, 29 test, 0 gagal/error/skipped | Instruction 98.29% (461/469); branch 93.75% (15/16); line 98.47% (129/131); method 98.31% (58/59); class 100% (8/8) | 46/49 killed; 3 survived |
| Service | Lulus, 18 test, 0 gagal/error/skipped | Instruction 100% (145/145); branch 100% (20/20); line 100% (40/40); method 100% (8/8); class 100% (3/3) | 21/22 killed; 1 survived |
| Model | Lulus, 13 test, 0 gagal/error/skipped | Instruction 100% (345/345); branch 100% (10/10); line 100% (120/120); method 100% (58/58); class 100% (4/4) | 40/40 killed |
| HasilLab | Lulus, 3 test, 0 gagal/error/skipped | Instruction 100% (147/147); branch tidak tersedia; line 100% (45/45); method 100% (23/23); class 100% (1/1) | 20/20 killed |

## Dugaan bug production

Belum ada yang dilaporkan.

## Dependency test tambahan

Tidak ada; JUnit, AssertJ dan Mockito sudah tersedia di `pom.xml`.

### Catatan App

- `DataStorageTest` mencakup round-trip JAXB, file hilang/kosong dan XML malformed; byte asli `src/database/users.xml` disimpan sebelum test dan dipulihkan sesudahnya.
- JaCoCo App diukur setelah `mvn test`; semua 8 class punya line coverage. Package memenuhi target line dan branch.
- Output `printStackTrace()` saat test XML malformed berasal dari fallback yang ada di `DataStorage.loadUsers`; test tetap lulus dan perilaku produksi tidak diubah.
- Satu compile awal gagal karena test memasukkan UUID ke `UUID.fromString(String)`; assertion diperbaiki agar sesuai tipe `UUID` model, lalu build lulus. Tidak ada perubahan pada production code.
- Gate coverage package: `App` dan `Service` line/branch di atas target; `Model` dan `HasilLab` line 100% (HasilLab tidak memiliki branch).
- Hasil `mvn test` terbaru: 63 test, 0 gagal, 0 error, 0 skipped.
- PITest final: 131 generated, 127 killed (97%), 4 survived, 0 no-coverage, 0 timed-out; line coverage PITest 335/337 (99%). Per-package: App 46/49, Service 21/22, Model 40/40, HasilLab 20/20.

### Mutant PITest yang tersisa

| Class:method:baris | Mutasi | Penjelasan |
|---|---|---|
| `App.DataStorage:ensureDirectoryExists:24` | Branch kondisi directory dibuat selalu false | Test memakai direktori `src/database` yang sudah ada dan berisi data pengguna; menghilangkan/memindahkannya untuk memaksa branch tersebut berisiko terhadap data. |
| `App.DataStorage:loadUsers:30` | Menghapus pemanggilan `ensureDirectoryExists` | Tetap lolos karena direktori database ada selama test; sama seperti di atas, skenario direktori hilang tidak dipaksakan dengan memindahkan data. |
| `App.DataStorage:saveUsers:53` | Menghapus pemanggilan `ensureDirectoryExists` | Tetap lolos karena direktori database ada selama test; sama seperti di atas, skenario direktori hilang tidak dipaksakan dengan memindahkan data. |
| `Service.UserService:updateUser:39` | Menghapus `System.out.println` debug | Hanya menghapus diagnostik console; state pengguna, penyimpanan, dan session tetap sama. |

## Validasi akhir

- `mvn test` run 1: 63 test, 0 gagal, 0 error, 0 skipped; BUILD SUCCESS.
- `mvn test` run 2: 63 test, 0 gagal, 0 error, 0 skipped; BUILD SUCCESS.
- `mvn test` run 3: 63 test, 0 gagal, 0 error, 0 skipped; BUILD SUCCESS.
- `@Disabled`: 0.
- Tidak ada test `suspected-bug`.
- Test executions per package: App 29, Service 18, Model 13, HasilLab 3 (total 63).
- 62 annotated test methods, termasuk 1 `@ParameterizedTest` yang dieksekusi dengan 2 input.
- Rata-rata 3.29 assertion terminal AssertJ per test execution (207 assertion method calls / 63 executions; `verify` Mockito tidak dihitung dalam average).

| Jenis test (tujuan utama) | Jumlah executions |
|---|---:|
| Happy path | 31 |
| Boundary | 14 |
| Negative | 7 |
| Exception/error handling | 11 |

| Package | Generated | Killed | Survived | No coverage | Timed out | Mutation score |
|---|---:|---:|---:|---:|---:|---:|
| App | 49 | 46 | 3 | 0 | 0 | 93.88% |
| Service | 22 | 21 | 1 | 0 | 0 | 95.45% |
| Model | 40 | 40 | 0 | 0 | 0 | 100% |
| HasilLab | 20 | 20 | 0 | 0 | 0 | 100% |
| **Total** | **131** | **127** | **4** | **0** | **0** | **96.95% (PITest membulatkan 97%)** |

- Sisa JaCoCo App: `src/main/java/App/DataStorage.java:16` adalah implicit constructor tanpa perilaku; line `25` hanya membuat direktori jika path database tidak ada. Branch itu sengaja tidak dipicu karena lokasi tetap berisi file data pengguna.
- Peringatan Mockito tentang self-attach/Byte Buddy muncul saat runtime Java 26; tidak ada kegagalan test atau warning compiler. Konfigurasi plugin/dependency sengaja tidak diubah sesuai batasan.

Semua gate Definition of Done lulus: setiap kelas target memiliki test, line/branch memenuhi ambang package, mutation score di atas ambang, dan tiga run berurutan bersih.
