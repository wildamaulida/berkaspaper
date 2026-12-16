# Test Progress

## Langkah 0: baseline dan inventaris

- Maven: 3.9.16; runtime lokal: Java 26.0.2.
- Parent Spring Boot: 4.0.6. Properti `java.version` diwarisi dan Maven mengevaluasinya sebagai 26.0.2; enforcer mensyaratkan `[${java.version},)`. Compiler memakai konfigurasi parent plus annotation processor MapStruct; output compiler menunjukkan `--release 17`. Tidak ada `failOnWarning`/`-Werror` pada `pom.xml`.
- Test yang tersedia: `spring-boot-starter-test` (JUnit Jupiter, Mockito, Spring Test), starter webmvc-test, data-jpa-test, security-test, Mockito Core, dan JSONPath; H2 memiliki scope runtime sehingga tersedia di test runtime. Tidak ada dependency yang ditambahkan.
- Pengukuran: JaCoCo 0.8.16 menulis laporan pada fase `test`; PITest 1.22.1 dengan plugin JUnit 5 1.2.3. JaCoCo dan PIT mengecualikan `rest.dto` dan `rest.api` hasil OpenAPI.
- Teknik spike yang direncanakan: JUnit unit murni, Mockito untuk service, MockMvc tanpa server, dan integrasi Spring/JPA dengan H2. Mapper dan konfigurasi/main akan diperiksa lewat konteks aplikasi.
- `mvn help:evaluate -Dexpression=java.version` pertama gagal karena PowerShell memecah argumen pada titik; perintah yang sama dengan argumen dikutip berhasil dan menghasilkan `26.0.2`.

### Inventaris class → test yang direncanakan

