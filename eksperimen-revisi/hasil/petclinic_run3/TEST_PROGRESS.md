# Test suite progress

## Langkah 0: baseline dan inventaris

- Maven: 3.9.16; Java runtime: 26.0.2; compiler target: release 17.
- Framework: Spring Boot 4.0.6, Spring MVC, Spring Data JPA/JDBC, Jakarta Validation, MapStruct 1.6.3.
- Test dependencies already present (no additions): `spring-boot-starter-test` (JUnit Jupiter, Mockito, AssertJ), `spring-boot-starter-webmvc-test`, `spring-boot-starter-data-jpa-test`, `spring-boot-starter-security-test`, `mockito-core`, and JSONPath.
- Surefire excludes `suspected-bug`; PITest also excludes this tag. JaCoCo 0.8.16 excludes generated OpenAPI DTO/API sources. PITest 1.22.1 and JUnit 5 plugin 1.2.3 are configured.
- The compiler is configured with MapStruct annotation processing and Java release 17. No warning-as-error setting was found in the project POM.
- `mvn clean test` baseline: **BUILD SUCCESS**, zero test sources/tests; JaCoCo skipped its report because no execution data file existed.
- Baseline warnings: the OpenAPI build emitted JDK `sun.misc.Unsafe` deprecation notices and an absent `JAVA_POST_PROCESS_FILE` notice; neither failed the build.

### Inventory: handwritten source classes and planned test files

Every `src/main/java` Java file is listed below. `package-info.java` is excluded as package documentation only; contract-only interfaces and the validation annotation are explicitly exempted under the user's allowed exclusion rules. MapStruct interfaces are tested through their generated runtime implementations.

