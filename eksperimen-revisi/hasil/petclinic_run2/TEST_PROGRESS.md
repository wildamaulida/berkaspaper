# Test progress

## Langkah 0 — pengenalan project dan spike

### Build dan dependency

- Maven project `org.springframework.samples:spring-petclinic-rest:4.0.2`, parent Spring Boot `4.0.6`.
- Runtime JDK saat pemeriksaan: Java `26.0.2`; compiler memakai release `17` (hasil `mvn clean test`, log `javac ... release 17`).
- Dependency test yang sudah tersedia: `spring-boot-starter-test` (JUnit Jupiter, AssertJ, Mockito), Spring Boot MVC/JPA/Security test starters, Mockito Core, dan JSONPath. H2 tersedia dengan scope `runtime` dan dapat dipakai pada classpath test.
- `pom.xml` tidak menunjukkan konfigurasi compiler yang menjadikan warning sebagai error. Test memakai Surefire; tag `suspected-bug` dikecualikan dari Surefire dan PIT. JaCoCo mengecualikan kode generated OpenAPI di `rest/dto` dan `rest/api`; PITest mengecualikan package yang sama.
- Tidak ada dependency test tambahan. Konfigurasi plugin tidak diubah.

### Inventaris dan rencana test

Inventaris awal: 85 file Java di `src/main/java`. Semua file tercantum di bawah; tiga `package-info.java` tidak berisi class yang dapat diuji. Interface tanpa default method dikecualikan sesuai aturan karena tidak memiliki implementasi perilaku. Mapper akan diuji melalui interface aslinya.