| Class | Test target / alasan |
|---|---|
| `PetClinicApplication` | `PetClinicApplicationTest` (entrypoint delegation) and `ApplicationContextSpikeTest` |
| `config.SwaggerConfig` | `ApplicationContextTest` |
| `mapper.OwnerMapper` | `MapperTest` |
| `mapper.PetMapper` | `MapperTest` |
| `mapper.PetTypeMapper` | `MapperTest` |
| `mapper.SpecialtyMapper` | `MapperTest` |
| `mapper.UserMapper` | `MapperTest` |
| `mapper.VetMapper` | `MapperTest` |
| `mapper.VisitMapper` | `MapperTest` |
| `model.BaseEntity` | `ModelBehaviorTest` (state/transisi `isNew`) |
| `model.NamedEntity` | `ModelBehaviorTest` (`toString`) |
| `model.Owner` | `ModelBehaviorTest` (koleksi, pengurutan, lookup) |
| `model.Person` | `ModelBehaviorTest` (abstraksi state, dipakai oleh model turunan) |
| `model.Pet` | `ModelBehaviorTest` (relasi dan pengurutan visit) |
| `model.PetType` | `ModelBehaviorTest` (melalui tipe pet dan persistence/mapper) |
| `model.Role` | `ModelBehaviorTest` (relasi user-role) |
| `model.Specialty` | `ModelBehaviorTest` (koleksi specialty vet) |
| `model.User` | `ModelBehaviorTest` (penambahan role) |
| `model.Vet` | `ModelBehaviorTest` (koleksi specialty) |
| `model.Visit` | `ModelBehaviorTest` (relasi pet dan mapper/persistence) |
| `model.package-info` | Dikecualikan: metadata package saja |
| `repository.OwnerRepository` | Dikecualikan: interface kontrak tanpa default method; perilaku diuji melalui implementasi |
| `repository.PetRepository` | Dikecualikan: interface kontrak tanpa default method; perilaku diuji melalui implementasi |
| `repository.PetTypeRepository` | Dikecualikan: interface kontrak tanpa default method; perilaku diuji melalui implementasi |
| `repository.SpecialtyRepository` | Dikecualikan: interface kontrak tanpa default method; perilaku diuji melalui implementasi |
| `repository.UserRepository` | Dikecualikan: interface kontrak tanpa default method; perilaku diuji melalui implementasi |
| `repository.VetRepository` | Dikecualikan: interface kontrak tanpa default method; perilaku diuji melalui implementasi |
| `repository.VisitRepository` | Dikecualikan: interface kontrak tanpa default method; perilaku diuji melalui implementasi |
| `repository.jdbc.JdbcOwnerRepositoryImpl` | `JdbcRepositoryIntegrationTest` |
| `repository.jdbc.JdbcPetRepositoryImpl` | `JdbcRepositoryIntegrationTest` |
| `repository.jdbc.JdbcPetTypeRepositoryImpl` | `JdbcRepositoryIntegrationTest` |
| `repository.jdbc.JdbcSpecialtyRepositoryImpl` | `JdbcRepositoryIntegrationTest` |
| `repository.jdbc.JdbcUserRepositoryImpl` | `JdbcRepositoryIntegrationTest` |
| `repository.jdbc.JdbcVetRepositoryImpl` | `JdbcRepositoryIntegrationTest` |
| `repository.jdbc.JdbcVisitRepositoryImpl` | `JdbcRepositoryIntegrationTest` |
| `repository.jdbc.JdbcPet` | `JdbcRepositoryIntegrationTest` (hasil mapping dan foreign keys) |
| `repository.jdbc.JdbcPetRowMapper` | `JdbcRepositoryIntegrationTest` |
| `repository.jdbc.JdbcPetVisitExtractor` | `JdbcRepositoryIntegrationTest` |
| `repository.jdbc.JdbcVisitRowMapper` | `JdbcRepositoryIntegrationTest` |
| `repository.jdbc.JdbcVisitRepositoryImpl.JdbcVisitRowMapperExt` | `JdbcRepositoryIntegrationTest` |
| `repository.jdbc.package-info` | Dikecualikan: metadata package saja |
| `repository.jpa.JpaOwnerRepositoryImpl` | `JpaRepositoryIntegrationTest` |
| `repository.jpa.JpaPetRepositoryImpl` | `JpaRepositoryIntegrationTest` |
| `repository.jpa.JpaPetTypeRepositoryImpl` | `JpaRepositoryIntegrationTest` |
| `repository.jpa.JpaSpecialtyRepositoryImpl` | `JpaRepositoryIntegrationTest` |
| `repository.jpa.JpaUserRepositoryImpl` | `JpaRepositoryIntegrationTest` |
| `repository.jpa.JpaVetRepositoryImpl` | `JpaRepositoryIntegrationTest` |
| `repository.jpa.JpaVisitRepositoryImpl` | `JpaRepositoryIntegrationTest` |
| `repository.jpa.package-info` | Dikecualikan: metadata package saja |
| `repository.springdatajpa.PetRepositoryOverride` | Dikecualikan: interface tanpa default method; perilaku diuji melalui bean Spring Data |
| `repository.springdatajpa.PetTypeRepositoryOverride` | Dikecualikan: interface tanpa default method; perilaku diuji melalui bean Spring Data |
| `repository.springdatajpa.SpecialtyRepositoryOverride` | Dikecualikan: interface tanpa default method; perilaku diuji melalui bean Spring Data |
| `repository.springdatajpa.VisitRepositoryOverride` | Dikecualikan: interface tanpa default method; perilaku diuji melalui bean Spring Data |
| `repository.springdatajpa.SpringDataOwnerRepository` | Dikecualikan: interface tanpa default method; query diuji melalui integrasi repository |
| `repository.springdatajpa.SpringDataPetRepository` | Dikecualikan: interface tanpa default method; query diuji melalui integrasi repository |
| `repository.springdatajpa.SpringDataPetTypeRepository` | Dikecualikan: interface tanpa default method; query diuji melalui integrasi repository |
| `repository.springdatajpa.SpringDataSpecialtyRepository` | Dikecualikan: interface tanpa default method; query diuji melalui integrasi repository |
| `repository.springdatajpa.SpringDataUserRepository` | Dikecualikan: interface tanpa default method; query diuji melalui integrasi repository |
| `repository.springdatajpa.SpringDataVetRepository` | Dikecualikan: interface tanpa default method; query diuji melalui integrasi repository |
| `repository.springdatajpa.SpringDataVisitRepository` | Dikecualikan: interface tanpa default method; query diuji melalui integrasi repository |
| `repository.springdatajpa.SpringDataPetRepositoryImpl` | `SpringDataRepositoryIntegrationTest` |
| `repository.springdatajpa.SpringDataPetTypeRepositoryImpl` | `SpringDataRepositoryIntegrationTest` |
| `repository.springdatajpa.SpringDataSpecialtyRepositoryImpl` | `SpringDataRepositoryIntegrationTest` |
| `repository.springdatajpa.SpringDataVisitRepositoryImpl` | `SpringDataRepositoryIntegrationTest` |
| `rest.advice.ExceptionControllerAdvice` | `ExceptionControllerAdviceTest` |
| `rest.controller.BindingErrorsResponse` | `BindingErrorsResponseTest` |
| `rest.controller.BindingErrorsResponse.BindingError` | `BindingErrorsResponseTest` |
| `rest.controller.OwnerRestController` | `OwnerRestControllerTest` |
| `rest.controller.PetRestController` | `PetRestControllerTest` |
| `rest.controller.PetTypeRestController` | `CatalogRestControllerTest` |
| `rest.controller.RootRestController` | `RootRestControllerTest` |
| `rest.controller.SpecialtyRestController` | `CatalogRestControllerTest` |
| `rest.controller.UserRestController` | `UserRestControllerTest` |
| `rest.controller.VetRestController` | `VetRestControllerTest` |
| `rest.controller.VisitRestController` | `VisitRestControllerTest` |
| `rest.validation.PetAgeValidation` | `PetAgeValidatorTest` (constraint dieksekusi melalui validator) |
| `rest.validation.PetAgeValidator` | `PetAgeValidatorTest` |
| `rest.package-info` | Dikecualikan: metadata package saja |
| `security.BasicAuthenticationConfig` | `BasicAuthenticationConfigTest` |
| `security.DisableSecurityConfig` | `ApplicationContextSpikeTest` (default disabled-security context) |
| `security.Roles` | `RolesTest` |
| `service.ClinicService` | Dikecualikan: interface kontrak tanpa default method |
| `service.ClinicServiceImpl` | `ClinicServiceImplTest` |
| `service.UserService` | Dikecualikan: interface kontrak tanpa default method |
| `service.UserServiceImpl` | `UserServiceImplTest` |
| `util.CallMonitoringAspect` | `CallMonitoringAspectTest` |
| `util.EntityUtils` | `EntityUtilsTest` |

