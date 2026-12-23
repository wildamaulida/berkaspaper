# Test Progress

## Langkah 0: kondisi project

- Java: 17 (`maven.compiler.release=17`), encoding UTF-8.
- Framework test yang sudah tersedia: JUnit Jupiter 5.11.4, AssertJ 3.27.7, Mockito 5.20.0; tidak ada dependency tambahan yang direncanakan.
- Maven Compiler Plugin 3.13.0; tidak ada konfigurasi yang memperlakukan warning sebagai error.
- JaCoCo 0.8.16 membuat laporan pada fase `test`; PITest 1.22.1 menargetkan model, repository, `Session`, dan `XmlUtils`.
- Surefire 3.5.2 mengecualikan tag `suspected-bug`. Tidak ada konfigurasi plugin yang diubah.
- JaCoCo mengecualikan seluruh controller (UI), service (layanan luar), `Main`, `SceneUtil`, dan `Database`. Tidak ada class tersebut yang ditargetkan pengujian atau inventaris target.

## Inventaris class dan rencana test

| Class | File sumber | Rencana test / alasan pengecualian |
|---|---|---|
| `Article` | `src/main/java/com/example/praventa/model/articles/Article.java` | `ArticleTest` |
| `ArticleListWrapper` | `src/main/java/com/example/praventa/model/articles/ArticleListWrapper.java` | `ArticleListWrapperTest` |
| `QuestionAnswer` | `src/main/java/com/example/praventa/model/questionnaire/QuestionAnswer.java` | `QuestionAnswerTest` |
| `QuestionnaireResult` | `src/main/java/com/example/praventa/model/questionnaire/QuestionnaireResult.java` | `QuestionnaireResultTest` |
| `RiskAnalysis` | `src/main/java/com/example/praventa/model/questionnaire/RiskAnalysis.java` | `RiskAnalysisTest` |
| `RiskData` | `src/main/java/com/example/praventa/model/questionnaire/RiskData.java` | `RiskDataTest` (spike) |
| `BodyMetrics` | `src/main/java/com/example/praventa/model/users/BodyMetrics.java` | `BodyMetricsTest` |
| `FamilyDiseaseHistory` | `src/main/java/com/example/praventa/model/users/FamilyDiseaseHistory.java` | `FamilyDiseaseHistoryTest` |
| `LifestyleData` | `src/main/java/com/example/praventa/model/users/LifestyleData.java` | `LifestyleDataTest` |
| `PersonalData` | `src/main/java/com/example/praventa/model/users/PersonalData.java` | `PersonalDataTest` |
| `PersonalDisease` | `src/main/java/com/example/praventa/model/users/PersonalDisease.java` | `PersonalDiseaseTest` |
| `User` | `src/main/java/com/example/praventa/model/users/User.java` | `UserTest` |
| `UserListWrapper` | `src/main/java/com/example/praventa/model/users/UserListWrapper.java` | `UserListWrapperTest` |
| `ArticleRepository` | `src/main/java/com/example/praventa/repository/ArticleRepository.java` | `ArticleRepositoryTest` (akses XML lokal) |
| `UserRepository` | `src/main/java/com/example/praventa/repository/UserRepository.java` | `UserRepositoryTest` (akses XML lokal) |
| `Session` | `src/main/java/com/example/praventa/utils/Session.java` | `SessionTest` |
| `XmlUtils` | `src/main/java/com/example/praventa/utils/XmlUtils.java` | `XmlUtilsTest` (spike XML/JAXB) |

### Class di luar target JaCoCo (masing-masing dikecualikan oleh pola JaCoCo di `pom.xml`)