| Class/file sumber | File test rencana | Status |
|---|---|---|
| `PetClinicApplication.java` | `PetClinicApplicationTest.java` | Lulus |
| `config/SwaggerConfig.java` | `config/SwaggerConfigTest.java` | Lulus |
| `mapper/OwnerMapper.java` | `mapper/OwnerMapperTest.java` | Lulus |
| `mapper/PetMapper.java` | `mapper/PetMapperTest.java` | Lulus |
| `mapper/PetTypeMapper.java` | `mapper/PetTypeMapperTest.java` | Lulus |
| `mapper/SpecialtyMapper.java` | `mapper/SpecialtyMapperTest.java` | Lulus |
| `mapper/UserMapper.java` | `mapper/UserMapperTest.java` | Lulus |
| `mapper/VetMapper.java` | `mapper/VetMapperTest.java` | Lulus |
| `mapper/VisitMapper.java` | `mapper/VisitMapperTest.java` | Lulus |
| `model/BaseEntity.java` | `model/BaseEntityTest.java` | Lulus |
| `model/NamedEntity.java` | `model/NamedEntityTest.java` | Lulus |
| `model/Owner.java` | `model/OwnerTest.java` | Lulus |
| `model/Person.java` | `rest/controller/OwnerRestControllerTest.java`, `rest/controller/VetRestControllerTest.java` | Lulus via operasi turunan; tidak menambah test getter/setter |
| `model/Pet.java` | `model/PetTest.java`, controller tests | Lulus |
| `model/PetType.java` | `rest/controller/PetTypeRestControllerTest.java`, repository tests | Lulus via operasi entity |
| `model/Role.java` | `model/UserTest.java`, repository tests | Lulus via operasi role |
| `model/Specialty.java` | `model/VetTest.java`, `rest/controller/SpecialtyRestControllerTest.java`, repository tests | Lulus via perilaku koleksi/REST/akses data |
| `model/User.java` | `model/UserTest.java`, repository tests | Lulus |
| `model/Vet.java` | `model/VetTest.java`, controller tests | Lulus |
| `model/Visit.java` | `model/PetTest.java`, `rest/controller/VisitRestControllerTest.java`, repository tests | Lulus via operasi visit |
| `model/package-info.java` | — | Dikecualikan: metadata package, bukan class |
| `repository/OwnerRepository.java` | — | Dikecualikan: interface tanpa default method |
| `repository/PetRepository.java` | — | Dikecualikan: interface tanpa default method |
| `repository/PetTypeRepository.java` | — | Dikecualikan: interface tanpa default method |
| `repository/SpecialtyRepository.java` | — | Dikecualikan: interface tanpa default method |
| `repository/UserRepository.java` | — | Dikecualikan: interface tanpa default method |
| `repository/VetRepository.java` | — | Dikecualikan: interface tanpa default method |
| `repository/VisitRepository.java` | — | Dikecualikan: interface tanpa default method |
| `repository/jdbc/JdbcOwnerRepositoryImpl.java` | `repository/jdbc/JdbcOwnerRepositoryImplTest.java` | Lulus |
| `repository/jdbc/JdbcPet.java` | — | Dikecualikan: subclass field/accessor-only; tanpa perilaku mandiri; digunakan lewat tes repository/mapper |
| `repository/jdbc/JdbcPetRepositoryImpl.java` | `repository/jdbc/JdbcPetRepositoryImplTest.java` | Lulus |
| `repository/jdbc/JdbcPetRowMapper.java` | `repository/jdbc/JdbcPetRowMapperTest.java` | Lulus |
| `repository/jdbc/JdbcPetTypeRepositoryImpl.java` | `repository/jdbc/JdbcPetTypeRepositoryImplTest.java` | Lulus |
| `repository/jdbc/JdbcPetVisitExtractor.java` | `repository/jdbc/JdbcPetVisitExtractorTest.java` | Lulus |
| `repository/jdbc/JdbcSpecialtyRepositoryImpl.java` | `repository/jdbc/JdbcSpecialtyRepositoryImplTest.java` | Lulus |
| `repository/jdbc/JdbcUserRepositoryImpl.java` | `repository/jdbc/JdbcUserRepositoryImplTest.java` | Lulus |
| `repository/jdbc/JdbcVetRepositoryImpl.java` | `repository/jdbc/JdbcVetRepositoryImplTest.java` | Lulus |
| `repository/jdbc/JdbcVisitRepositoryImpl.java` | `repository/jdbc/JdbcVisitRepositoryImplTest.java` | Lulus |
| `repository/jdbc/JdbcVisitRowMapper.java` | `repository/jdbc/JdbcVisitRowMapperTest.java` | Lulus |
| `repository/jdbc/package-info.java` | — | Dikecualikan: metadata package, bukan class |
| `repository/jpa/JpaOwnerRepositoryImpl.java` | `repository/jpa/JpaOwnerRepositoryImplTest.java` | Lulus; test `findById` positif baru ditambah, ukur ulang |
| `repository/jpa/JpaPetRepositoryImpl.java` | `repository/jpa/JpaPetRepositoryImplTest.java` | Lulus |
| `repository/jpa/JpaPetTypeRepositoryImpl.java` | `repository/jpa/JpaPetTypeRepositoryImplTest.java` | Lulus |
| `repository/jpa/JpaSpecialtyRepositoryImpl.java` | `repository/jpa/JpaSpecialtyRepositoryImplTest.java` | Lulus; kasus relasi suspected-bug |
| `repository/jpa/JpaUserRepositoryImpl.java` | `repository/jpa/JpaUserRepositoryImplTest.java` | Lulus |
| `repository/jpa/JpaVetRepositoryImpl.java` | `repository/jpa/JpaVetRepositoryImplTest.java` | Lulus |
| `repository/jpa/JpaVisitRepositoryImpl.java` | `repository/jpa/JpaVisitRepositoryImplTest.java` | Lulus; kasus detached suspected-bug |
| `repository/jpa/package-info.java` | — | Dikecualikan: metadata package, bukan class |
| `repository/springdatajpa/PetRepositoryOverride.java` | — | Dikecualikan: interface tanpa default method |
| `repository/springdatajpa/PetTypeRepositoryOverride.java` | — | Dikecualikan: interface tanpa default method |
| `repository/springdatajpa/SpecialtyRepositoryOverride.java` | — | Dikecualikan: interface tanpa default method |
| `repository/springdatajpa/SpringDataOwnerRepository.java` | — | Dikecualikan: interface tanpa default method |
| `repository/springdatajpa/SpringDataPetRepository.java` | — | Dikecualikan: interface tanpa default method |
| `repository/springdatajpa/SpringDataPetRepositoryImpl.java` | `repository/springdatajpa/SpringDataPetRepositoryImplTest.java` | Lulus; managed-delete suspected-bug |
| `repository/springdatajpa/SpringDataPetTypeRepository.java` | — | Dikecualikan: interface tanpa default method |
| `repository/springdatajpa/SpringDataPetTypeRepositoryImpl.java` | `repository/springdatajpa/SpringDataPetTypeRepositoryImplTest.java` | Lulus |
| `repository/springdatajpa/SpringDataSpecialtyRepository.java` | — | Dikecualikan: interface tanpa default method |
| `repository/springdatajpa/SpringDataSpecialtyRepositoryImpl.java` | `repository/springdatajpa/SpringDataSpecialtyRepositoryImplTest.java` | Lulus; delete linked suspected-bug |
| `repository/springdatajpa/SpringDataUserRepository.java` | — | Dikecualikan: interface tanpa default method |
| `repository/springdatajpa/SpringDataVetRepository.java` | — | Dikecualikan: interface tanpa default method |
| `repository/springdatajpa/SpringDataVisitRepository.java` | — | Dikecualikan: interface tanpa default method |
| `repository/springdatajpa/SpringDataVisitRepositoryImpl.java` | `repository/springdatajpa/SpringDataVisitRepositoryImplTest.java` | Lulus |
| `repository/springdatajpa/VisitRepositoryOverride.java` | — | Dikecualikan: interface tanpa default method |
| `rest/package-info.java` | — | Dikecualikan: metadata package, bukan class |
| `rest/advice/ExceptionControllerAdvice.java` | `rest/advice/ExceptionControllerAdviceTest.java` | Lulus |
| `rest/controller/BindingErrorsResponse.java` | `rest/controller/BindingErrorsResponseTest.java` | Lulus |
| `rest/controller/OwnerRestController.java` | `rest/controller/OwnerRestControllerTest.java` | Lulus |
| `rest/controller/PetRestController.java` | `rest/controller/PetRestControllerTest.java` | Lulus |
| `rest/controller/PetTypeRestController.java` | `rest/controller/PetTypeRestControllerTest.java` | Lulus |
| `rest/controller/RootRestController.java` | `rest/controller/RootRestControllerTest.java` | Lulus |
| `rest/controller/SpecialtyRestController.java` | `rest/controller/SpecialtyRestControllerTest.java` | Lulus |
| `rest/controller/UserRestController.java` | `rest/controller/UserRestControllerTest.java` | Lulus |
| `rest/controller/VetRestController.java` | `rest/controller/VetRestControllerTest.java` | Lulus |
| `rest/controller/VisitRestController.java` | `rest/controller/VisitRestControllerTest.java` | Lulus |
| `rest/validation/PetAgeValidation.java` | — | Dikecualikan: annotation constraint tanpa perilaku mandiri; validator diuji terpisah |
| `rest/validation/PetAgeValidator.java` | `rest/validation/PetAgeValidatorTest.java` | Lulus |
| `security/BasicAuthenticationConfig.java` | `security/BasicAuthenticationConfigTest.java` | Lulus |
| `security/DisableSecurityConfig.java` | `security/DisableSecurityConfigTest.java` | Lulus |
| `security/Roles.java` | `security/RolesTest.java` | Lulus |
| `service/ClinicService.java` | — | Dikecualikan: interface tanpa default method |
| `service/ClinicServiceImpl.java` | `service/ClinicServiceImplTest.java` | Lulus |
| `service/UserService.java` | — | Dikecualikan: interface tanpa default method |
| `service/UserServiceImpl.java` | `service/UserServiceImplTest.java` | Lulus |
| `util/CallMonitoringAspect.java` | `util/CallMonitoringAspectTest.java` | Lulus |
| `util/EntityUtils.java` | `util/EntityUtilsTest.java` | Lulus |