### Pengelompokan dan urutan batch

1. `repository.jdbc` (akses data dan pemetaan relational paling rumit), kemudian `repository.jpa`, `repository.springdatajpa`, lalu kontrak `repository`.
2. `rest.controller`, `rest.advice`, `rest.validation`.
3. `model`, `mapper`.
4. `service`, `security`, `util`, `config`, dan class aplikasi.

Urutan dapat disesuaikan berdasarkan hasil coverage batch. Tidak ada dependency test tambahan direncanakan.

## Status batch dan pengukuran

| Batch | Status | Test | JaCoCo line/branch |
|---|---|---:|---|
| Spike Langkah 0 (`mvn test`) | Lulus; pure unit, Mockito, MockMvc, Spring context/JPA/H2, mapper bean dan OpenAPI bean terkompilasi dan teruji | 4 lulus, 0 gagal/error/skipped | — |
| Build bersih Langkah 0 (`mvn clean test`) | Lulus | 4 lulus, 0 gagal/error/skipped | — |
| `repository.jdbc` (`mvn test`) | Lulus; 23 test integrasi JDBC | 23 lulus, 0 gagal/error/skipped; suite total 27 | line 397/399 = 99.5%; branch 50/52 = 96.15% |
| `repository.jpa` (`mvn clean test`) | Lulus; 18 test dijalankan; 2 test `suspected-bug` dikecualikan | Suite total 45 lulus, 0 gagal/error/skipped | line 107/109 = 98.17%; branch 26/30 = 86.67%; methods 38/39; classes 7/7 |
| `repository.springdatajpa` (`mvn clean test`) | Lulus; 18 test integrasi Spring Data | Suite total 63 lulus, 0 gagal/error/skipped | line 32/32 = 100%; branch 12/12 = 100%; methods 8/8; classes 4/4 |
| `rest.controller` (`mvn clean -Dtest=... test`) | Lulus; 75 test package controller | 75 lulus, 0 gagal/error/skipped | instruction 1393/1396 = 99.79%; line 300/302 = 99.34%; branch 85/86 = 98.84%; method 60/60; class 10/10 |
| `rest.advice` (`mvn clean -Dtest=ExceptionControllerAdviceTest test`) | Lulus | 4 lulus, 0 gagal/error/skipped | instruction 213/213 = 100%; line 45/45 = 100%; branch 2/2 = 100%; method 7/7; class 1/1 |
| `rest.validation` (`mvn clean -Dtest=PetAgeValidatorTest test`) | Lulus | 4 lulus, 0 gagal/error/skipped | instruction 39/39 = 100%; line 15/15 = 100%; branch 6/6 = 100%; method 2/2; class 1/1 |
| `model` (`mvn test`, full suite) | Lulus; 11 model-focused tests | Full suite 155 lulus, 0 gagal/error/skipped | instruction 417/429 = 97.20%; line 133/139 = 95.68%; branch 18/18 = 100%; method 71/74; class 11/11 |
| Regression suite (`mvn clean test`, all current batches) | Lulus | 154 lulus, 0 gagal/error/skipped | JaCoCo report generated; model row above reflects subsequent `mvn test` with final edge case |
| `mapper` (`mvn -Dtest=MapperTest test`) | Lulus; 17 berjalan; 3 test `suspected-bug` difilter | 17 lulus, 0 gagal/error/skipped | instruction 1239/1279 = 96.87%; line 335/347 = 96.54%; branch 126/136 = 92.65%; method 56/56; class 8/8 |
| `service` (`mvn -Dtest=ClinicServiceImplTest,UserServiceImplTest test`) | Lulus; 12 test | Full suite 183 lulus, 0 gagal/error/skipped | instruction 283/283 = 100%; line 67/67 = 100%; branch 12/12 = 100%; method 41/41; class 2/2 |
| Regression suite (`mvn test`, all current batches) | Lulus | 183 lulus, 0 gagal/error/skipped | JaCoCo updated after service batch |
| `security` + `util` (focused unit tests plus enabled-security Spring context) | Lulus; full run's initial H2 collision corrected by a unique test database URL | Full suite 192 lulus, 0 gagal/error/skipped | security: line 26/26, branch N/A, instruction 74/74, method 10/10, class 3/3; util: line 29/30, branch 10/10, instruction 112/115, method 8/9, class 2/2 |
| Regression suite (`mvn test`, security/util batch and final util assertions) | Lulus after isolating the enabled-security context database | 192 lulus, 0 gagal/error/skipped | JaCoCo report generated; util's only uncovered line is the implicit constructor of abstract `EntityUtils`, which cannot be instantiated; package line/branch gates pass |
| Application entrypoint (`mvn -Dtest=PetClinicApplicationTest test`) | Lulus; verifies `main` delegates exact application class and arguments without starting the app | 1 lulus, 0 gagal/error/skipped | root package line 3/3, instruction 8/8, method 2/2, class 1/1 |
| Mutation baseline (`mvn test-compile org.pitest:pitest-maven:mutationCoverage`) | Lulus dalam 26m57s; baseline sebelum penguatan mapper/config dan pemisahan tagged tests | 669 generated; PIT headline 566 killed (85%); XML: 562 KILLED, 94 SURVIVED, 9 NO_COVERAGE, 4 TIMED_OUT | Repeat planned after test-strengthening; review ongoing |
| Mapper/config strengthening (`mvn -Dtest=MapperTest,MapperSuspectedBugTest,SwaggerConfigTest,BasicAuthenticationConfigTest,ApplicationContextSpikeTest test`) | Lulus; suspected-bug cases remain tagged and filtered; OpenAPI, mapper fields, nested visits, and enabled security assertions strengthened | 21 lulus, 0 gagal/error/skipped | Package remeasurement pending full suite |
| Full regression (`mvn test`, mapper/config strengthening) | Lulus | 195 lulus, 0 gagal/error/skipped | JaCoCo: mapper 339/347 lines, 128/136 branches; all logic packages remain above 90% line / 85% branch |