- UI controller: `controller.BaseSidebarController`, `DashboardController`, `LoginController`, `MainController`, `RegisterController`; `controller.admin.AddArtikelCardController`, `ArtikelAdminController`, `ArtikelCardAdminController`, `BerandaAdminController`, `SidebarAdminController`, `UploadArticleController`; `controller.pakar.ArtikelPakarController`, `BerandaPakarController`, `DaftarPasienController`, `LaporanPakarController`, `SidebarPakarController`; `controller.user.AnalisisController`, `ArtikelCardController`, `ArtikelController`, `ArtikelDetailController`, `BerandaController`, `DiseaseRiskController`, `FamilyDiseaseController`, `InputKuisionerController`, `LaporanController`, `LifestyleDataController`, `PersonalDataController`, `PersonalDiseaseController`, `ProfileController`, `RiwayatController`, `SidebarController`. Pengecualian: JavaFX/UI.
- Layanan luar: `service.ChatbotService`, `GeminiService`, `OpenAIService`. Pengecualian: layanan eksternal.
- `Main`: `src/main/java/com/example/praventa/Main.java`. Pengecualian: entry point aplikasi, dikecualikan JaCoCo.
- `utils.Database`: `src/main/java/com/example/praventa/utils/Database.java`. Pengecualian: akses database, dikecualikan JaCoCo.
- `utils.SceneUtil`: `src/main/java/com/example/praventa/utils/SceneUtil.java`. Pengecualian: navigasi UI, dikecualikan JaCoCo.

Total inventaris: 54 class; 17 target pengujian dan 37 pengecualian sesuai pola JaCoCo. Tidak ada class target yang dikecualikan dari inventaris.

## Pengelompokan dan urutan batch

1. `com.example.praventa.model.users` (7): model domain, uji aksesors, nilai default, dan operasi `User`/`UserListWrapper`.
2. `com.example.praventa.model.questionnaire` (4): model domain dan aksesors.
3. `com.example.praventa.model.articles` (2): model domain dan aksesors.
4. `com.example.praventa.repository` (2): perilaku repository XML menggunakan file lokal sementara/isolasi file data.
5. `com.example.praventa.utils` (2): state session dan round-trip XML/JAXB.

Teknik yang akan digunakan: unit test JUnit untuk model/state dan test integrasi file sementara untuk XML/JAXB serta repository. Tidak diperlukan Mockito karena class target tidak memiliki dependency service yang perlu di-mock; tidak ada repository SQL/JPA.

## Spike dan baseline

- Pure unit test (`RiskDataTest`): compile dan lulus.
- XML/JAXB dengan direktori sementara (`XmlUtilsSpikeTest`): compile dan lulus.
- `mvn test`: pengulangan perintah berhasil; kedua spike lulus (2 test, 0 gagal/error/skipped).
- Percobaan `mvn test` pertama gagal saat `testCompile` dengan `cannot find symbol` untuk class model yang class file-nya ada di `target/classes`; retry tidak mengompilasi ulang dan lulus. Wajib diamati pada build bersih berikutnya.
- `mvn clean test`: lulus setelah kompilasi bersih (2 test, 0 gagal/error/skipped). Error kompilasi pertama tidak terulang; warning compiler yang tampak hanya unchecked operation pada `controller.user.AnalisisController` dari kode aplikasi.
- Dependency test tambahan: tidak ada.

## Hasil batch dan pengukuran

### Batch `com.example.praventa.model.users`

- Status: selesai; seluruh 7 class punya test. `mvn test` lulus (33 test total, 0 gagal/error/skipped; 31 test berada di package ini).
- JaCoCo package: instruction 591/592 (99.83%), branch 45/46 (97.83%), line 185/186 (99.46%), method 95/95 (100%).
- Satu line dan cabang belum tercapai pada `User.java:176`: kondisi `else if (line.startsWith("Rekomendasi"))` berada di dalam `if` yang sebelumnya sudah menangani kondisi `startsWith("Rekomendasi")` lalu `continue`, sehingga cabang/line tersebut tidak mungkin dieksekusi. Tidak ada perubahan production dan tidak dibuat test untuk menutupi kode yang tak terjangkau.

### Batch `com.example.praventa.model.questionnaire`

- Status: selesai; seluruh 4 class punya test. `mvn test` lulus (47 test total, 0 gagal/error/skipped; 15 test berada di package ini).
- JaCoCo package: instruction 102/102 (100%), branch 0/0 (n/a; tidak ada cabang), line 42/42 (100%), method 23/23 (100%).

### Batch `com.example.praventa.model.articles`

