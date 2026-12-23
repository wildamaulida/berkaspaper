# Test Suite Progress

## Langkah 0: project dan spike

- Java source/target: Java 17 (`maven.compiler.release=17`); tidak ada konfigurasi compiler untuk memperlakukan warning sebagai error.
- Build: Maven Wrapper, Maven 3.9.11; lingkungan saat ini menjalankan Java 26.0.2.
- Test dependencies yang sudah tersedia: JUnit Jupiter 5.11.4, AssertJ 3.27.7, Mockito 5.20.0 (termasuk integrasi JUnit).
- Teknik terpakai: unit test JUnit/AssertJ untuk model dan state; integrasi JAXB melalui file temporer untuk XML utility/repository. Tidak ada service dalam lingkup JaCoCo yang memerlukan Mockito dan tidak ada akses JDBC/JPA.
- Tidak ada dependency test tambahan. `pom.xml` tidak diubah.
- JaCoCo mengecualikan `controller/**`, `service/**`, `Main*`, `utils/SceneUtil*`, dan `utils/Database*`. Class-class tersebut tetap tercatat dalam inventaris di bawah, tetapi tidak menjadi target test sesuai permintaan.
- PITest dikonfigurasi untuk model, repository, `Session*`, dan `XmlUtils*`, dengan group `suspected-bug` dikecualikan.

### Inventaris class dan rencana test

| Class | File sumber | Rencana test/status |
|---|---|---|
| Main | `src/main/java/com/example/praventa/Main.java` | Dikecualikan: `Main*` pada JaCoCo |
| BaseSidebarController | `src/main/java/com/example/praventa/controller/BaseSidebarController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| DashboardController | `src/main/java/com/example/praventa/controller/DashboardController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| LoginController | `src/main/java/com/example/praventa/controller/LoginController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| MainController | `src/main/java/com/example/praventa/controller/MainController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| RegisterController | `src/main/java/com/example/praventa/controller/RegisterController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| AddArtikelCardController | `src/main/java/com/example/praventa/controller/admin/AddArtikelCardController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| ArtikelAdminController | `src/main/java/com/example/praventa/controller/admin/ArtikelAdminController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| ArtikelCardAdminController | `src/main/java/com/example/praventa/controller/admin/ArtikelCardAdminController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| BerandaAdminController | `src/main/java/com/example/praventa/controller/admin/BerandaAdminController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| SidebarAdminController | `src/main/java/com/example/praventa/controller/admin/SidebarAdminController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| UploadArticleController | `src/main/java/com/example/praventa/controller/admin/UploadArticleController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| ArtikelPakarController | `src/main/java/com/example/praventa/controller/pakar/ArtikelPakarController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| BerandaPakarController | `src/main/java/com/example/praventa/controller/pakar/BerandaPakarController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| DaftarPasienController | `src/main/java/com/example/praventa/controller/pakar/DaftarPasienController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| LaporanPakarController | `src/main/java/com/example/praventa/controller/pakar/LaporanPakarController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| SidebarPakarController | `src/main/java/com/example/praventa/controller/pakar/SidebarPakarController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| AnalisisController | `src/main/java/com/example/praventa/controller/user/AnalisisController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| ArtikelCardController | `src/main/java/com/example/praventa/controller/user/ArtikelCardController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| ArtikelController | `src/main/java/com/example/praventa/controller/user/ArtikelController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| ArtikelDetailController | `src/main/java/com/example/praventa/controller/user/ArtikelDetailController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| BerandaController | `src/main/java/com/example/praventa/controller/user/BerandaController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| DiseaseRiskController | `src/main/java/com/example/praventa/controller/user/DiseaseRiskController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| FamilyDiseaseController | `src/main/java/com/example/praventa/controller/user/FamilyDiseaseController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| InputKuisionerController | `src/main/java/com/example/praventa/controller/user/InputKuisionerController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| LaporanController | `src/main/java/com/example/praventa/controller/user/LaporanController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| LifestyleDataController | `src/main/java/com/example/praventa/controller/user/LifestyleDataController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| PersonalDataController | `src/main/java/com/example/praventa/controller/user/PersonalDataController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| PersonalDiseaseController | `src/main/java/com/example/praventa/controller/user/PersonalDiseaseController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| ProfileController | `src/main/java/com/example/praventa/controller/user/ProfileController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| RiwayatController | `src/main/java/com/example/praventa/controller/user/RiwayatController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| SidebarController | `src/main/java/com/example/praventa/controller/user/SidebarController.java` | Dikecualikan: `controller/**` pada JaCoCo |
| Article | `src/main/java/com/example/praventa/model/articles/Article.java` | `model/articles/ArticleTest.java` |
| ArticleListWrapper | `src/main/java/com/example/praventa/model/articles/ArticleListWrapper.java` | `model/articles/ArticleListWrapperTest.java` |
| QuestionAnswer | `src/main/java/com/example/praventa/model/questionnaire/QuestionAnswer.java` | `model/questionnaire/QuestionAnswerTest.java` |
| QuestionnaireResult | `src/main/java/com/example/praventa/model/questionnaire/QuestionnaireResult.java` | `model/questionnaire/QuestionnaireResultTest.java` |
| RiskAnalysis | `src/main/java/com/example/praventa/model/questionnaire/RiskAnalysis.java` | `model/questionnaire/RiskAnalysisTest.java` |
| RiskData | `src/main/java/com/example/praventa/model/questionnaire/RiskData.java` | `model/questionnaire/RiskDataTest.java` |
| BodyMetrics | `src/main/java/com/example/praventa/model/users/BodyMetrics.java` | `model/users/BodyMetricsTest.java` |
| FamilyDiseaseHistory | `src/main/java/com/example/praventa/model/users/FamilyDiseaseHistory.java` | `model/users/FamilyDiseaseHistoryTest.java` |
| LifestyleData | `src/main/java/com/example/praventa/model/users/LifestyleData.java` | `model/users/LifestyleDataTest.java` |
| PersonalData | `src/main/java/com/example/praventa/model/users/PersonalData.java` | `model/users/PersonalDataTest.java` |
| PersonalDisease | `src/main/java/com/example/praventa/model/users/PersonalDisease.java` | `model/users/PersonalDiseaseTest.java` |
| User | `src/main/java/com/example/praventa/model/users/User.java` | `model/users/UserTest.java` |
| UserListWrapper | `src/main/java/com/example/praventa/model/users/UserListWrapper.java` | `model/users/UserListWrapperTest.java` |
| ArticleRepository | `src/main/java/com/example/praventa/repository/ArticleRepository.java` | `repository/ArticleRepositoryTest.java` |
| UserRepository | `src/main/java/com/example/praventa/repository/UserRepository.java` | `repository/UserRepositoryTest.java` |
| ChatbotService | `src/main/java/com/example/praventa/service/ChatbotService.java` | Dikecualikan: `service/**` pada JaCoCo |
| GeminiService | `src/main/java/com/example/praventa/service/GeminiService.java` | Dikecualikan: `service/**` pada JaCoCo |
| OpenAIService | `src/main/java/com/example/praventa/service/OpenAIService.java` | Dikecualikan: `service/**` pada JaCoCo |
| Database | `src/main/java/com/example/praventa/utils/Database.java` | Dikecualikan: `utils/Database*` pada JaCoCo |
| SceneUtil | `src/main/java/com/example/praventa/utils/SceneUtil.java` | Dikecualikan: `utils/SceneUtil*` pada JaCoCo |
| Session | `src/main/java/com/example/praventa/utils/Session.java` | `utils/SessionTest.java` |
| XmlUtils | `src/main/java/com/example/praventa/utils/XmlUtils.java` | `utils/XmlUtilsTest.java` |