| Class/file | Planned test |
|---|---|
| `PetClinicApplication` | `PetClinicApplicationTest` |
| `config/SwaggerConfig` | `SwaggerConfigTest` |
| `mapper/OwnerMapper` | `MapperBehaviorTest` |
| `mapper/PetMapper` | `MapperBehaviorTest` |
| `mapper/PetTypeMapper` | `MapperBehaviorTest` |
| `mapper/SpecialtyMapper` | `MapperBehaviorTest` |
| `mapper/UserMapper` | `MapperBehaviorTest` |
| `mapper/VetMapper` | `MapperBehaviorTest` |
| `mapper/VisitMapper` | `MapperBehaviorTest` |
| `model/BaseEntity` | `ModelBehaviorTest` |
| `model/NamedEntity` | `ModelBehaviorTest` |
| `model/Owner` | `ModelBehaviorTest` |
| `model/Person` | `ModelBehaviorTest` |
| `model/Pet` | `ModelBehaviorTest` |
| `model/PetType` | `ModelBehaviorTest` |
| `model/Role` | `ModelBehaviorTest` |
| `model/Specialty` | `ModelBehaviorTest` |
| `model/User` | `ModelBehaviorTest` |
| `model/Vet` | `ModelBehaviorTest` |
| `model/Visit` | `ModelBehaviorTest` |
| `repository/OwnerRepository` | Exempt: interface has no default method |
| `repository/PetRepository` | Exempt: interface has no default method |
| `repository/PetTypeRepository` | Exempt: interface has no default method |
| `repository/SpecialtyRepository` | Exempt: interface has no default method |
| `repository/UserRepository` | Exempt: interface has no default method |
| `repository/VetRepository` | Exempt: interface has no default method |
| `repository/VisitRepository` | Exempt: interface has no default method |
| `repository/jdbc/JdbcOwnerRepositoryImpl` | `JdbcRepositorySpikeTest` |
| `repository/jdbc/JdbcPet` | `JdbcRepositorySpikeTest` |
| `repository/jdbc/JdbcPetRepositoryImpl` | `JdbcRepositorySpikeTest` |
| `repository/jdbc/JdbcPetRowMapper` | `JdbcRepositorySpikeTest` |
| `repository/jdbc/JdbcPetTypeRepositoryImpl` | `JdbcRepositorySpikeTest` |
| `repository/jdbc/JdbcPetVisitExtractor` | `JdbcRepositorySpikeTest` |
| `repository/jdbc/JdbcSpecialtyRepositoryImpl` | `JdbcRepositorySpikeTest` |
| `repository/jdbc/JdbcUserRepositoryImpl` | `JdbcRepositorySpikeTest` |
| `repository/jdbc/JdbcVetRepositoryImpl` | `JdbcRepositorySpikeTest` |
| `repository/jdbc/JdbcVisitRepositoryImpl` | `JdbcRepositorySpikeTest` |
| `repository/jdbc/JdbcVisitRowMapper` | `JdbcRepositorySpikeTest` |
| `repository/jpa/JpaOwnerRepositoryImpl` | `JpaRepositoryIntegrationTest` |
| `repository/jpa/JpaPetRepositoryImpl` | `JpaRepositoryIntegrationTest` |
| `repository/jpa/JpaPetTypeRepositoryImpl` | `JpaRepositoryIntegrationTest` |
| `repository/jpa/JpaSpecialtyRepositoryImpl` | `JpaRepositoryIntegrationTest` |
| `repository/jpa/JpaUserRepositoryImpl` | `JpaRepositoryIntegrationTest` |
| `repository/jpa/JpaVetRepositoryImpl` | `JpaRepositoryIntegrationTest` |
| `repository/jpa/JpaVisitRepositoryImpl` | `JpaRepositoryIntegrationTest` |
| `repository/springdatajpa/PetRepositoryOverride` | Exempt: interface has no default method |
| `repository/springdatajpa/PetTypeRepositoryOverride` | Exempt: interface has no default method |
| `repository/springdatajpa/SpecialtyRepositoryOverride` | Exempt: interface has no default method |
| `repository/springdatajpa/VisitRepositoryOverride` | Exempt: interface has no default method |
| `repository/springdatajpa/SpringDataOwnerRepository` | Exempt: interface has no default method |
| `repository/springdatajpa/SpringDataPetRepository` | Exempt: interface has no default method |
| `repository/springdatajpa/SpringDataPetRepositoryImpl` | `SpringDataRepositoryImplTest`, `SpringDataRepositoryDeleteDispatchTest` |
| `repository/springdatajpa/SpringDataPetTypeRepository` | Exempt: interface has no default method |
| `repository/springdatajpa/SpringDataPetTypeRepositoryImpl` | `SpringDataRepositoryImplTest` |
| `repository/springdatajpa/SpringDataSpecialtyRepository` | Exempt: interface has no default method |
| `repository/springdatajpa/SpringDataSpecialtyRepositoryImpl` | `SpringDataRepositoryImplTest` |
| `repository/springdatajpa/SpringDataUserRepository` | Exempt: interface has no default method |
| `repository/springdatajpa/SpringDataVetRepository` | Exempt: interface has no default method |
| `repository/springdatajpa/SpringDataVisitRepository` | Exempt: interface has no default method |
| `repository/springdatajpa/SpringDataVisitRepositoryImpl` | `SpringDataRepositoryImplTest`, `SpringDataRepositoryDeleteDispatchTest` |
| `repository/jdbc/package-info.java` | Exempt: package documentation only |
| `repository/jpa/package-info.java` | Exempt: package documentation only |
| `rest/advice/ExceptionControllerAdvice` | `ExceptionControllerAdviceTest` |
| `rest/controller/BindingErrorsResponse` | `BindingErrorsResponseTest` |
| `rest/controller/OwnerRestController` | `OwnerRestControllerTest` |
| `rest/controller/PetRestController` | `PetRestControllerTest` |
| `rest/controller/PetTypeRestController` | `PetTypeRestControllerTest` |
| `rest/controller/RootRestController` | `RootRestControllerTest` |
| `rest/controller/SpecialtyRestController` | `SpecialtyRestControllerTest` |
| `rest/controller/UserRestController` | `UserRestControllerTest` |
| `rest/controller/VetRestController` | `VetRestControllerTest` |
| `rest/controller/VisitRestController` | `VisitRestControllerTest` |
| `rest/validation/PetAgeValidation` | Exempt: annotation declaration only |
| `rest/validation/PetAgeValidator` | `PetAgeValidatorTest` |
| `rest/package-info.java` | Exempt: package documentation only |
| `model/package-info.java` | Exempt: package documentation only |
| `repository/package-info.java` | Exempt: package documentation only |
| `service/ClinicService` | Exempt: interface has no default method |
| `service/ClinicServiceImpl` | `ClinicServiceImplTest` |
| `service/UserService` | Exempt: interface has no default method |
| `service/UserServiceImpl` | `UserServiceImplTest` |
| `security/BasicAuthenticationConfig` | `SecurityConfigurationTest` |
| `security/DisableSecurityConfig` | `SecurityConfigurationTest` |
| `security/Roles` | `SecurityConfigurationTest` |
| `util/CallMonitoringAspect` | `CallMonitoringAspectTest` |
| `util/EntityUtils` | `EntityUtilsTest` |