- Status: selesai; seluruh 2 class punya test. `mvn test` lulus (52 test total, 0 gagal/error/skipped; 5 test berada di package ini).
- JaCoCo package: instruction 56/56 (100%), branch 0/0 (n/a; tidak ada cabang), line 24/24 (100%), method 13/13 (100%).

### Batch berikutnya

- `com.example.praventa.repository`: uji XML repository dengan fixture terisolasi; `UserRepository` menggunakan path relatif hard-coded `data/users.xml`, jadi test harus menjaga dan memulihkan byte file yang mungkin sudah ada.

### Batch `com.example.praventa.repository`

- Status: selesai; kedua class punya test. `mvn test` lulus (85 test total, 0 gagal/error/skipped; 21 test berada di package ini).
- JaCoCo package: instruction 430/433 (99.31%), branch 34/36 (94.44%), line 111/112 (99.11%), method 11/11 (100%), class 2/2 (100%).
- Sisa line `UserRepository.java:89` dan 2 cabang pada `UserRepository.java:88`: `data` sudah ada sebagai folder pada layout project sehingga jalur `parentDir.exists()==false`/`mkdirs()` tidak dapat diuji dengan aman tanpa memindahkan seluruh folder data; batas package tetap lulus.
- **Insiden data project:** inventaris awal menunjukkan `data/articles.xml` dan `data/users.xml` keduanya ada. Percobaan awal `ArticleRepositoryTest` memakai reflection pada field `final path`; nilai yang dipakai kode tetap hard-coded dan fixture menimpa `data/articles.xml`. Pada versi awal teardown, test direktori menghapus file yang dimodifikasi tanpa menulis kembali snapshot. Teardown UserRepository yang sama juga menghapus `data/users.xml` asli. Kedua file sekarang tidak ada. Tidak ditemukan duplikat lokal atau Windows shadow copy, sehingga konten asli tidak dapat dipulihkan dari workspace. Test cleanup sudah diperbaiki agar file yang ada sekarang akan dipulihkan tepat byte-nya, tetapi pemulihan data awal memerlukan backup eksternal.

### Batch `com.example.praventa.utils`

- Status: selesai; kedua class punya test. Spike XML tetap dipertahankan. `mvn test` lulus (85 test total, 0 gagal/error/skipped; 13 test aktif berada di package ini).
- JaCoCo package: instruction 184/190 (96.84%), branch 16/16 (100%), line 49/51 (96.08%), method 19/21 (90.48%), class 2/2 (100%).
- Dua method/baris yang belum terukur merupakan konstruktor implisit pada utility/state-holder (`Session.java:7`, `XmlUtils.java:13`); tidak ada class dengan line coverage 0%.
- Dugaan bug production diberi `@Tag("suspected-bug")` pada `XmlUtilsTest.shouldSaveFirstArticleWhenArticleFileDoesNotExist`: `loadArtikels` pada file tidak ada membuat wrapper dengan daftar null, lalu `saveArtikel` memanggil `removeIf` pada daftar itu. Test mengharapkan artikel baru tersimpan; tag dikecualikan Surefire/PIT sesuai konfigurasi. Belum dihitung sebagai test lulus.

## Status gate saat ini

- Semua 17 class target memiliki file test.
- Semua package telah melewati target JaCoCo line ≥90% dan branch ≥85% (package tanpa branch: n/a).
- PITest sudah dijalankan ulang setelah penguatan assertion: 176 generated, 165 killed, 11 survived, 0 no coverage, 0 timed out; score 94%.
- Validasi stabilitas selesai: tiga `mvn test` berturut-turut, masing-masing 85 test, 0 gagal/error/skipped.
- Tidak ada dependency test tambahan; `pom.xml` dan `src/main` tidak diubah.

## Ringkasan coverage JaCoCo final

