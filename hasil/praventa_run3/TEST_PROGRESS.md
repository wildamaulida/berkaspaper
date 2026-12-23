# Test Suite Progress

## Langkah 0: project dan spike

- Java target: 17 (`maven.compiler.release`); build dijalankan dengan Maven 3.9.16 dan JDK 26.0.2.
- Test dependencies tersedia: JUnit Jupiter 5.11.4, AssertJ 3.27.7, Mockito 5.20.0, dan Mockito JUnit Jupiter 5.20.0. Tidak ada tambahan dependency.
- Compiler plugin 3.13.0; tidak ada konfigurasi yang menjadikan warning sebagai error.
- Surefire 3.5.2 mengecualikan tag `suspected-bug`.
- JaCoCo 0.8.16 mengecualikan controller, service, `Main`, `SceneUtil`, dan `Database`; PITest 1.22.1 menargetkan model, repository, `Session`, dan `XmlUtils`.
- Dari 54 file sumber, cakupan inventaris adalah 17 class yang tidak dikecualikan JaCoCo. Tidak ada interface tanpa default method, `package-info`, annotation, atau kode generated yang perlu dikecualikan.
- Teknik test yang diperlukan pada inventaris: unit murni untuk model/session; uji serialisasi file XML sementara untuk utilitas XML; repository XML diuji pada fixture project yang byte aslinya dicadangkan dan dipulihkan setiap test.
- Spike pure unit (`ArticleTest`) dan file/XML (`XmlUtilsTest`) lulus; `mvn test-compile` dan baseline `mvn clean test` lulus. Final `mvn clean test` serta dua `mvn test` berikutnya masing-masing lulus.

## Inventaris class dan test

| Class | File test | Jenis | Status |
|---|---|---|---|
| `model.articles.Article` | `ArticleTest` | Model/XML | Spike lulus; test aksesors |
| `model.articles.ArticleListWrapper` | `ArticleListWrapperTest` | Model/XML | Lulus |
| `model.questionnaire.QuestionAnswer` | `QuestionAnswerTest` | Model/XML | Lulus |
| `model.questionnaire.QuestionnaireResult` | `QuestionnaireResultTest` | Model/XML | Lulus |
| `model.questionnaire.RiskAnalysis` | `RiskAnalysisTest` | Model/XML | Lulus |
| `model.questionnaire.RiskData` | `RiskDataTest` | Model/XML | Lulus |
| `model.users.BodyMetrics` | `BodyMetricsTest` | Model/XML | Lulus |
| `model.users.FamilyDiseaseHistory` | `FamilyDiseaseHistoryTest` | Model/XML | Lulus |
| `model.users.LifestyleData` | `LifestyleDataTest` | Model/XML | Lulus |
| `model.users.PersonalData` | `PersonalDataTest` | Model/XML | Lulus |
| `model.users.PersonalDisease` | `PersonalDiseaseTest` | Model/XML | Lulus |
| `model.users.User` | `UserTest` | Model dan logika rekomendasi | Lulus |
| `model.users.UserListWrapper` | `UserListWrapperTest` | Model dan penggabungan data | Lulus |
| `repository.ArticleRepository` | `ArticleRepositoryTest` | Repository XML | Lulus |
| `repository.UserRepository` | `UserRepositoryTest` | Repository XML | Lulus |
| `utils.Session` | `SessionTest` | State/session | Lulus |
| `utils.XmlUtils` | `XmlUtilsTest` | Utilitas XML | Lulus; save/load dan kondisi kosong |

### Class dikecualikan sesuai konfigurasi JaCoCo

| Kelompok | Jumlah class | Alasan |
|---|---:|---|
| `controller/**` | 31 | Kode tampilan; sudah di-exclude di `pom.xml` |
| `service/**` | 3 | Layanan luar; sudah di-exclude di `pom.xml` |
| `Main` | 1 | Class main; sudah di-exclude di `pom.xml` |
| `utils.SceneUtil` | 1 | Kode tampilan; sudah di-exclude di `pom.xml` |
| `utils.Database` | 1 | Koneksi layanan luar; sudah di-exclude di `pom.xml` |