Generated `rest/dto/**` and `rest/api/**` sources are omitted from this handwritten-source inventory because both JaCoCo and PITest explicitly exclude them in `pom.xml`.

### Test batch and measurement log

The batch rows below are historical checkpoints. The final clean measurements later in this file supersede their earlier counters.

| Batch/phase | Status | Test count | JaCoCo | PITest |
|---|---|---:|---|---|
| Baseline / Langkah 0 | Complete | 0 | No execution data | Not run |
| Technique spikes | Complete: pure unit, Mockito service, H2/JDBC repository, standalone MockMvc, Spring application/security configuration, MapStruct mapper | 8 passed, 0 failed/errors/skipped | Initial report generated; package breakdown pending | Not run |
| JDBC repository package | Complete | 8 passed, 0 failed/errors/skipped | Latest clean full-suite report: line 397/399 (99.50%); branch 50/52 (96.15%) | Awaiting fresh PIT |
| JPA repository package | Complete | 9 passed, 0 failed/errors/skipped (2 tagged tests excluded) | Clean full-suite report: line 106/109 (97.25%); branch 26/30 (86.67%) | Not run |
| Spring Data JPA repository package | Complete: package gates met; managed-delete failures remain documented/tagged | 7 passed, 0 failed/errors/skipped (3 tagged tests excluded) | Latest clean full-suite report: line 30/30 (100%); branch 12/12 (100%) | Awaiting fresh PIT |
| Model package | Complete | 9 passed, 0 failed/errors/skipped | Clean full-suite report: line 133/139 (95.68%); branch 18/18 (100%) | Not run |
| Service package | Complete | 9 passed, 0 failed/errors/skipped | Latest clean full-suite report: line 66/66 (100%); branch 12/12 (100%) | Awaiting fresh PIT |
| Mapper package | Complete | 7 passed, 0 failed/errors/skipped (3 suspected-bug tests excluded) | Latest clean full-suite report: line 319/327 (97.55%); branch 128/136 (94.12%) | Awaiting fresh PIT |
| REST controller package | Complete | 31 passed; 0 failed/errors/skipped | Latest clean full-suite report: line 300/302 (99.34%); branch 85/86 (98.84%) | Awaiting fresh PIT |
| REST advice package | Complete | 4 passed; 0 failed/errors/skipped | Clean full-suite report: line 45/45 (100%); branch 2/2 (100%) | Not run |
| Application/config/security/validation | Complete | 7 added tests across these packages; 0 failures/errors/skipped | Latest clean full-suite report: application line 3/3; config 21/21; security 26/26; validation line 17/17 and branch 6/6 | Awaiting fresh PIT |
| Utility package | Complete | 6 passed; 0 failed/errors/skipped | Clean full-suite report: line 29/30 (96.67%); branch 9/10 (90%) | Not run |

Dependencies added: none.

Spike validation: `mvn test` — **BUILD SUCCESS**, 8 tests, 0 failures, 0 errors, 0 skipped. The in-memory JDBC repository test persisted and read an owner; the app/security beans were created; all four other testing techniques compiled and passed.

JDBC batch validation: `mvn -Dtest=JdbcRepositorySpikeTest test` — **BUILD SUCCESS**, 8 tests, 0 failures, 0 errors, 0 skipped. Clean full-suite JaCoCo totals above exceed the requested line/branch gates. Remaining uncovered JDBC lines are `JdbcSpecialtyRepositoryImpl:84` (a catch for `EmptyResultDataAccessException` around `query`, which returns an empty collection rather than throwing for no rows); the two uncovered owner branches are defensive `total == null` fallbacks at `JdbcOwnerRepositoryImpl:111` and `:210`, where `COUNT(*)` returns a non-null result for H2.