JaCoCo menganalisis 65 class. Untuk batch JDBC, 14 class seluruhnya punya line coverage (methods 66/66, classes 14/14). Line 84-85 `JdbcSpecialtyRepositoryImpl` adalah catch `EmptyResultDataAccessException` pada `query` koleksi; empty result pada operasi tersebut berupa list kosong, sehingga catch ini tidak dapat dicapai melalui kontrak API query yang dipakai. Cabang `total == null` di `JdbcOwnerRepositoryImpl:111,210` tidak dapat dicapai dengan `SELECT COUNT(*)` standar, yang selalu menghasilkan satu baris non-null. Pada batch JPA, `JpaOwnerRepositoryImpl:123` satu cabang dan `JpaVisitRepositoryImpl:81-82` tidak tercakup karena metode delete terkait berisi test `suspected-bug` yang dikecualikan. Test JPA mengonfirmasi dua dugaan bug delete di atas. PITest belum dijalankan.

Batch `rest.controller` menguji semua controller yang berlogika serta `BindingErrorsResponse`. Clean JaCoCo batch: line 300/302 (99.34%), branch 85/86 (98.84%), method 60/60, class 10/10. Dua line yang belum tercakup berada pada handler `catch (JacksonException)` di `BindingErrorsResponse.toJSON`; serialisasi daftar yang hanya berisi empat field String tidak memicu kegagalan Jackson pada jalur yang tersedia. Run penuh awal menunjukkan satu kegagalan assertion test karena fixture helper menaruh nama pada `lastName` sementara assertion membaca `firstName`; assertion diperbaiki agar memeriksa field fixture yang benar. Bukan dugaan bug production. Eksekusi controller saat ini mencakup method invocation langsung untuk mengisolasi logika; `RootRestControllerTest` juga menggunakan MockMvc. PITest belum dijalankan.

Batch `rest.advice` clean run: 4 test lulus; JaCoCo line 45/45, branch 2/2, method 7/7, class 1/1 (100% untuk semua counter).

Batch `rest.validation` clean run: 4 test lulus; JaCoCo instruction 39/39, line 15/15, branch 6/6, method 2/2, class 1/1 (100% untuk semua counter). Validator memakai `LocalDate.now()` secara langsung; tes nilai valid yang berumur 49 tahun menghindari batas waktu harian, sementara tanggal jauh di masa depan/lampau memverifikasi pesan cabang invalid.