### Urutan batch dan strategi

1. `model.users` (7 class, batch terbesar): state model, default, getter/setter, serta parser rekomendasi dan merge behavior.
2. `model.questionnaire` (4 class): nilai, koleksi, dan referensi bersarang.
3. `model.articles` (2 class): properti dan koleksi.
4. `repository` (2 class): JAXB file sungguhan dengan file uji terisolasi; repository memakai path relatif tetap sehingga test harus memulihkan data proyek.
5. `utils` (2 class dalam scope): session state terisolasi dan XML JAXB melalui `@TempDir`.

Spike akan memverifikasi assertion unit murni dan round-trip JAXB dengan JUnit/AssertJ. Seluruh class dalam scope di atas memiliki logika atau state; tidak ada pengecualian interface/annotation/package-info/generated.

### Hasil per batch

| Batch | Status | Test | JaCoCo |
|---|---|---:|---|
| Spike unit model | Lulus | 1 | — |
| Spike JAXB | Lulus | 1 | — |
| Baseline `mvn clean test` | Lulus | 2; 0 gagal | 17 class dianalisis |
| `model.users` | Lulus | 33 dijalankan; 0 gagal; 1 `suspected-bug` dikecualikan Surefire | line 99.47% (186/187); branch 97.83% (45/46); instruction 99.83% (591/592); method 100%; class 100% |
| `model.questionnaire` | Lulus | 19 baru; 0 gagal | line 100% (42/42); branch tidak ada; instruction 100% (102/102); method 100%; class 100% |
| `model.articles` | Lulus | 4 baru; 0 gagal | line 100% (24/24); branch tidak ada; instruction 100% (56/56); method 100%; class 100% |
| `repository` | Lulus | 28 dijalankan; 0 gagal | line 98.29% (115/117); branch 94.44% (34/36); instruction 98.61% (427/433); method 90.91% (10/11); class 100% |
| `utils` | Lulus | 18 dijalankan; 0 gagal; 1 `suspected-bug` dikecualikan Surefire | line 96.15% (50/52); branch 100% (16/16); instruction 96.84% (184/190); method 90.48% (19/21); class 100% |