JPA batch validation: `mvn -Dtest=JpaRepositoryIntegrationTest test` — **BUILD SUCCESS**, 9 tests, 0 failures, 0 errors, 0 skipped; 2 `suspected-bug` tests are excluded as configured. Clean full-suite JaCoCo totals above exceed package gates. Two non-covered PetType branches/lines remain; all other JPA implementation lines and branches exercised by tests.

Mapper batch validation: `mvn -Dtest=MapperBehaviorTest test` — **BUILD SUCCESS**, 7 tests, 0 failures, 0 errors, 0 skipped. All seven mapper interfaces are exercised through Spring-injected MapStruct implementations, including nested owner/pet/visit mappings, field DTOs, role/specialty collections, and null/empty collection behavior. The null visit-collection reproduction is tagged `suspected-bug`; see the issue list below.

REST batch validation by the delegated agent: the focused selector covering seven REST controllers, binding-error serialization, and exception advice — **BUILD SUCCESS**, 31 tests initially, followed by 4 passing exception-advice tests after covering the missing branch. The final clean full suite includes 29 controller-package and 4 advice tests, all passing.

Application/config/security/validation/utility batch: the application bootstrap, OpenAPI metadata, BCrypt/security chain, PetAgeValidator, and CallMonitoringAspect/EntityUtils tests all pass as part of the full suite. PetAgeValidator's future and too-old cases use a parameterized test. No test dependencies were added.

Final clean full-suite validation: `mvn clean test` — **BUILD SUCCESS**, 103 tests, 0 failures, 0 errors, 0 skipped. After the final test change, three consecutive `mvn test` runs each also reported 103 tests, 0 failures, 0 errors, and 0 skipped. Package-level JaCoCo and PIT results are recorded in the final report below. The profile-specific Spring integration tests use isolated in-memory H2 databases. No production source, `pom.xml`, or test dependencies were changed.

Build follow-up: one PIT attempt after an incremental build reported 10 baseline test failures caused by generated `PetDto.class` bytecode containing unresolved-compilation stubs for `PetAgeValidation`. A clean rebuild regenerated valid classes; `javap` confirmed the stubs were gone, the full suite passed, and the subsequent full PIT run succeeded. An assertion-metrics helper initially invoked the unavailable Python launcher; the counts were recomputed successfully with PowerShell. No tools or dependencies were installed.

Final PIT validation: `mvn test-compile org.pitest:pitest-maven:mutationCoverage -Dthreads=1` — **BUILD SUCCESS**; 668 mutants, 636 strictly killed, 21 survived, 7 no coverage, 4 timed out, and 0 run errors. PIT's HTML report shows mutation coverage 640/668 (95.81%; PIT includes the four timeouts in its detected count) and test strength 640/661 (96.82%, excluding no-coverage mutants). Strictly killed / generated is 636/668 (95.21%), also above the 75% gate.

### Final JaCoCo coverage limitations

- Every package containing logic meets the requested JaCoCo thresholds (line >= 90%, branch >= 85%). Remaining uncovered lines and their reasons are listed in the final report below. The tagged null-collection reproductions remain excluded by the configured Surefire/PIT filters.

## Known issues and suspected production bugs

Production sources are read-only for this task.