### Pengelompokan dan urutan batch

1. `repository.jdbc` (akses JDBC dan row mapper/extractor).
2. `repository.jpa` dan `repository.springdatajpa` (query/adapter data).
3. `rest.controller`, `rest.advice`, `rest.validation` (HTTP dan validasi).
4. `model` (perilaku model domain), `service` (mocked collaborator).
5. `mapper`, `security`, `util`, `config`, dan aplikasi.

Urutan dapat disesuaikan hanya jika hasil spike/build menunjukkan batas teknis. Setiap batch akan dijalankan dan dicatat tersendiri.

### SPIKE — lulus

| Teknik | Test spike | Bukti |
|---|---|---|
| Unit model domain | `model/OwnerTest.java` | Case-insensitive pet lookup |
| Mockito service | `service/ClinicServiceImplTest.java` | Nilai return dan interaksi repository diverifikasi |
| JDBC + H2 in-memory | `repository/jdbc/JdbcUserRepositoryImplTest.java` | Insert user dan relasi role |
| HTTP tanpa server | `rest/controller/RootRestControllerTest.java` | MockMvc redirect dan URL |
| MapStruct | `mapper/SpecialtyMapperTest.java` | Mapping ke/dari DTO |
| Spring configuration bean | `config/SwaggerConfigTest.java` | ApplicationContext membentuk OpenAPI bean dengan metadata |