Batch `model` lulus pada full `mvn test` (suite 155 lulus). JaCoCo model: instruction 417/429 (97.20%), line 133/139 (95.68%), branch 18/18 (100%), method 71/74, class 11/11. Tiga metode yang belum tercakup adalah `Owner.setPetsInternal:87`, `Pet.setVisitsInternal:80`, dan `Vet.setSpecialtiesInternal:50` (dua line per metode); semuanya protected persistence hooks yang hanya meng-assign koleksi untuk mekanisme persistence, bukan perilaku bisnis publik. Target line/branch package terpenuhi. Model tests mencakup state `isNew`, pencarian/sortir pets, visits, specialties, relasi, role initialization, salinan koleksi, dan string representation.

Batch `mapper` targeted run awal: 17 test lulus, JaCoCo line 335/347 (96.54%), branch 126/136 (92.65%), method 56/56, class 8/8. Delapan sisa line berasal dari helper generated MapStruct yang null path-nya tidak dapat dipanggil melalui API publik: koleksi sumber `Owner.getPets()`/`Vet.getSpecialties()`/`Pet.getVisits()` selalu diinisialisasi menjadi list kosong, sementara helper `petDtoToOwner(null)` dan `visitDtoToPet(null)` didahului null guard pada method mapper publik. Hasil full clean yang lebih baru untuk mapper adalah line 331/343 dan branch 126/136.

Iterasi mutation pertama (669 mutant): PIT melaporkan headline 566 killed / 85%; XML status berisi 562 KILLED, 94 SURVIVED, 9 NO_COVERAGE, dan 4 TIMED_OUT. Penguatan sudah dilakukan untuk field mapping yang sebelumnya tidak punya assertion, nested Pet↔Visit collections, konfigurasi OpenAPI, serta authority/security beans. Tiga test null-collection suspected-bug dipindah dari `MapperTest` ke `MapperSuspectedBugTest` agar tagged behavior tidak mencampuri eksekusi test mapper normal PIT; tag dan input/ekspektasi tidak diubah. Full suite setelah penguatan lulus 195 test. Mutasi aritmetika kapasitas `roleDtoListToRoleSet` dinilai equivalent karena hanya mengubah preallocation Set, bukan isi atau perilaku koleksi. Mutasi null guards pada helper collection MapStruct hanya dapat membedakan null list yang tidak terjangkau lewat entity APIs (koleksi selalu terinisialisasi), sehingga kandidat equivalent. No-coverage pada `JpaVisitRepositoryImpl.delete` terkait test suspected-bug yang sengaja difilter; empat timeout ada pada extractor JDBC dan perlu dievaluasi setelah rerun.

Batch `security` dan `util`: kedua konfigurasi security diuji melalui konteks Spring aktif (disable default dan Basic Auth enabled), `Roles` diperiksa untuk authority yang tepat, `CallMonitoringAspect` mencakup jalur enabled/disabled, exception, hitungan/reset, dan hasil invoke, sedangkan `EntityUtils` diuji untuk match, ID tidak ditemukan, dan runtime type mismatch. Full suite lulus 192 test. JaCoCo security 26/26 lines dan util 29/30 lines; seluruh 10 util branches tercakup. Satu line yang tidak tercakup adalah constructor implisit `EntityUtils` (class abstract, constructor tidak dapat dipanggil tanpa membuat subclass); satu instruksi tersebut tidak memengaruhi target package ≥90% line/≥85% branch. Full suite pertama dengan keamanan aktif gagal karena context H2 memakai database `petclinic` yang sama, sehingga schema mencoba membuat index yang sudah ada (`IDX_VETS_LAST_NAME`). Test dikoreksi menggunakan URL database H2 unik `security-test`; rerun full suite sukses.

## Dugaan bug production tambahan

- `MapperSuspectedBugTest.shouldMapOwnerWithNullPetCollectionAsEmpty` (`@Tag("suspected-bug")`): input `OwnerDto.pets=null` ke `OwnerMapper.toOwner`; perilaku yang diharapkan adalah owner baru tanpa pets, aktual `NullPointerException` dari `new HashSet<>(null)` di `model.Owner.setPets:97`.
- `MapperSuspectedBugTest.shouldMapPetWithNullVisitCollectionAsEmpty` (`@Tag("suspected-bug")`): input `PetDto.visits=null` ke `PetMapper.toPet`; perilaku yang diharapkan adalah pet tanpa visits, aktual `NullPointerException` dari `new HashSet<>(null)` di `model.Pet.setVisits:90`.
- `MapperSuspectedBugTest.shouldMapVetWithNullSpecialtyCollectionAsEmpty` (`@Tag("suspected-bug")`): input `VetDto.specialties=null` ke `VetMapper.toVet`; perilaku yang diharapkan adalah vet tanpa specialties, aktual `NullPointerException` dari `new HashSet<>(null)` di `model.Vet.setSpecialties:61`.

Ketiga test mapper di atas tetap ada dan diberi tag, tetapi dikecualikan Surefire/PIT oleh konfigurasi yang sudah ada. Source production dan `pom.xml` tidak diubah.