- `JpaPetRepositoryImpl.delete(Pet)` (`JpaRepositoryIntegrationTest.shouldDeleteManagedPetAndItsVisits`, tagged): a managed pet with a persisted visit produces `OptimisticLockException` at flush (`DELETE FROM Pet` removes the row before `EntityManager.remove` schedules another delete). Expected: successful cascade deletion. Production method: `src/main/java/org/springframework/samples/petclinic/repository/jpa/JpaPetRepositoryImpl.java:74`.
- `JpaVisitRepositoryImpl.delete(Visit)` (`JpaRepositoryIntegrationTest.shouldDeleteDetachedVisit`, tagged): deleting a detached persisted visit and flushing leaves the row in H2 (count remains 1). Expected: row removed. Production method: `src/main/java/org/springframework/samples/petclinic/repository/jpa/JpaVisitRepositoryImpl.java:80`.
- `SpringDataPetRepositoryImpl.delete(Pet)` (`SpringDataRepositoryImplTest.shouldDeleteManagedPetAndCascadeVisits`, tagged): a managed pet with a persisted visit triggers a Hibernate `TransientPropertyValueException` when flushing after the bulk delete and managed-entity removal. Expected: successful cascade deletion. Production method: `src/main/java/org/springframework/samples/petclinic/repository/springdatajpa/SpringDataPetRepositoryImpl.java:37`.
- `SpringDataPetRepositoryImpl.delete(Pet)` (`SpringDataRepositoryImplTest.shouldDeleteManagedPetWithoutVisits`, tagged): deleting a managed pet without visits throws `OptimisticLockException` at flush after the bulk delete and entity removal. Expected: successful deletion. Production method: `src/main/java/org/springframework/samples/petclinic/repository/springdatajpa/SpringDataPetRepositoryImpl.java:37`.
- `SpringDataVisitRepositoryImpl.delete(Visit)` (`SpringDataRepositoryImplTest.shouldDeleteManagedVisit`, tagged): a managed persisted visit produces `OptimisticLockException` at flush (`DELETE` is issued by the bulk query and then again by `EntityManager.remove`). Expected: successful deletion. Production method: `src/main/java/org/springframework/samples/petclinic/repository/springdatajpa/SpringDataVisitRepositoryImpl.java:38`.
- `PetMapper.toPet(PetDto)` (`MapperBehaviorTest.shouldMapPetWhenVisitCollectionIsNull`, tagged): a `PetDto` with `visits == null` throws `NullPointerException` in `Pet.setVisits` (`new HashSet<>(null)`). Expected: null collection input maps without throwing and results in an empty visits collection. Production model method: `src/main/java/org/springframework/samples/petclinic/model/Pet.java:90`; mapper implementation is generated.
- `OwnerMapper.toOwner(OwnerDto)` (`MapperBehaviorTest.shouldMapOwnerWhenPetCollectionIsNull`, tagged): an `OwnerDto` with `pets == null` throws `NullPointerException` in `Owner.setPets` (`new HashSet<>(null)`). Expected: a null collection maps without throwing and results in an empty pet collection. Production method: `src/main/java/org/springframework/samples/petclinic/model/Owner.java:97`.
- `VetMapper.toVet(VetDto)` (`MapperBehaviorTest.shouldMapVetWhenSpecialtyCollectionIsNull`, tagged): a `VetDto` with `specialties == null` throws `NullPointerException` in `Vet.setSpecialties` (`new HashSet<>(null)`). Expected: a null collection maps without throwing and results in an empty specialty collection. Production method: `src/main/java/org/springframework/samples/petclinic/model/Vet.java:61`.

## Final authoritative report

This section supersedes earlier coverage and mutation snapshots in this progress file.

### JaCoCo by package

Counters are covered / total; packages with no branch instructions show `—`.

| Package | Instruction | Branch | Line | Method | Class |
|---|---:|---:|---:|---:|---:|
| `org.springframework.samples.petclinic` | 8/8 | — | 3/3 | 2/2 | 1/1 |
| `org.springframework.samples.petclinic.config` | 59/59 | — | 21/21 | 4/4 | 1/1 |
| `org.springframework.samples.petclinic.model` | 421/429 | 18/18 | 134/138 | 72/74 | 11/11 |
| `org.springframework.samples.petclinic.service` | 283/283 | 12/12 | 66/66 | 41/41 | 2/2 |
| `org.springframework.samples.petclinic.security` | 71/71 | — | 26/26 | 10/10 | 3/3 |
| `org.springframework.samples.petclinic.rest.validation` | 39/39 | 6/6 | 17/17 | 2/2 | 1/1 |
| `org.springframework.samples.petclinic.repository.jpa` | 519/540 | 27/30 | 113/114 | 39/39 | 7/7 |
| `org.springframework.samples.petclinic.mapper` | 1263/1279 | 128/136 | 319/327 | 56/56 | 8/8 |
| `org.springframework.samples.petclinic.rest.controller` | 1393/1396 | 85/86 | 301/302 | 60/60 | 10/10 |
| `org.springframework.samples.petclinic.repository.springdatajpa` | 172/172 | 12/12 | 30/30 | 8/8 | 4/4 |
| `org.springframework.samples.petclinic.util` | 112/115 | 9/10 | 27/28 | 8/9 | 2/2 |
| `org.springframework.samples.petclinic.repository.jdbc` | 1754/1765 | 50/52 | 448/449 | 66/66 | 14/14 |
| `org.springframework.samples.petclinic.rest.advice` | 213/213 | 2/2 | 48/48 | 7/7 | 1/1 |