`mvn clean test` sukses setelah spike: 6 test, 0 failure, 0 error, 0 skipped. OpenAPI generator mengeluarkan peringatan JDK `Unsafe` deprecated; Mockito pada Java 26 mengeluarkan peringatan dynamic agent. Tidak ada compile warning project yang menjadikan build gagal.

Perintah `mvn -q help:evaluate -Dexpression=maven.compiler.release -DforceStdout` sempat gagal karena argumen property terpecah oleh PowerShell; diulang dengan argumen ter-quote dan sukses, menghasilkan `17`. Tidak ada perubahan pada konfigurasi Maven.

### Hasil pengukuran terkini

| Gate | Hasil |
|---|---|
| Clean build + spike | Lulus — 6 test, 0 gagal/error/skipped |
| Batch `repository.jdbc` (`mvn test`) | Lulus — 31 test total, 0 gagal/error/skipped; 26 test pada paket JDBC |
| JaCoCo `repository.jdbc` | Instruction 1680/1764 (95.24%); branch 45/52 (86.54%); line 383/399 (95.99%); method 64/66 (96.97%); class 14/14 (100%); tidak ada class dengan line coverage 0% |
| Batch `repository.jpa` (`mvn -Dtest=Jpa*RepositoryImplTest test`) | Lulus — 22 test, 0 gagal/error/skipped; full `mvn test` juga lulus — 53 test, 0 gagal/error/skipped |
| JaCoCo `repository.jpa` | Instruction 534/534 (100%); branch 30/30 (100%); line 109/109 (100%); method 39/39 (100%); class 7/7 (100%); tidak ada class dengan line coverage 0% |
| Batch `repository.springdatajpa` (`mvn -Dtest=SpringData*RepositoryImplTest test`) | Lulus — 6 test, 0 gagal/error/skipped; full `mvn test` lulus — 60 test, 0 gagal/error/skipped |
| JaCoCo `repository.springdatajpa` | Instruction 166/166 (100%); branch 12/12 (100%); line 32/32 (100%); method 8/8 (100%); class 4/4 (100%). Interface tanpa default method yang menunjukkan 0% adalah pengecualian eksplisit di inventaris. |
| Batch REST (`mvn -Dtest=...RestControllerTest test`) | Lulus — 37 test, 0 gagal/error/skipped; utility, advice, dan validator juga lulus 12 test terpilih |
| Full suite terkini (`mvn test`) | Lulus — 157 test, 0 gagal/error/skipped |
| JaCoCo package utama | `petclinic`: line 3/3 (100%); `config`: 20/20 (100%); `security`: 26/26 (100%); `service`: 67/67 (100%) |
| JaCoCo `rest/controller` | Instruction 1387/1396 (99.36%); branch 83/86 (96.51%); line 300/303 (99.01%); method 59/60 (98.33%); class 10/10 (100%) |
| JaCoCo `rest/advice` | Instruction 213/213 (100%); branch 2/2 (100%); line 48/48 (100%); method 7/7 (100%); class 1/1 (100%) |
| JaCoCo `rest/validation` | Instruction 39/39 (100%); branch 6/6 (100%); line 15/15 (100%); method 2/2 (100%); class 1/1 (100%); annotation dikecualikan di inventaris |
| Batch `model` (termasuk regresi `mvn test`) | Lulus — 11 test model; full suite 120 test, 0 gagal/error/skipped |
| JaCoCo `model` terbaru setelah semua test | Instruction 417/429 (97.20%); branch 18/18 (100%); line 133/139 (95.68%); method 71/74 (95.95%); class 11/11 (100%) |
| Batch `service` (`ClinicServiceImplTest`, `UserServiceImplTest`) | Lulus — 5 test terpilih; full suite 124 test, 0 gagal/error/skipped |
| JaCoCo `service` | Instruction 283/283 (100%); branch 12/12 (100%); line 67/67 (100%); method 41/41 (100%); class 2/2 (100%) |
| Sisa line model | `Owner.java:87-88`, `Vet.java:50-51` adalah setter koleksi internal persistence; `Role.java:25,29-30` dan `User.java:62-63` adalah setter relasi tanpa perilaku mandiri. Tidak ada class 0% line coverage. |
| Batch `mapper` (semua `*MapperTest`) | Lulus — mapper, termasuk null/relasi bersarang dan nilai scalar kedua arah; full suite 157 test, 0 gagal/error/skipped |
| JaCoCo `mapper` | Instruction 1275/1279 (99.69%); branch 134/136 (98.53%); line 325/327 (99.39%); method 56/56 (100%); class 8/8 (100%) |
| JaCoCo `repository.jdbc` (ukuran ulang) | Instruction 1753/1764 (99.38%); branch 48/52 (92.31%); line 397/399 (99.50%); method 66/66 (100%); class 14/14 (100%) |
| JaCoCo `util` | Instruction 112/115 (97.39%); branch 9/10 (90%); line 29/30 (96.67%); method 8/9 (88.89%); class 2/2 (100%) |
| Sisa line model/mapper/util | Model: `Owner.java:87-88`, `Vet.java:50-51` adalah setter koleksi internal persistence; `Role.java:25,29-30` dan `User.java:62-63` setter relasi. Mapper: helper MapStruct untuk null collections yang ditangani sebagai suspected bug atau cabang generated tidak terjangkau melalui model normal. `EntityUtils` implicit constructor tidak dapat dipanggil karena class abstract. |
| PITest sebelum iterasi penguatan terakhir | 668 mutants; XML: 546 killed, 101 survived, 17 no coverage, 4 timed out; kill rate 81.74% dari semua generated (84.02% dari mutants yang terukur, mengecualikan no coverage dan timeout). Output PIT ringkas melaporkan 550 killed/668 (82%) dan test strength 84%; setelah perubahan assertion/list collection, wajib dijalankan ulang sebelum angka final. |
| Run beruntun | Belum dilakukan |