Percobaan awal batch JDBC gagal saat startup konteks, bukan pada assertion: `JdbcSQLSyntaxErrorException: Index "IDX_VETS_LAST_NAME" already exists` saat script schema JDBC dijalankan. Konteks spike JPA dan konteks JDBC menggunakan nama database H2 sama di JVM yang sama (`DB_CLOSE_DELAY=-1`), sehingga database lama dipakai ulang. Perbaikan test: beri JDBC test URL database in-memory yang unik; tidak mengubah production atau `pom.xml`.

Run pertama setelah database dipisahkan berhasil memulai konteks tetapi dua assertion fixture keliru: `pet_id=7` memiliki dua visit di fixture (`1` diharapkan), dan visit terkait pet 7 adalah milik `Samantha` (test mengharapkan `Leo`). Setelah keduanya dikoreksi, run berikutnya menunjukkan tiga visit setelah test menambahkan visit baru (dua fixture + satu tambahan; test mengharapkan dua). Test diperbaiki dengan jumlah aktual yang dihitung dari fixture dan aksi test; tidak ada dugaan bug production.

## Dugaan bug production

- `repository.jpa.JpaRepositoryIntegrationTest.shouldDeleteOwnerAndCascadeToPetsAndVisits` (ditag `suspected-bug`): menghapus owner ID 6 yang memiliki pets ID 7 dan 8 serta visits. Perilaku seharusnya menghapus owner dan child rows; aktual `entityManager.flush()` gagal dengan `ConstraintViolationException` / `NULL not allowed for column "TYPE_ID"` ketika Hibernate mencoba mengosongkan `type_id`. Dugaan penyebab: `Pet.type` memakai `CascadeType.ALL`, sehingga delete owner cascading melalui pets ke tipe hewan yang dipakai bersama. Source production tidak diubah; test dikecualikan Surefire/PIT sesuai konfigurasi.
- `repository.jpa.JpaRepositoryIntegrationTest.shouldFindSaveUpdateAndDeleteVisit` dan `shouldDeleteDetachedVisit` (keduanya ditag `suspected-bug`): penghapusan visit baru untuk pet ID 7 setelah simpan/update/reload dan penghapusan visit fixture ID 1 dalam keadaan detached sama-sama seharusnya menghapus baris. Aktual, query JDBC setelah flush masih menemukan 1 baris untuk ID tersebut; skenario kedua juga gagal saat diuji sendiri. Source production tidak diubah; kedua test dikecualikan Surefire/PIT.

## Dependency test yang ditambahkan

Tidak ada.

## Status akhir: validasi setelah penguatan

### Stabilitas suite

| Run `mvn test` | Tests run | Failures | Errors | Skipped | Hasil |
|---|---:|---:|---:|---:|---|
| 1 | 195 | 0 | 0 | 0 | BUILD SUCCESS |
| 2 | 195 | 0 | 0 | 0 | BUILD SUCCESS |
| 3 | 195 | 0 | 0 | 0 | BUILD SUCCESS |

Ketiga run dilaksanakan berurutan setelah perubahan test terakhir. Ada 201 metode beranotasi test di source; 6 metode `suspected-bug` dikecualikan oleh konfigurasi yang sudah ada. Tidak ada `@Disabled`.

Kualitas test dihitung dari source test saat ini: 195 test aktif; 0 `@ParameterizedTest`; 693 pemanggilan assertion/verifikasi pada test aktif, rata-rata 3.55 per test. Kategori perilaku dibuat saling eksklusif dari nama test dan pola assertion (exception, boundary, negative, lalu happy path): happy path 115, boundary 56, negative 7, exception 17. Kategori ini merupakan klasifikasi statis berbasis nama/pola, bukan label JUnit eksplisit.

### JaCoCo akhir

Nilai dihitung dari `target/site/jacoco/jacoco.xml` setelah run ketiga; semua package yang memiliki logika memenuhi gate line ≥90% dan branch ≥85%.