### `model.users`: coverage residual

- `User.java:176-177`: branch ke `break` tidak dapat dicapai. Sebelum kondisi itu, setiap baris yang diawali `Rekomendasi` sudah diproses oleh `if` sebelumnya dan `continue`; catat sebagai keterbatasan teknis, bukan perubahan production.

### `repository`: coverage residual

- `UserRepository.java:18`: implicit no-op constructor tidak dipanggil; tidak ada perilaku konstruktor yang layak diuji.
- `UserRepository.java:88-89`: cabang pembuatan parent directory tidak tercapai karena path tetap `data/users.xml` dan `data` tersedia dalam workspace. Test tidak memindah/merusak direktori data proyek untuk memaksa kondisi tersebut.

### `utils`: coverage residual dan dugaan bug

- `Session.java:7` dan `XmlUtils.java:13`: implicit no-op constructors tidak dipanggil; semua perilaku publik yang memiliki logika telah diuji.
- `XmlUtils.saveArtikel`; input: artikel pertama saat file tidak ada atau kosong. Perilaku aktual: `loadArtikels` menghasilkan wrapper dengan `articleList == null`, lalu `saveArtikel` melempar `NullPointerException` saat `removeIf`; perilaku yang diharapkan dari operasi simpan adalah menyimpan artikel baru. `XmlUtilsTest.shouldSaveFirstArticleWhenArticleFileDoesNotExist` diberi `@Tag("suspected-bug")` dan dikecualikan Surefire/PIT sesuai konfigurasi project.

### Dugaan bug production

- `UserListWrapper.replaceUser`; input: riwayat penyakit baru dengan field yang sama (`relation="Ibu"`, `diseaseName="Hipertensi"`) tetapi objek berbeda dari yang sudah ada. Perilaku aktual: `List.contains` tidak mengenali nilai setara karena `FamilyDiseaseHistory` tidak meng-override `equals`, lalu menambahkan duplikat; perilaku yang dinyatakan komentar seharusnya tanpa duplikat. `UserListWrapperTest.shouldNotAppendHistoryWithDuplicateValues` diberi `@Tag("suspected-bug")` dan dikecualikan Surefire/PIT sesuai konfigurasi project.

### Mutation testing

PITest selesai dengan 177 mutant: 167 killed, 10 survived, 0 no coverage, 0 timed out; mutation score 94.35% (PITest membulatkan 94%). Semua survivor sudah dianalisis; berikut yang ekuivalen pada perilaku yang diuji.

| Class/method, line | Mutator | Alasan survivor |
|---|---|---|
| `UserRepository.register`, 123 | `VoidMethodCallMutator` menghapus `PersonalData.setGender` | Nilai yang disetel `"__"` sama dengan default `PersonalData.gender`. |
| `UserRepository.register`, 124 | `VoidMethodCallMutator` menghapus `PersonalData.setAge` | Nilai yang disetel `"__"` sama dengan default `PersonalData.age`. |
| `UserRepository.register`, 127 | `VoidMethodCallMutator` menghapus `BodyMetrics.setWeight` | Nilai yang disetel `0` sama dengan default `BodyMetrics.weight`. |
| `UserRepository.register`, 128 | `VoidMethodCallMutator` menghapus `BodyMetrics.setHeight` | Nilai yang disetel `0` sama dengan default `BodyMetrics.height`. |
| `UserRepository.register`, 129 | `VoidMethodCallMutator` menghapus `PersonalData.setBodyMetrics` | `PersonalData` sudah membuat instance `BodyMetrics` yang ekuivalen dengan instance default yang dipasang ulang. |
| `UserRepository.saveUsers`, 88 | `RemoveConditionalMutator_EQUAL_ELSE` pada pemeriksaan parent non-null | Path tetap `data/users.xml`; parent selalu tersedia dan bukan null, sehingga cabang directory creation tidak diperlukan. |
| `UserRepository.saveUsers`, 88 | `RemoveConditionalMutator_EQUAL_ELSE` pada pemeriksaan parent existence | `data` memang sudah ada; memanggil atau melewati `mkdirs()` tidak mengubah hasil simpan. |
| `UserRepository.updateUser`, 161 | `VoidMethodCallMutator` menghapus `UserListWrapper.setUsers` | `users` adalah referensi list yang sama dari `wrapper.getUsers()`; penetapan kembali tidak mengubah state. |
| `User.extractSection`, 160 | `RemoveConditionalMutator_EQUAL_ELSE` menghapus pemeriksaan empty | Untuk string kosong, parsing tetap menghasilkan list kosong. Mutabilitas list kosong tidak didefinisikan sebagai kontrak API. |
| `User.extractSection`, 176 | `RemoveConditionalMutator_EQUAL_ELSE` | Cabang `break` tidak terjangkau: header `Rekomendasi` sudah diproses oleh `if` sebelumnya yang selalu `continue`. |