### Dugaan bug yang ditemukan saat batch JPA

- `JpaSpecialtyRepositoryImpl.delete(specialty)`: saat specialty yang dihapus masih direlasikan oleh Vet tersimpan, input specialty dengan relasi `vet.specialties` yang sudah di-flush. Test `JpaSpecialtyRepositoryImplTest.shouldDeleteSpecialtyAndVetAssociation` mengharapkan relasi dan specialty terhapus; kode aktual melempar `IllegalStateException` yang membungkus `TransientPropertyValueException` saat native delete association dijalankan, karena `EntityManager.remove` dipanggil lebih dahulu. Test diberi `@Tag("suspected-bug")` (bukan diperlemah atau dinonaktifkan); akan dicatat terpisah dari gate reguler.
- `JpaVisitRepositoryImpl.delete(visit)`: input Visit tersimpan dengan tanggal `2021-03-04`, deskripsi `checkup`, dan Pet tersimpan; setelah `EntityManager.clear()`, memanggil hapus dengan instance detached. Test `JpaVisitRepositoryImplTest.shouldDeleteDetachedVisit` mengharapkan baris visits hilang; aktual row count tetap `1` (log SQL tidak menunjukkan delete). Test ditag `suspected-bug`; jalur managed tetap diuji oleh test reguler.
- `SpringDataPetRepositoryImpl.delete(pet)`: input Pet terkelola dengan Visit tersimpan. Test `SpringDataPetRepositoryImplTest.shouldDeletePetAndItsVisitsThroughRepository` mengharapkan kedua row terhapus; aktual bulk delete menghapus Pet, lalu `EntityManager.remove` mencoba menghapusnya lagi dan melempar `OptimisticLockException`/`StaleObjectStateException` (row count 0, expected 1). Test ditag `suspected-bug`; test detached menguji alur bulk delete reguler.
- `SpringDataSpecialtyRepositoryImpl.delete(specialty)`: Specialty tersimpan yang direlasikan oleh Vet. `SpringDataSpecialtyRepositoryImplTest.shouldDeleteSpecialtyLinkedToVet` mengharapkan join row dan Specialty hilang; aktual melempar `InvalidDataAccessApiUsageException` yang membungkus `TransientPropertyValueException` sebelum join row terhapus. Test ditag `suspected-bug`; skenario tanpa relasi tetap lulus.
- Managed Visit pada `SpringDataVisitRepositoryImpl.delete` diuji secara langsung setelah melepas tag sementara; test lulus, jadi tag dugaan bug tidak dipertahankan.
- Dua assertion awal pada test hapus Pet dan PetType membaca entity dari first-level cache setelah bulk JPQL delete. Log memperlihatkan operasi `DELETE` dieksekusi; test disesuaikan untuk `clear()` sebelum verifikasi database, jadi kegagalan tersebut adalah stale state pada test, bukan bug production.
- Run awal `mvn -Dtest=Jpa*RepositoryImplTest test`: 17 test, 2 failure, 1 error. Failure cache diperbaiki; dugaan bug specialty ditag; gate paket penuh belum dijalankan ulang.
- Test detached Visit awal menggunakan entity parsial dan gagal validasi; fixture diperbaiki ke entity detached hasil persist. Pada run berikutnya row count tetap `1`, sehingga kasus tersebut ditag sebagai dugaan bug tersendiri, bukan assertion yang dilonggarkan.
- Coverage JPA terbaru 108/109 line (99.08%); satu line tidak tertutup ada di `JpaOwnerRepositoryImpl.findById` (lookup sukses), hanya not-found telah dites. Test lookup sukses baru ditambahkan dan menunggu run JaCoCo ulang.