No JaCoCo-included production class has 0% line coverage (92 included classes).

Uncovered lines:

- `model/Vet.java:50-51` and `model/Pet.java:80-81`: protected `setSpecialtiesInternal` / `setVisitsInternal` assignment helpers are not invoked by the public model operations exercised here; collection behavior is covered through the public setters and adders.
- `repository/jpa/JpaPetTypeRepositoryImpl.java:84`: explicit per-visit deletion inside the pet-type cleanup loop. The H2 integration case with a pet and visit exercises the ORM cascade, which removes the related rows before this explicit loop body is reached.
- Generated mapper null-list guards: `mapper/PetMapperImpl.java:158,171,183`, `mapper/OwnerMapperImpl.java:109,122`, `mapper/VetMapperImpl.java:87,100`, and `mapper/VisitMapperImpl.java:80`. Null-collection cases that reach these branches are the tagged suspected-bug reproductions; the protected VisitMapper helper is not directly reachable with a null argument through the public mapper entry point.
- `rest/controller/BindingErrorsResponse.java:89`: Jackson serialization catch path; the response contains strings and does not produce a serialization exception in the exercised public API.
- `util/EntityUtils.java:33`: implicit constructor of an abstract utility class. The false type-check branch at line 47 is incompatible with type-safe `Collection<T>` / `Class<T>` calls; exercising it would require raw or unchecked inputs.
- `repository/jdbc/JdbcSpecialtyRepositoryImpl.java:85`: `EmptyResultDataAccessException` catch around `NamedParameterJdbcTemplate.query`; an empty query result is returned as an empty list rather than throwing.

Remaining JaCoCo branch misses are `JpaVisitRepositoryImpl.java:81`, `JpaPetTypeRepositoryImpl.java:77,83`, the generated mapper null checks listed above, `BindingErrorsResponse.java:49`, `EntityUtils.java:47`, and the `COUNT(*) == null` fallbacks at `JdbcOwnerRepositoryImpl.java:111,210`. These are respectively managed/detached cleanup or loop sides, null-list conversion sides excluded with suspected-bug tests, serialization validation, an invalid raw-generic case, and defensive branches unreachable because SQL `COUNT(*)` returns a non-null value. All package gates still pass.

### PITest by package

PIT score below is `(killed + timed out) / generated`, matching the HTML mutation-coverage numerator; timeout status is also shown separately and is not described as a strict kill.

| Package | Generated | Killed | Survived | No coverage | Timed out | PIT score |
|---|---:|---:|---:|---:|---:|---:|
| `config` | 9 | 9 | 0 | 0 | 0 | 100.00% |
| `mapper` | 207 | 191 | 10 | 6 | 0 | 92.27% |
| `model` | 50 | 50 | 0 | 0 | 0 | 100.00% |
| `repository.jdbc` | 81 | 74 | 3 | 0 | 4 | 96.30% |
| `repository.jpa` | 45 | 40 | 5 | 0 | 0 | 88.89% |
| `repository.springdatajpa` | 8 | 6 | 2 | 0 | 0 | 75.00% |
| `rest.advice` | 14 | 13 | 1 | 0 | 0 | 92.86% |
| `rest.controller` | 177 | 176 | 0 | 1 | 0 | 99.44% |
| `rest.validation` | 9 | 9 | 0 | 0 | 0 | 100.00% |
| `security` | 3 | 3 | 0 | 0 | 0 | 100.00% |
| `service` | 48 | 48 | 0 | 0 | 0 | 100.00% |
| `util` | 17 | 17 | 0 | 0 | 0 | 100.00% |
| **Total** | **668** | **636** | **21** | **7** | **4** | **95.81%** |