## Catatan batch (pengukuran interim; snapshot akhir ada di bawah)

### Batch `model.users`

- Hasil `mvn test`: 32 test, 0 gagal, 0 error, 0 skipped.
- JaCoCo package `model.users`: instruction 589/592 (99.49%); branch 43/46 (93.48%); line 185/186 (99.46%); method 95/95 (100%); class 7/7 (100%).
- Gate package line ≥90% dan branch ≥85% tercapai. Satu line dan tiga branch belum tercover; coverage gate package tetap lulus. Belum diperiksa sisa line hingga iterasi akhir.
- `mvn test-compile` lulus. `mvn clean test` baseline lulus dengan 4 test, 0 gagal/error/skipped.
- Angka mutation belum diukur; tidak ada dependency test yang ditambahkan.

### Batch `model.questionnaire`

- Hasil `mvn test`: 40 test, 0 gagal, 0 error, 0 skipped.
- JaCoCo package `model.questionnaire`: instruction 102/102 (100%); branch tidak ada; line 42/42 (100%); method 23/23 (100%); class 4/4 (100%).
- Pada pengukuran interim ini branch masih di bawah gate; iterasi lanjutan menaikkan coverage repository ke nilai pada snapshot akhir.
- Coverage kumulatif terbaru `model.users`: instruction 590/592 (99.66%); branch 43/46 (93.48%); line 186/187 (99.47%); method 95/95 (100%); class 7/7 (100%).
- Angka mutation belum diukur; tidak ada dependency test yang ditambahkan.

## Snapshot akhir

### JaCoCo per package

| Package | Instruction | Branch | Line | Method | Class |
|---|---:|---:|---:|---:|---:|
| `model.articles` | 56/56 (100%) | — | 24/24 (100%) | 13/13 (100%) | 2/2 (100%) |
| `model.questionnaire` | 102/102 (100%) | — | 42/42 (100%) | 23/23 (100%) | 4/4 (100%) |
| `model.users` | 591/592 (99.83%) | 45/46 (97.83%) | 185/186 (99.46%) | 95/95 (100%) | 7/7 (100%) |
| `repository` | 427/433 (98.61%) | 34/36 (94.44%) | 110/112 (98.21%) | 10/11 (90.91%) | 2/2 (100%) |
| `utils` | 184/190 (96.84%) | 16/16 (100%) | 49/51 (96.08%) | 19/21 (90.48%) | 2/2 (100%) |

Semua gate JaCoCo per package (line ≥90%, branch ≥85%) lulus. Titik sisa yang tidak dapat diuji dengan perilaku bermakna:

- `model.users.User.java:176-177`: kondisi `else if` tidak terjangkau karena header `Rekomendasi` sudah ditangani dan loop `continue` sebelum mencapai blok tersebut.
- `repository.UserRepository.java:18`: konstruktor implisit; class hanya digunakan lewat API statis. `UserRepository.java:88-89`: parent `data` selalu ada untuk path tetap `data/users.xml`; menghapus/memindah folder untuk mencapai `mkdirs()` berisiko terhadap fixture.
- `utils.Session.java:7` dan `utils.XmlUtils.java:13`: konstruktor implisit utilitas/state holder tidak memiliki perilaku yang dipakai aplikasi; setiap method publik relevan sudah diuji.

### PITest per package

| Package | Generated | Killed | Survived | No coverage | Timed out | Score |
|---|---:|---:|---:|---:|---:|---:|
| `model.articles` | 5 | 5 | 0 | 0 | 0 | 100% |
| `model.questionnaire` | 10 | 10 | 0 | 0 | 0 | 100% |
| `model.users` | 71 | 69 | 2 | 0 | 0 | 97.18% |
| `repository` | 63 | 42 | 21 | 0 | 0 | 66.67% |
| `utils` | 27 | 27 | 0 | 0 | 0 | 100% |
| **Total** | **176** | **153** | **23** | **0** | **0** | **86.93%** |