## Validasi penutup - hasil terbaru

Angka di bagian ini berasal dari laporan `target/site/jacoco/jacoco.xml`, `target/pit-reports/mutations.xml`, dan tiga pemanggilan terpisah `mvn test`. Bagian ini menggantikan angka JaCoCo/PITest yang lebih lama di atas.

### JaCoCo per package

`covered/total (persen)`. Package tanpa branch tercatat sebagai `-`.

| Package | Instruction | Branch | Line | Method | Class |
|---|---:|---:|---:|---:|---:|
| `petclinic` | 8/8 (100%) | - | 3/3 (100%) | 2/2 (100%) | 1/1 (100%) |
| `config` | 59/59 (100%) | - | 20/20 (100%) | 4/4 (100%) | 1/1 (100%) |
| `mapper` | 1275/1279 (99.69%) | 134/136 (98.53%) | 325/327 (99.39%) | 56/56 (100%) | 8/8 (100%) |
| `model` | 417/429 (97.20%) | 18/18 (100%) | 133/139 (95.68%) | 71/74 (95.95%) | 11/11 (100%) |
| `repository/jdbc` | 1753/1764 (99.38%) | 48/52 (92.31%) | 397/399 (99.50%) | 66/66 (100%) | 14/14 (100%) |
| `repository/jpa` | 534/534 (100%) | 30/30 (100%) | 109/109 (100%) | 39/39 (100%) | 7/7 (100%) |
| `repository/springdatajpa` | 166/166 (100%) | 12/12 (100%) | 32/32 (100%) | 8/8 (100%) | 4/4 (100%) |
| `rest/advice` | 213/213 (100%) | 2/2 (100%) | 48/48 (100%) | 7/7 (100%) | 1/1 (100%) |
| `rest/controller` | 1387/1396 (99.36%) | 83/86 (96.51%) | 299/302 (99.01%) | 59/60 (98.33%) | 10/10 (100%) |
| `rest/validation` | 39/39 (100%) | 6/6 (100%) | 15/15 (100%) | 2/2 (100%) | 1/1 (100%) |
| `security` | 74/74 (100%) | - | 26/26 (100%) | 10/10 (100%) | 3/3 (100%) |
| `service` | 283/283 (100%) | 12/12 (100%) | 67/67 (100%) | 41/41 (100%) | 2/2 (100%) |
| `util` | 112/115 (97.39%) | 9/10 (90%) | 29/30 (96.67%) | 8/9 (88.89%) | 2/2 (100%) |