| Package | Instruction | Branch | Line | Method | Class |
|---|---:|---:|---:|---:|---:|
| `petclinic` | 8/8 (100%) | N/A | 3/3 (100%) | 2/2 (100%) | 1/1 (100%) |
| `model` | 417/429 (97.2%) | 18/18 (100%) | 133/139 (95.7%) | 71/74 (95.9%) | 11/11 (100%) |
| `service` | 283/283 (100%) | 12/12 (100%) | 67/67 (100%) | 41/41 (100%) | 2/2 (100%) |
| `security` | 74/74 (100%) | N/A | 26/26 (100%) | 10/10 (100%) | 3/3 (100%) |
| `rest.validation` | 39/39 (100%) | 6/6 (100%) | 15/15 (100%) | 2/2 (100%) | 1/1 (100%) |
| `repository.jpa` | 517/534 (96.8%) | 26/30 (86.7%) | 107/109 (98.2%) | 38/39 (97.4%) | 7/7 (100%) |
| `mapper` | 1263/1279 (98.7%) | 128/136 (94.1%) | 319/327 (97.6%) | 56/56 (100%) | 8/8 (100%) |
| `rest.controller` | 1393/1396 (99.8%) | 85/86 (98.8%) | 301/303 (99.3%) | 60/60 (100%) | 10/10 (100%) |
| `config` | 59/59 (100%) | N/A | 20/20 (100%) | 4/4 (100%) | 1/1 (100%) |
| `repository.springdatajpa` | 166/166 (100%) | 12/12 (100%) | 32/32 (100%) | 8/8 (100%) | 4/4 (100%) |
| `util` | 112/115 (97.4%) | 10/10 (100%) | 29/30 (96.7%) | 8/9 (88.9%) | 2/2 (100%) |
| `repository.jdbc` | 1753/1764 (99.4%) | 50/52 (96.2%) | 397/399 (99.5%) | 66/66 (100%) | 14/14 (100%) |
| `rest.advice` | 213/213 (100%) | 2/2 (100%) | 48/48 (100%) | 7/7 (100%) | 1/1 (100%) |
| `repository` | N/A | N/A | N/A | N/A | N/A |

### PITest akhir

Rerun `mvn test-compile org.pitest:pitest-maven:mutationCoverage` berakhir `BUILD SUCCESS`. Mutation analysis memerlukan 20m02s; keseluruhan Maven build 21m25s. Laporan XML memiliki 668 mutant: 594 KILLED, 61 SURVIVED, 9 NO_COVERAGE, 4 TIMED_OUT. Skor efektif dari status XML adalah 594/(668−9) = 90.1%, di atas target 75%. Ringkasan konsol PIT menampilkan “Generated 668 mutations Killed 598 (90%)”; angka killed itu berbeda empat dari status XML, persis sejumlah TIMEOUT. Keduanya dicatat apa adanya, dan skor tabel dihitung konsisten dari status XML dengan NO_COVERAGE dikeluarkan dari denominator.

| Package | Generated | Killed | Survived | No coverage | Timed out | Score* |
|---|---:|---:|---:|---:|---:|---:|
| `config` | 9 | 8 | 1 | 0 | 0 | 88.9% |
| `mapper` | 207 | 188 | 13 | 6 | 0 | 93.5% |
| `model` | 50 | 49 | 1 | 0 | 0 | 98.0% |
| `repository.jdbc` | 81 | 62 | 15 | 0 | 4 | 76.5% |
| `repository.jpa` | 45 | 35 | 8 | 2 | 0 | 81.4% |
| `repository.springdatajpa` | 8 | 0 | 8 | 0 | 0 | 0.0% |
| `rest.advice` | 14 | 13 | 1 | 0 | 0 | 92.9% |
| `rest.controller` | 177 | 170 | 6 | 1 | 0 | 96.6% |
| `rest.validation` | 9 | 9 | 0 | 0 | 0 | 100% |
| `security` | 3 | 0 | 3 | 0 | 0 | 0.0% |
| `service` | 48 | 48 | 0 | 0 | 0 | 100% |
| `util` | 17 | 12 | 5 | 0 | 0 | 70.6% |

*Score package = killed / (generated − no coverage); timeout tetap di denominator. PIT melaporkan 107 tests examined dan 844 test executions.

#### Mutant yang masih SURVIVED dan alasan yang terindikasi

Status SURVIVED berarti suite aktif tidak membedakan hasil mutasi dari kode asli. Daftar berikut mempertahankan class, baris, mutator, dan penyebab test yang belum membuktikan perilaku; tidak mengklaim mutant ini equivalent tanpa bukti.