Mutation gate total ≥75% lulus. Alasan setiap survivor:

| Class:line | Mutator | Alasan survivor |
|---|---|---|
| `UserRepository.java:42` | Conditional removed | Jika file hilang, guard yang dimutasi tetap berakhir `null` melalui catch; perbedaan hanya stack trace. |
| `UserRepository.java:54` | Void call removed | Hanya menghapus `printStackTrace` pada jalur error; nilai return tidak berubah. |
| `UserRepository.java:64` | Conditional removed | Jika file hilang, jalur mutasi masuk ke unmarshal/catch dan tetap menghasilkan list kosong; perbedaan hanya log. |
| `UserRepository.java:71` | Void call removed | Hanya menghapus `printStackTrace` pada jalur error. |
| `UserRepository.java:111` | Void call removed | Hanya pesan diagnostik duplikat; hasil tetap `false`. |
| `UserRepository.java:123` | Void call removed | `PersonalData.gender` sudah ber-default `"__"`; setter tidak mengubah hasil. |
| `UserRepository.java:124` | Void call removed | `PersonalData.age` sudah ber-default `"__"`; setter tidak mengubah hasil. |
| `UserRepository.java:127` | Void call removed | `BodyMetrics.weight` sudah ber-default `0`; setter tidak mengubah hasil. |
| `UserRepository.java:128` | Void call removed | `BodyMetrics.height` sudah ber-default `0`; setter tidak mengubah hasil. |
| `UserRepository.java:129` | Void call removed | `PersonalData` sudah menginisialisasi `BodyMetrics`; setter mengembalikan objek default yang sama. |
| `UserRepository.java:184` | Void call removed | Hanya menghapus stack trace pada catch `saveToXml`; tidak mengubah state yang dikembalikan. |
| `UserRepository.java:88` | Conditional removed (1) | `parentDir` untuk path konstan selalu bukan null; cabang null tidak dapat dicapai tanpa mengubah desain path produksi. |
| `UserRepository.java:88` | Conditional removed (2) | `data` sudah ada; cabang `mkdirs()` memerlukan pemindahan direktori fixture. |
| `UserRepository.java:93` | Void call removed | Hanya menghapus pesan sukses ke stdout. |
| `UserRepository.java:97` | Void call removed | Hanya menghapus pesan error ke stderr. |
| `UserRepository.java:98` | Void call removed | Hanya menghapus stack trace pada kegagalan serialisasi; nilai `false` tetap diuji. |
| `UserRepository.java:145` | Conditional boundary | Batas satu indeks ekstra tidak mengubah hasil: match mengembalikan lebih awal, sedangkan no-match ditangkap dan tetap `false`. |
| `UserRepository.java:161` | Void call removed | `wrapper` sudah memegang referensi list yang sama dari `XmlUtils.loadUsers`; set ulang list identik. |
| `UserRepository.java:168` | Void call removed | Hanya menghapus stack trace pada catch `updateUser`. |
| `User.java:160` | Conditional removed | Mutasi pengecekan string kosong tetap menghasilkan list kosong karena split atas string kosong tidak menghasilkan bullet; kasus null tetap dijaga dan diuji. |
| `User.java:176` | Conditional removed | Kondisi berada setelah `continue` untuk semua baris yang diawali `Rekomendasi`; blok tersebut tidak dapat dicapai. |
| `ArticleRepository.java:24` | Void call removed | Hanya menghapus stack trace pada XML invalid; fallback list kosong tetap diuji. |
| `ArticleRepository.java:40` | Void call removed | Hanya menghapus stack trace setelah serialisasi gagal; method memang tidak me-return status. |

Tidak ada mutant `NO_COVERAGE` atau timeout tersisa.