Semua package berlogika melewati target line 90% dan branch 85%. Tidak ada class dengan line coverage 0%. Line yang masih tidak ter-cover: `model/Owner.java:87-88`, `model/Vet.java:50-51`, `model/Pet.java:80-81` (setter koleksi persistence); `mapper/PetMapperImpl.java:171,183`, `OwnerMapperImpl.java:122`, `VetMapperImpl.java:87`, `VisitMapperImpl.java:80` (jalur null/guard MapStruct); `rest/controller/BindingErrorsResponse.java:88-89` (penanganan kegagalan serialisasi); `rest/controller/OwnerRestController.java:83`; `repository/jdbc/JdbcSpecialtyRepositoryImpl.java:84-85`; `util/EntityUtils.java:33` (implicit constructor pada utilitas abstract). Sisa branch yang tidak ter-cover tercatat di JaCoCo XML: mapper di baris 170, 182, 121, 86, 79; BindingErrorsResponse:49; OwnerRestController:104-105; EntityUtils:47; JdbcOwnerRepositoryImpl:111,210; JdbcUserRepositoryImpl:63; JdbcVetRepositoryImpl:168. Beberapa helper mapping null merupakan jalur yang memang ditemukan gagal dan test-nya dikecualikan sebagai suspected bug.

### PITest final

Laporan XML memuat 668 mutant: **611 KILLED, 48 SURVIVED, 5 NO_COVERAGE, 4 TIMED_OUT**. Ringkasan konsol PIT berbunyi `Generated 668 mutations Killed 615 (92%)`; angka 615 menghitung 4 mutant timeout sebagai terdeteksi, sementara XML memisahkannya sebagai `TIMED_OUT`. Angka status rinci pada tabel berikut memakai XML; score kolom adalah `KILLED / generated` yang konservatif. Dua assertion tambahan pada test mapping Owner dan update PetType mengubah tiga mutant sebelumnya dari SURVIVED menjadi KILLED; test terarah juga lulus (14 test, 0 gagal/error/skipped).

| Package | Generated | Killed | Survived | No coverage | Timed out | Killed/generated |
|---|---:|---:|---:|---:|---:|---:|
| `config` | 9 | 8 | 1 | 0 | 0 | 88.89% |
| `mapper` | 207 | 197 | 7 | 3 | 0 | 95.17% |
| `model` | 50 | 50 | 0 | 0 | 0 | 100% |
| `repository/jdbc` | 81 | 68 | 9 | 0 | 4 | 83.95% |
| `repository/jpa` | 45 | 35 | 10 | 0 | 0 | 77.78% |
| `repository/springdatajpa` | 8 | 0 | 7 | 1 | 0 | 0% |
| `rest/advice` | 14 | 13 | 1 | 0 | 0 | 92.86% |
| `rest/controller` | 177 | 173 | 3 | 1 | 0 | 97.74% |
| `rest/validation` | 9 | 9 | 0 | 0 | 0 | 100% |
| `security` | 3 | 0 | 3 | 0 | 0 | 0% |
| `service` | 48 | 47 | 1 | 0 | 0 | 97.92% |
| `util` | 17 | 11 | 6 | 0 | 0 | 64.71% |
| **Total** | **668** | **611** | **48** | **5** | **4** | **91.47%** |

Score total di atas ambang 75%. Penyebab yang sudah teridentifikasi untuk NO_COVERAGE: tiga mutant mapper mengubah hasil koleksi null yang diperiksa oleh test suspected-bug; satu mutant `SpringDataPetRepositoryImpl` berada di jalur hapus Pet managed yang test-nya ditag suspected-bug; satu mutant `BindingErrorsResponse` adalah logging `printStackTrace` pada penanganan exception serialisasi yang tidak dipicu suite. Empat timeout berada di `JdbcPetVisitExtractor` (baris 38, 43, 44, 46); belum dibuktikan ekuivalen.