| Class:baris | Mutator/perilaku | Alasan yang terindikasi |
|---|---|---|
| `SwaggerConfig:66` | Menghapus `License.setExtensions` | Assertion config tidak memeriksa extensions license. |
| `PetMapperImpl:100,170,157,182`; `OwnerMapperImpl:108,121`; `VetMapperImpl:86,99`; `VisitMapperImpl:79`; `PetTypeMapperImpl:53` | Menghapus setter atau mengubah conditional hasil MapStruct | Beberapa nilai hasil mapping atau perilaku conditional alternatif belum dibedakan oleh assertion mapping. |
| `VisitMapperImpl:42` | Menghapus `Visit.setDate` | Nilai date pada output kasus terdampak belum diverifikasi. |
| `UserMapperImpl:112` (2 mutant) | Float division → multiplication; integer addition → subtraction | Suite tidak mengassert hasil numerik yang membedakan kedua operasi pada input pemicu. |
| `Vet:56` | Menghapus `List.sort` | Test model belum membuktikan urutan specialty setelah operasi sort. |
| `OwnerRestController:144,171`; `VetRestController:83,97` | Menghapus setter pada entity sebelum delegasi | Test controller belum memeriksa seluruh field entity yang diserahkan ke repository/service. |
| `BindingErrorsResponse:57`; `BindingError.toString:131` | Menghapus set object name; mengganti hasil string dengan kosong | Assertion response belum membuktikan object name dan format string pada jalur mutasi. |
| `ExceptionControllerAdvice:125` | Menghapus `addAllErrors` | Assertion advice belum membuktikan keseluruhan error binding dimasukkan ke respons. |
| `JdbcOwnerRepositoryImpl:90,105,179,204`; `JdbcVetRepositoryImpl:146,150`; `JdbcVisitRepositoryImpl$JdbcVisitRowMapperExt:167,173` | Menghapus pemuatan relasi/delegasi update atau setter relasi | Hasil relasi dan efek update terkait tidak sepenuhnya diassert pada semua jalur. |
| `JdbcVetRepositoryImpl:100`; `JdbcVisitRepositoryImpl$JdbcVisitRowMapperExt:154`; `JdbcPetRowMapper:35`; `JdbcVisitRowMapper:35` | Menghapus set specialty/date/birthDate/ID | Hasil field mapping spesifik belum dibuktikan terhadap nilai berbeda yang menyingkap mutant. |
| `JdbcOwnerRepositoryImpl:111,210` | Mengubah conditional `total == null` | `SELECT COUNT(*)` standar tidak menghasilkan null; cabang null tidak dapat dicapai melalui operasi repository saat ini. |
| `JdbcUserRepositoryImpl:53` | Mengganti `getByUsername` dengan null | Assertion pemanggil belum membedakan hasil lookup null pada konteks mutation. |
| `JpaOwnerRepositoryImpl:123`; `JpaPetRepositoryImpl:79,80`; `JpaPetTypeRepositoryImpl:77`; `JpaSpecialtyRepositoryImpl:74` (2); `JpaVetRepositoryImpl:59,67` | Conditional persist/remove dan pemanggilan `EntityManager` | Test tidak membuktikan semua jalur persist-versus-update/delete lewat state database/interaksi; kasus delete yang bertag tetap dikecualikan. |
| Keempat `SpringData*RepositoryImpl` (Pet, PetType, Specialty, Visit), baris 38/41/42 | Conditional dan `EntityManager.remove` | Efek delete/conditional belum terdeteksi assertion aktif; tidak ada mutant package ini yang terbunuh, sehingga perlu perhatian lanjutan meski skor total gate lewat. |
| `BasicAuthenticationConfig:28,42`; `DisableSecurityConfig:31` | Mengembalikan null dari bean encoder/filter chain | Test konteks membuktikan konfigurasi berjalan, tetapi tidak mengassert hasil bean metode tersebut secara langsung dalam eksekusi PIT. |
| `CallMonitoringAspect:70,71,86,89` | Mengubah conditional, matematika waktu, return, atau `StopWatch.stop` | Nilai waktu dan cabang kondisi/stop belum seluruhnya diperiksa dengan nilai assertion yang membedakan mutasi. |

#### Mutant NO_COVERAGE dan TIMED_OUT

| Class:baris | Status dan alasan |
|---|---|
| `OwnerMapperImpl:109,122`; `PetMapperImpl:158,183`; `VetMapperImpl:87,100` | NO_COVERAGE pada helper generated list conversion; report line coverage mencakup jalur publik, tetapi helper yang dimutasi tidak dipilih/terjangkau sebagai unit test PIT tersendiri. |
| `BindingErrorsResponse:89` | NO_COVERAGE pada `JacksonException.printStackTrace`; jalur serialization failure tidak dipicu oleh test aktif. |
| `JpaVisitRepositoryImpl:81` (2 mutant) | NO_COVERAGE pada conditional/remove untuk delete visit; test delete bersangkutan berstatus `suspected-bug` dan difilter. |
| `JdbcPetVisitExtractor:38,43,44,46` (4 mutant) | TIMED_OUT saat analisis mutasi pada `mapPrimaryKey`/`mapForeignKey`; run melaporkan tidak ada test lebih dari 2 detik, jadi timeout terjadi dalam eksekusi mutant PIT, bukan timeout test suite biasa. Penyebab lebih spesifik belum ditentukan. |

Status gate: inventaris punya test atau pengecualian terdokumentasi; seluruh package logika melewati target JaCoCo; skor mutation total melewati 75%; seluruh tiga run stabil dan tidak ada `@Disabled`. Namun, iterasi mutation belum sepenuhnya ditutup sesuai strategi: 61 survivor masih menunjukkan assertion/interaksi yang dapat diperkuat, dan empat timeout belum memiliki diagnosis akar penyebab yang dapat diverifikasi. Karena itu angka threshold lulus, tetapi saya tidak menyatakan seluruh pekerjaan sebagai sign-off kualitas final. Tidak ada perubahan pada `src/main`, `pom.xml`, atau dependency.