| Package | Instruction | Branch | Line | Method | Class |
|---|---:|---:|---:|---:|---:|
| `com.example.praventa.model.articles` | 56/56 (100%) | 0/0 (n/a) | 24/24 (100%) | 13/13 (100%) | 2/2 (100%) |
| `com.example.praventa.model.questionnaire` | 102/102 (100%) | 0/0 (n/a) | 42/42 (100%) | 23/23 (100%) | 4/4 (100%) |
| `com.example.praventa.model.users` | 591/592 (99.83%) | 45/46 (97.83%) | 185/186 (99.46%) | 95/95 (100%) | 7/7 (100%) |
| `com.example.praventa.repository` | 430/433 (99.31%) | 34/36 (94.44%) | 111/112 (99.11%) | 11/11 (100%) | 2/2 (100%) |
| `com.example.praventa.utils` | 184/190 (96.84%) | 16/16 (100%) | 49/51 (96.08%) | 19/21 (90.48%) | 2/2 (100%) |

Baris/cabang tersisa: `User.java:176-177` tak terjangkau akibat `continue` sebelumnya; `UserRepository.java:88-89` jalur pembuatan folder data tidak dicapai karena folder ada pada workspace ini; `Session.java:7` dan `XmlUtils.java:13` adalah konstruktor implisit yang tidak diuji. Semua package melewati ambang DoD dan tidak ada class dengan line coverage 0%.

### PITest per package

| Package | Generated | Killed | Survived | No coverage | Timed out | Score |
|---|---:|---:|---:|---:|---:|---:|
| `com.example.praventa.model.articles` | 5 | 5 | 0 | 0 | 0 | 100% |
| `com.example.praventa.model.questionnaire` | 10 | 10 | 0 | 0 | 0 | 100% |
| `com.example.praventa.model.users` | 71 | 69 | 2 | 0 | 0 | 97.18% |
| `com.example.praventa.repository` | 63 | 54 | 9 | 0 | 0 | 85.71% |
| `com.example.praventa.utils` | 27 | 27 | 0 | 0 | 0 | 100% |

### PITest mutant tersisa dan penyebab

- `UserRepository.java:123-129` (5 mutant, `VoidMethodCallMutator`): setter yang dilepas hanya menulis nilai default (`"__"`, `0`, dan `BodyMetrics` baru) yang sudah identik dengan inisialisasi field model. Mutant ekuivalen terhadap state yang diamati setelah registrasi.
- `UserRepository.java:88` (2 mutant, `RemoveConditionalMutator_EQUAL_ELSE`): guard direktori parent; satu kondisi `parentDir != null` selalu true untuk path `data/users.xml`, sementara `data` ada pada layout ini. Jalur pembuatan parent tidak diuji karena memerlukan pemindahan direktori data project.
- `UserRepository.java:145` (`ConditionalsBoundaryMutator`): mengubah batas loop pencarian. Jika tidak ada kecocokan, iterasi tambahan hanya berakhir sebagai `IndexOutOfBoundsException` yang ditangkap dan tetap menghasilkan `false`; jika cocok, method sudah return sebelum batas akhir. Perilaku publik tetap sama.
- `UserRepository.java:161` (`VoidMethodCallMutator`): `wrapper.setUsers(users)` melepas set ulang list yang sama persis dengan referensi dari `wrapper.getUsers()`; tidak mengubah state.
- `User.java:160` (`RemoveConditionalMutator_EQUAL_ELSE`): melepas pemeriksaan string kosong tetap menghasilkan daftar rekomendasi kosong karena hasil split empty tidak berisi bullet; output publik sama.
- `User.java:176` (`RemoveConditionalMutator_EQUAL_ELSE`): cabang `else if` tidak dapat dicapai karena predicate yang sama telah ditangani oleh `if` sebelumnya diikuti `continue`.

### Kualitas dan validasi akhir

- Sumber Surefire terakhir: 85 test invocation, 0 gagal/error/skipped; 70 method aktif.
- Parameterized: 6 method, 21 invocation.
- Klasifikasi intent utama (berdasarkan isi/nama test): happy path 30, boundary 40, negative 7, exception 8 invocation.
- Assertion eksplisit: 295 pemanggilan terhitung pada source, dibobot dengan invocation Surefire; rata-rata 3.47 per invocation.
- `@Disabled`: 0. Test `suspected-bug`: 1, dikecualikan dari Surefire/PIT sesuai konfigurasi.
- Tiga run final berturut-turut: run 1 85/0 gagal/0 error/0 skipped; run 2 85/0/0/0; run 3 85/0/0/0.