### Langkah 2: hasil coverage akhir

| Package | Instruction | Branch | Line | Method | Class |
|---|---:|---:|---:|---:|---:|
| `model.users` | 591/592 (99.83%) | 45/46 (97.83%) | 186/187 (99.47%) | 95/95 (100%) | 7/7 (100%) |
| `model.questionnaire` | 102/102 (100%) | N/A (tidak ada branch) | 42/42 (100%) | 23/23 (100%) | 4/4 (100%) |
| `model.articles` | 56/56 (100%) | N/A (tidak ada branch) | 24/24 (100%) | 13/13 (100%) | 2/2 (100%) |
| `repository` | 427/433 (98.61%) | 34/36 (94.44%) | 115/117 (98.29%) | 10/11 (90.91%) | 2/2 (100%) |
| `utils` | 184/190 (96.84%) | 16/16 (100%) | 50/52 (96.15%) | 19/21 (90.48%) | 2/2 (100%) |
| **Total terukur** | **1360/1373 (99.05%)** | **95/98 (96.94%)** | **417/422 (98.82%)** | **160/163 (98.16%)** | **17/17 (100%)** |

Sisa coverage seluruhnya sudah dijelaskan di atas: konstruktor implicit no-op (`UserRepository.java:18`, `Session.java:7`, `XmlUtils.java:13`), cabang pembuatan direktori yang tidak aman dipaksa (`UserRepository.java:88-89`), dan branch `break` yang tidak dapat dicapai (`User.java:176-177`).

### Langkah 3: mutation per package

| Package | Generated | Killed | Survived | No coverage | Timed out | Score |
|---|---:|---:|---:|---:|---:|---:|
| `model.users` | 71 | 69 | 2 | 0 | 0 | 97.18% |
| `model.questionnaire` | 10 | 10 | 0 | 0 | 0 | 100% |
| `model.articles` | 5 | 5 | 0 | 0 | 0 | 100% |
| `repository` | 63 | 55 | 8 | 0 | 0 | 87.30% |
| `utils` | 28 | 28 | 0 | 0 | 0 | 100% |
| **Total** | **177** | **167** | **10** | **0** | **0** | **94.35%** |

### Kualitas dan validasi akhir

- Surefire test invocations: 104 lulus; 0 gagal, 0 error, 0 skipped. Dua test `suspected-bug` sengaja dikecualikan oleh konfigurasi yang sudah ada.
- Test terdeklarasi: 92 method; 4 `@ParameterizedTest` method menghasilkan 18 invocation.
- Klasifikasi eksklusif menurut tujuan utama: 49 happy-path, 16 boundary numerik, 26 negative, 13 exception.
- Assertion AssertJ: 260 invocation dalam test yang dijalankan; rata-rata 2.50 per test invocation.
- `@Disabled`: 0.
- Tiga run berurutan: Run 1 `tests=104, failures=0, errors=0, skipped=0`; Run 2 `tests=104, failures=0, errors=0, skipped=0`; Run 3 `tests=104, failures=0, errors=0, skipped=0`.
- Satu run sebelumnya gagal dengan error asli `Unhandled exception type IOException` pada `ArticleRepositoryTest.shouldSaveAndLoadArticleValuesInXml`; test diperbaiki dengan deklarasi `throws IOException`, lalu seluruh 104 test lulus.
- Dependency test tambahan: tidak ada. `pom.xml` dan `src/main` tidak diubah. Test repository memulihkan `data/articles.xml` dan `data/users.xml` setelah setiap test.