Surviving mutants and rationale:

- `mapper/PetMapperImpl.java:157,170,182`, `OwnerMapperImpl.java:108,121`, `VetMapperImpl.java:86,99`: `RemoveConditionalMutator_EQUAL_ELSE` mutations of MapStruct-generated null-list guards. Their null inputs are only reached by suspected-bug tagged cases, which PIT intentionally excludes. Removing the guard changes the internal failure location but not the public mapper's observed null-input `NullPointerException`.
- `mapper/VisitMapperImpl.java:79`: `RemoveConditionalMutator_EQUAL_ELSE` mutation of a null guard in a protected generated helper; public mapper methods guard their inputs before this helper can receive null.
- `mapper/UserMapperImpl.java:112` (two `MathMutator` variants): mutation changes the initial capacity estimate for the generated role set, not set contents or observable mapping behavior.
- `repository/jdbc/JdbcOwnerRepositoryImpl.java:111,210`: `RemoveConditionalMutator_EQUAL_ELSE` mutations remove the `COUNT(*) == null` fallback; database `COUNT(*)` is non-null, making the mutation equivalent for query results.
- `repository/jpa/JpaOwnerRepositoryImpl.java:123`, `JpaSpecialtyRepositoryImpl.java:74`, `JpaPetTypeRepositoryImpl.java:77`, `JpaVisitRepositoryImpl.java:81`, `JpaVetRepositoryImpl.java:67`, `repository/springdatajpa/SpringDataSpecialtyRepositoryImpl.java:38`, `SpringDataPetTypeRepositoryImpl.java:42`: `RemoveConditionalMutator_EQUAL_ELSE` mutations remove the `EntityManager.contains` choice before `merge` / `remove`. Merging a managed entity returns its managed instance; the detached path already uses merge, so the resulting removal is equivalent.
- `repository/jdbc/JdbcUserRepositoryImpl.java:53`: `NullReturnValsMutator` changes the private `getByUsername` return value, which is ignored by its caller; the query side effect and caller behavior are unchanged.
- `rest/advice/ExceptionControllerAdvice.java:125`: `VoidMethodCallMutator` removes `addAllErrors` on a local `BindingErrorsResponse` that is not returned; the response is built directly from the binding result, so the mutation is equivalent.

No-coverage mutants:

- `mapper/PetMapperImpl.java:158,183`, `OwnerMapperImpl.java:109,122`, `VetMapperImpl.java:87,100`: `EmptyObjectReturnValsMutator` replaces null-list returns with empty lists in protected conversion helpers; normal tests do not supply null collections, and the suspected-bug cases are excluded from PIT.
- `rest/controller/BindingErrorsResponse.java:89`: `VoidMethodCallMutator` removes `JacksonException.printStackTrace`; no tested serializable response triggers the catch path.

Timed-out mutants (all in `repository/jdbc/JdbcPetVisitExtractor`): line 38 (`mapPrimaryKey` return 0), line 43 (conditional removal), and lines 44 and 46 (`mapForeignKey` return 0). Four timeouts were reported; PIT's summary counts them as detected, while this report keeps the timeout status explicit.

### Test quality and final gates

- 25 test source files; 106 `@Test` definitions plus 2 parameterized definitions. Eight `suspected-bug` methods are excluded; 100 active test definitions expand to 103 Surefire executions.
- Primary test intent by method name (exclusive priority: exception, negative, boundary, happy path): 4 exception, 28 negative, 8 boundary, 60 happy-path definitions. These are reporting categories, not JUnit tags; some test bodies verify more than one path.
- Two parameterized test definitions cover five input invocations. Static assertion/verification expressions (JUnit/AssertJ assertions, Mockito verifications, and MockMvc `andExpect`) total 660 when parameterized invocations are expanded, averaging 6.41 per executed test.
- `@Disabled` count: 0. `suspected-bug` tags: 8. Test dependencies added: none. Plugin configuration and all `src/main` files remain unchanged.
- Final `mvn clean test`: 103 tests, 0 failures, 0 errors, 0 skipped. Three consecutive final `mvn test` runs each: 103 tests, 0 failures, 0 errors, 0 skipped.