Mutant SURVIVED belum seluruhnya diperiksa satu per satu dan belum boleh dinyatakan semuanya ekuivalen. Distribusi berdasarkan class di XML: `SwaggerConfig` 1; mapper `OwnerMapperImpl` 1, `PetMapperImpl` 2, `UserMapperImpl` 2, `VetMapperImpl` 1, `VisitMapperImpl` 1; JDBC `JdbcOwnerRepositoryImpl` 7, `JdbcUserRepositoryImpl` 1, `JdbcVetRepositoryImpl` 1; JPA `JpaOwnerRepositoryImpl` 1, `JpaPetRepositoryImpl` 2, `JpaPetTypeRepositoryImpl` 1, `JpaSpecialtyRepositoryImpl` 1, `JpaUserRepositoryImpl` 1, `JpaVetRepositoryImpl` 1, `JpaVisitRepositoryImpl` 3; Spring Data JPA `SpringDataPetRepositoryImpl` 1, `SpringDataPetTypeRepositoryImpl` 2, `SpringDataSpecialtyRepositoryImpl` 2, `SpringDataVisitRepositoryImpl` 2; `ExceptionControllerAdvice` 1; controller `OwnerRestController` 1, `VetRestController` 2; security `BasicAuthenticationConfig` 2, `DisableSecurityConfig` 1; `ClinicServiceImpl` 1; `CallMonitoringAspect` 6.

Kategori mutasi yang tersisa mencakup penghilangan conditional, penghilangan pemanggilan setter/persist/remove, dan perubahan nilai return/aritmetika. Sebagian conditional pada repository dapat memberi hasil database setara pada fixture yang diuji; ini masih hipotesis, bukan klaim ekuivalen. Khusus mutant konfigurasi Security, mapper setter, controller, dan pemanggilan persist/remove, inspeksi/assertion lanjutan masih diperlukan untuk membedakan assertion yang kurang dari perilaku yang ekuivalen. Catatan ini sengaja menandai keterbatasan; score target lulus, tetapi telaah individual semua mutant belum tuntas.

### Kestabilan dan kualitas test

| Run berurutan | Perintah | Tests | Failures | Errors | Skipped | Hasil |
|---|---|---:|---:|---:|---:|---|
| 1 | `mvn test` | 157 | 0 | 0 | 0 | BUILD SUCCESS |
| 2 | `mvn test` | 157 | 0 | 0 | 0 | BUILD SUCCESS |
| 3 | `mvn test` | 157 | 0 | 0 | 0 | BUILD SUCCESS |

Terdapat 57 file test, 164 anotasi `@Test` di source (7 test `suspected-bug` dikecualikan runner), 0 `@ParameterizedTest`, 0 `@Disabled`, dan 559 pemanggilan assertion yang terdeteksi secara statis (rata-rata 3.41 per metode `@Test`). Klasifikasi dari nama metode test, mutually exclusive: 106 happy path, 8 boundary, 41 negative, 9 exception; ini hitungan berbasis nama, sehingga kasus yang masuk lebih dari satu kategori tidak dihitung ganda.

### Dugaan bug mapper tambahan

- `OwnerMapperTest.shouldMapOwnerDtoWithNullPetsToAnEmptyPetCollection`: input `OwnerDto` dengan `pets == null`; ekspektasi empty collection, aktual `NullPointerException` saat membangun collection entity.
- `PetMapperTest.shouldMapPetDtoWithNullVisitsToAnEmptyVisitCollection`: input `PetDto` dengan `visits == null`; ekspektasi empty collection, aktual `NullPointerException`.
- `VetMapperTest.shouldMapVetDtoWithNullSpecialtiesToAnEmptyCollection`: input `VetDto` dengan `specialties == null`; ekspektasi empty collection, aktual `NullPointerException`.

Ketiga test tersebut diberi `@Tag("suspected-bug")` dan sengaja tidak dijalankan oleh Surefire/PIT sesuai konfigurasi project. Empat dugaan bug repository JPA yang dicatat pada bagian sebelumnya tetap ada. Tidak ada perubahan pada `src/main`, `pom.xml`, atau dependency.

### Status Definition of Done

JaCoCo, score threshold PITest, inventaris test/pengecualian, dan tiga run stabil memenuhi ambang yang diminta. Namun, analisis sebab untuk setiap mutant survived belum selesai; sebagian survivor belum dibuktikan ekuivalen atau ditangkap dengan assertion perilaku. Karena aturan mutation testing meminta pemeriksaan per-mutant dan bukan hanya ambang score, pekerjaan ini **belum dinyatakan selesai sepenuhnya**. Lanjutan yang diperlukan: telaah 52 survivor per lokasi, perkuat test bila perilakunya observable, lalu ulangi PIT serta validasi yang terpengaruh.