### Kualitas dan validasi

- Kasus berdasarkan tujuan utama: happy path 37; boundary 23; negative 6; exception/error path 5 (jumlah dihitung dari 71 eksekusi test; bucket saling eksklusif).
- Parameterized test: 3 method, 8 eksekusi kasus.
- Assertion calls untuk 71 test yang dijalankan: 201; rata-rata 2.83 per test.
- Validasi akhir: `mvn clean test`, lalu dua `mvn test` berurutan; setiap run 71 test, 0 failure, 0 error, 0 skipped.
- `@Disabled`: 0. Satu test `@Tag("suspected-bug")` sengaja dikecualikan Surefire/PIT.
- Dugaan bug: `XmlUtils.saveArtikel` pada file baru (`XmlUtils.java:63-68`) menerima artikel, namun wrapper dari `loadArtikels` memiliki daftar null; `removeIf` menyebabkan `NullPointerException`. Test ekspektasi simpan pertama diberi tag `suspected-bug` dan tidak dijalankan sesuai konfigurasi.
- Tidak ada dependency test ditambahkan dan tidak ada perubahan pada `pom.xml` atau `src/main`.
- Test repository memulihkan byte `data/articles.xml` dan `data/users.xml` setelah tiap test; file tetap ada setelah validasi.
- Build mengeluarkan warning dependency MySQL relocated dan unchecked operation di `AnalisisController`; compiler tidak menganggap warning sebagai error.

### Batch `model.articles`

- Hasil `mvn test`: 42 test, 0 gagal, 0 error, 0 skipped.
- JaCoCo package `model.articles`: instruction 56/56 (100%); branch tidak ada; line 24/24 (100%); method 13/13 (100%); class 2/2 (100%).
- Gate package line ≥90% dan branch ≥85% tercapai.
- Angka mutation belum diukur; tidak ada dependency test yang ditambahkan.

### Batch `utils`

- Hasil `mvn test`: 51 test, 0 gagal, 0 error, 0 skipped; satu test bertag `suspected-bug` tidak dijalankan oleh konfigurasi Surefire.
- JaCoCo package `utils`: instruction 184/190 (96.84%); branch 16/16 (100%); line 50/52 (96.15%); method 19/21 (90.48%); class 2/2 (100%).
- Gate package line ≥90% dan branch ≥85% tercapai. Dua baris metadata inisialisasi class tidak tercatat tercover; semua cabang dapat dicapai dan teruji.
- Dugaan bug yang ditandai `@Tag("suspected-bug")`: `XmlUtils.saveArtikel` saat file belum ada (`XmlUtils.java:63-68`), input sebuah artikel. `loadArtikels` menghasilkan wrapper dengan daftar null, lalu pemanggilan `removeIf` menimbulkan `NullPointerException`; semestinya penyimpanan pertama menginisialisasi daftar artikel.
- Angka mutation belum diukur; tidak ada dependency test yang ditambahkan.

### Batch `repository`

- Hasil `mvn test`: semua test package lulus; 0 gagal/error/skipped.
- JaCoCo package `repository`: instruction 416/433 (96.07%); branch 34/36 (94.44%); line 110/117 (94.02%); method 10/11 (90.91%); class 2/2 (100%).
- Gate package line ≥90% dan branch ≥85% tercapai.
- Baris yang tidak tercover tersisa pada penanganan kegagalan tulis yang tidak terpicu (ArticleRepository 39-40; UserRepository 96-99) dan pemeriksaan parent directory tetap yang selalu ada (UserRepository 88-89). Mengubah struktur folder data untuk memaksa kondisi ini berisiko mengganggu fixture project, sehingga tidak dilakukan.
- Test repository menyimpan byte asli `data/articles.xml`/`data/users.xml` dan memulihkannya setelah setiap kasus. Tidak ada perubahan permanen pada data project yang dimaksudkan.
- Angka mutation belum diukur; tidak ada dependency test yang ditambahkan.
