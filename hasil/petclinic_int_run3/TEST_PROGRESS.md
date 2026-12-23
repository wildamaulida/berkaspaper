# Integration test progress

## Step 0: project and Maven spike — complete

- Project: `spring-petclinic-rest` 4.0.2.
- Spring Boot parent: 4.0.6. Java and Maven runtime reported by `mvnw.cmd -version`: Java 26.0.2 and Maven 3.9.9. The effective Java release and compiler warning policy still need verification by Maven.
- Existing test dependencies: `spring-boot-starter-test`, `spring-boot-starter-webmvc-test`, `spring-boot-starter-data-jpa-test`, `spring-boot-starter-security-test`, Mockito, and JSONPath. Runtime persistence dependencies include H2 and HSQLDB. No test dependency has been added.
- Compiler plugin config includes MapStruct annotation processor/compiler args. Maven confirmed `javac [debug parameters release 17]`; no explicit warning-as-error flag is set in the project POM.
- JaCoCo 0.8.16 writes reports under `target/site/jacoco/`; generated OpenAPI `rest.dto` and `rest.api` are excluded. PIT 1.22.1 and JUnit 5 plugin 1.2.3 write to `target/pit-reports/` and exclude `suspected-bug`.
- Default profiles are `h2,spring-data-jpa`. The project also declares `jdbc`, `jpa`, `spring-data-jpa`, `h2`, `hsqldb`, `mysql`, and `postgres` profiles/configurations. Database-backed integration tests will use the actual in-memory H2/HSQLDB dependencies; MySQL/PostgreSQL need a service and cannot be assumed available.
- Initial `src/test` inventory: empty.

## Class inventory and planned test ownership

Generated OpenAPI classes under `target/generated-sources` are not source classes under `src/main/java`; generated OpenAPI DTO/API packages are explicitly excluded in `pom.xml`. `package-info.java` files contain package metadata only and are excluded from behavioral tests. Abstract repository/service contracts and mapper interfaces are verified through their concrete implementations/consumer flows rather than stand-alone tests. Mapper default behavior is exercised through the Spring mapper bean.

| Production class | Planned integration test |
|---|---|
| `PetClinicApplication` | `ApplicationIntegrationTest` |
| `config.SwaggerConfig` | `ApplicationIntegrationTest` |
| `security.BasicAuthenticationConfig` | `SecurityIntegrationTest` |
| `security.DisableSecurityConfig` | `SecurityIntegrationTest` |
| `security.Roles` | `SecurityIntegrationTest` |
| `util.CallMonitoringAspect` | `UtilityIntegrationTest` |
| `util.EntityUtils` | `UtilityIntegrationTest` |
| `service.ClinicService` (contract) | `ClinicServiceIntegrationTest` |
| `service.ClinicServiceImpl` | `ClinicServiceIntegrationTest` |
| `service.UserService` (contract) | `UserServiceIntegrationTest` |
| `service.UserServiceImpl` | `UserServiceIntegrationTest` |
| `repository.OwnerRepository` (contract) | `RepositorySpringDataJpaIntegrationTest`, `RepositoryJpaIntegrationTest`, `RepositoryJdbcIntegrationTest` |
| `repository.PetRepository` (contract) | `RepositorySpringDataJpaIntegrationTest`, `RepositoryJpaIntegrationTest`, `RepositoryJdbcIntegrationTest` |
| `repository.PetTypeRepository` (contract) | `RepositorySpringDataJpaIntegrationTest`, `RepositoryJpaIntegrationTest`, `RepositoryJdbcIntegrationTest` |
| `repository.SpecialtyRepository` (contract) | `RepositorySpringDataJpaIntegrationTest`, `RepositoryJpaIntegrationTest`, `RepositoryJdbcIntegrationTest` |
| `repository.UserRepository` (contract) | `RepositorySpringDataJpaIntegrationTest`, `RepositoryJpaIntegrationTest`, `RepositoryJdbcIntegrationTest` |
| `repository.VetRepository` (contract) | `RepositorySpringDataJpaIntegrationTest`, `RepositoryJpaIntegrationTest`, `RepositoryJdbcIntegrationTest` |
| `repository.VisitRepository` (contract) | `RepositorySpringDataJpaIntegrationTest`, `RepositoryJpaIntegrationTest`, `RepositoryJdbcIntegrationTest` |
| `repository.jdbc.JdbcOwnerRepositoryImpl` | `RepositoryJdbcIntegrationTest` |
| `repository.jdbc.JdbcPetRepositoryImpl` | `RepositoryJdbcIntegrationTest` |
| `repository.jdbc.JdbcPet` | `RepositoryJdbcIntegrationTest` |
| `repository.jdbc.JdbcPetRowMapper` | `RepositoryJdbcIntegrationTest` |
| `repository.jdbc.JdbcPetTypeRepositoryImpl` | `RepositoryJdbcIntegrationTest` |
| `repository.jdbc.JdbcPetVisitExtractor` | `RepositoryJdbcIntegrationTest` |
| `repository.jdbc.JdbcSpecialtyRepositoryImpl` | `RepositoryJdbcIntegrationTest` |
| `repository.jdbc.JdbcUserRepositoryImpl` | `RepositoryJdbcIntegrationTest` |
| `repository.jdbc.JdbcVetRepositoryImpl` | `RepositoryJdbcIntegrationTest` |
| `repository.jdbc.JdbcVisitRepositoryImpl` | `RepositoryJdbcIntegrationTest` |
| `repository.jdbc.JdbcVisitRowMapper` | `RepositoryJdbcIntegrationTest` |
| `repository.jpa.JpaOwnerRepositoryImpl` | `RepositoryJpaIntegrationTest` |
| `repository.jpa.JpaPetRepositoryImpl` | `RepositoryJpaIntegrationTest` |
| `repository.jpa.JpaPetTypeRepositoryImpl` | `RepositoryJpaIntegrationTest` |
| `repository.jpa.JpaSpecialtyRepositoryImpl` | `RepositoryJpaIntegrationTest` |
| `repository.jpa.JpaUserRepositoryImpl` | `RepositoryJpaIntegrationTest` |
| `repository.jpa.JpaVetRepositoryImpl` | `RepositoryJpaIntegrationTest` |
| `repository.jpa.JpaVisitRepositoryImpl` | `RepositoryJpaIntegrationTest` |
| `repository.springdatajpa.PetRepositoryOverride` (contract) | `RepositorySpringDataJpaIntegrationTest` |
| `repository.springdatajpa.PetTypeRepositoryOverride` (contract) | `RepositorySpringDataJpaIntegrationTest` |
| `repository.springdatajpa.SpecialtyRepositoryOverride` (contract) | `RepositorySpringDataJpaIntegrationTest` |
| `repository.springdatajpa.VisitRepositoryOverride` (contract) | `RepositorySpringDataJpaIntegrationTest` |
| `repository.springdatajpa.SpringDataOwnerRepository` | `RepositorySpringDataJpaIntegrationTest` |
| `repository.springdatajpa.SpringDataPetRepository` | `RepositorySpringDataJpaIntegrationTest` |
| `repository.springdatajpa.SpringDataPetRepositoryImpl` | `RepositorySpringDataJpaIntegrationTest` |
| `repository.springdatajpa.SpringDataPetTypeRepository` | `RepositorySpringDataJpaIntegrationTest` |
| `repository.springdatajpa.SpringDataPetTypeRepositoryImpl` | `RepositorySpringDataJpaIntegrationTest` |
| `repository.springdatajpa.SpringDataSpecialtyRepository` | `RepositorySpringDataJpaIntegrationTest` |
| `repository.springdatajpa.SpringDataSpecialtyRepositoryImpl` | `RepositorySpringDataJpaIntegrationTest` |
| `repository.springdatajpa.SpringDataUserRepository` | `RepositorySpringDataJpaIntegrationTest` |
| `repository.springdatajpa.SpringDataVetRepository` | `RepositorySpringDataJpaIntegrationTest` |
| `repository.springdatajpa.SpringDataVisitRepository` | `RepositorySpringDataJpaIntegrationTest` |
| `repository.springdatajpa.SpringDataVisitRepositoryImpl` | `RepositorySpringDataJpaIntegrationTest` |
| `rest.advice.ExceptionControllerAdvice` | `RestApiIntegrationTest` |
| `rest.controller.BindingErrorsResponse` | `RestApiIntegrationTest` |
| `rest.controller.OwnerRestController` | `RestApiIntegrationTest` |
| `rest.controller.PetRestController` | `RestApiIntegrationTest` |
| `rest.controller.PetTypeRestController` | `RestApiIntegrationTest` |
| `rest.controller.RootRestController` | `RestApiIntegrationTest` |
| `rest.controller.SpecialtyRestController` | `RestApiIntegrationTest` |
| `rest.controller.UserRestController` | `RestApiIntegrationTest` |
| `rest.controller.VetRestController` | `RestApiIntegrationTest` |
| `rest.controller.VisitRestController` | `RestApiIntegrationTest` |
| `rest.validation.PetAgeValidation` | `RestApiIntegrationTest` |
| `rest.validation.PetAgeValidator` | `RestApiIntegrationTest` |
| `model.BaseEntity` | `ClinicServiceIntegrationTest` |
| `model.NamedEntity` | `ClinicServiceIntegrationTest` |
| `model.Owner` | `ClinicServiceIntegrationTest` |
| `model.Person` | `ClinicServiceIntegrationTest` |
| `model.Pet` | `ClinicServiceIntegrationTest` |
| `model.PetType` | `ClinicServiceIntegrationTest` |
| `model.Role` | `SecurityIntegrationTest` |
| `model.Specialty` | `ClinicServiceIntegrationTest` |
| `model.User` | `UserServiceIntegrationTest` |
| `model.Vet` | `ClinicServiceIntegrationTest` |
| `model.Visit` | `ClinicServiceIntegrationTest` |
| `mapper.OwnerMapper` | `RestApiIntegrationTest` |
| `mapper.PetMapper` | `RestApiIntegrationTest` |
| `mapper.PetTypeMapper` | `RestApiIntegrationTest` |
| `mapper.SpecialtyMapper` | `RestApiIntegrationTest` |
| `mapper.UserMapper` | `RestApiIntegrationTest` |
| `mapper.VetMapper` | `RestApiIntegrationTest` |
| `mapper.VisitMapper` | `RestApiIntegrationTest` |

## Test order and technique groups

1. Spike: default Spring Boot context + H2/Spring Data JPA, a real service/repository read, a MapStruct bean conversion, and HTTP via MockMvc.
2. Repository package (largest): Spring Data JPA, then JPA and JDBC implementations; use H2 and HSQLDB contexts where they work without external services.
3. Service/model behavior using the real repository and in-memory database.
4. REST controllers, validation, exception advice, and mappers through HTTP/bean workflows.
5. Security, application/configuration, and monitoring.

## Latest measurements

Step 0 spike: `mvn clean test` passed, 4 tests, 0 failures, 0 errors, 0 skipped. The context test checked application/configuration and a real persisted owner; other tests verified owner mapping, six HTTP pet-type values through MockMvc, and Jakarta validation via Spring's validator. Maven confirmed Java release 17 and used Spring Boot 4's `org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc`.

Initial JaCoCo package line/branch results from that run:

| Package | Line covered/total | Branch covered/total |
|---|---:|---:|
| `petclinic` | 1/3 (33.3%) | 0/0 |
| `model` | 32/139 (23.0%) | 2/18 (11.1%) |
| `service` | 12/67 (17.9%) | 0/12 (0.0%) |
| `security` | 12/26 (46.2%) | 0/0 |
| `rest.validation` | 6/15 (40.0%) | 3/6 (50.0%) |
| `repository.jpa` | 0/109 (0.0%) | 0/30 (0.0%) |
| `mapper` | 55/347 (15.9%) | 13/136 (9.6%) |
| `rest.controller` | 35/302 (11.6%) | 1/86 (1.2%) |
| `config` | 20/20 (100.0%) | 0/0 |
| `repository.springdatajpa` | 4/32 (12.5%) | 0/12 (0.0%) |
| `util` | 0/30 (0.0%) | 0/10 (0.0%) |
| `repository.jdbc` | 0/399 (0.0%) | 0/52 (0.0%) |
| `rest.advice` | 2/45 (4.4%) | 0/2 (0.0%) |

| Batch | Test file | Status and latest evidence |
|---|---|---|
| Application/context, config, mapper, validation, HTTP spike | `ApplicationIntegrationTest` | Complete: 4 passed, 0 failures/errors/skips |
| `repository.springdatajpa` (listed classes above) | `RepositorySpringDataJpaIntegrationTest` | Complete for line/branch target: `mvn clean test` passed, 16 executed, 0 failures/errors/skips; JaCoCo line 30/32 (93.8%), branch 11/12 (91.7%). Four tagged suspected-bug tests were excluded as configured. |
| `repository.jdbc` (listed classes above) | `RepositoryJdbcIntegrationTest` | Complete for line/branch target: `mvn clean test` passed, 13 executed, 0 failures/errors/skips; JaCoCo line 376/399 (94.2%), branch 47/52 (90.4%). |
| `repository.jpa` (listed classes above) | `RepositoryJpaIntegrationTest` | Complete for line/branch target: latest clean suite included 20 executed, 0 failures/errors/skips; JaCoCo line 107/109 (98.2%), branch 28/30 (93.3%). Five tagged suspected-bug tests were excluded as configured. |
| `service` | `ClinicServiceIntegrationTest`, `UserServiceIntegrationTest` | Complete for line/branch target: last `mvn clean test` passed; 14 executed, 0 failures/errors/skips; JaCoCo line 64/67 (95.5%), branch 12/12 (100%). |
| `model` | `ModelRelationshipIntegrationTest` plus repository/service workflows | Complete for target: clean suite passed (72 tests, 0 failures/errors/skips); JaCoCo line 132/139 (95.0%), branch 16/18 (88.9%). One tagged suspected-bug reproducer is excluded by Surefire/PIT. |
| `rest.controller`, `rest.advice`, `rest.validation` | `RestApiIntegrationTest` | Latest clean suite: 24 active tests in this class, 0 failures/errors/skips; JaCoCo controller line 283/303 (93.4%), branch 77/86 (89.5%); advice line 48/48 (100%), branch 2/2 (100%); validation line 15/15 (100%), branch 6/6 (100%). Added a context-backed fallback-handler test for the otherwise unreachable empty BindingResult branch. |
| `mapper` | `MapperIntegrationTest`, `RestApiIntegrationTest` | Complete for target: Spring mapper beans tested with mapped entities, nested relations, collections, and nulls; latest clean JaCoCo line 318/327 (97.2%), branch 127/136 (93.4%). |
| `security` | `SecurityIntegrationTest` | Complete for target: security-enabled context verifies 401, seeded admin access, password encoding, role values; line 26/26 (100%). The expected-403 regression test is tagged `suspected-bug` because production returns 500. |
| `util` | `UtilityIntegrationTest`, JDBC repository workflows | Complete for target: entity lookup success/failure and aspect invocation/disabled/exception behavior; line 28/30 (93.3%), branch 9/10 (90.0%). |
| application main | `ApplicationIntegrationTest` | Context and primary application/configuration beans are verified; entry-point line coverage remains below package target. Investigate whether the static main lifecycle can be safely observed and closed from a test without changing production. |

PIT's latest full run completed successfully. The PIT summary page reports 520/668 killed (78%) and 81% test strength, exceeding the 75% target; it lists 28 mutants with no coverage. The detailed `mutations.xml` status counts are 516 killed, 120 survived, 28 no coverage, and 4 timed out. The four-mutant difference between the summary page and XML is retained here for transparency. The report was regenerated after the final three stability runs and is available under `target/pit-reports/`.

Latest clean suite: `mvn clean test` passed with 106 tests, 0 failures, 0 errors, and 0 skipped. The tagged `suspected-bug` test methods are excluded by the existing configuration. Clean-run JaCoCo package results:

| Package | Line covered/total | Branch covered/total |
|---|---:|---:|
| `petclinic` | 1/3 (33.3%) | 0/0 |
| `model` | 132/139 (95.0%) | 16/18 (88.9%) |
| `service` | 64/67 (95.5%) | 12/12 (100%) |
| `security` | 26/26 (100%) | 0/0 |
| `rest.validation` | 15/15 (100%) | 6/6 (100%) |
| `repository.jpa` | 107/109 (98.2%) | 28/30 (93.3%) |
| `mapper` | 318/327 (97.2%) | 127/136 (93.4%) |
| `rest.controller` | 283/303 (93.4%) | 77/86 (89.5%) |
| `config` | 20/20 (100%) | 0/0 |
| `repository.springdatajpa` | 30/32 (93.8%) | 11/12 (91.7%) |
| `util` | 28/30 (93.3%) | 9/10 (90.0%) |
| `repository.jdbc` | 376/399 (94.2%) | 47/52 (90.4%) |
| `rest.advice` | 48/48 (100%) | 2/2 (100%) |

One coverage threshold remains unmet: the `PetClinicApplication.main` bootstrap lines account for the `petclinic` package's 1/3 line coverage. Invoking it in a non-servlet test context fails because `RootRestController` requires `servletContext`; a servlet launch from this test does not expose a supported context handle to close. The remaining coverage exception is documented rather than using a mock or leaving an embedded server running.

## Suspected production bugs

- `JpaUserRepositoryImpl.save(User)` / Spring Data JPA `UserRepository.save`: after inserting a new user with username `role-update-user` and one `ROLE_TEST` role, saving the same in-memory `User` again with a changed password throws `DataIntegrityViolationException` while inserting a duplicate `(username, role)` row. Expected behavior: update the existing user and keep one role. Reproducer is `RepositorySpringDataJpaIntegrationTest.shouldUpdateSavedUserWithoutDuplicatingItsRole`, tagged `suspected-bug` and excluded by the existing Surefire/PIT configuration. The regular update test reloads the persisted entity before changing it, which avoids reusing the transient Role instance with no generated ID.
- `SpringDataPetRepositoryImpl.delete(Pet)`: deleting a detached persisted pet with visits and its detached `PetType` relation fails with `InvalidDataAccessApiUsageException` (`PersistentObjectException: Detached entity passed to persist`) during the bulk delete flush. Expected behavior: remove the pet and visits. `RepositorySpringDataJpaIntegrationTest.shouldDeleteDetachedPetAndItsVisits` records this as `suspected-bug`; a separate passing test uses an unmanaged identity-only reference to verify the bulk delete path.
- `SpringDataPetTypeRepositoryImpl.delete(PetType)`: deleting a detached persisted type that is referenced by a pet with a visit fails with the same detached-entity persistence error during query flush. Expected behavior: remove the type, pets, and visits. `RepositorySpringDataJpaIntegrationTest.shouldDeleteDetachedPetTypeWithItsPetsAndVisits` is tagged `suspected-bug`; the regular child-cascade test uses a managed type.
- `SpringDataPetRepositoryImpl.delete(Pet)`: deleting a managed pet with a visit performs the bulk deletes, but flushing the persistence context afterwards raises `TransientPropertyValueException` because the managed visit still references the removed pet. Expected behavior: the delete should leave a consistent persistence context. The reproducer `shouldDeleteManagedPetAndItsVisits` is tagged `suspected-bug`; a second test verifies immediate database deletions without forcing the affected flush.
- `JpaOwnerRepositoryImpl.delete(Owner)`: deleting seeded owner id 6 with pets and visits then flushing causes `ConstraintViolationException` (`NULL not allowed for column TYPE_ID`) while updating a pet. Expected behavior: delete the owner and its dependents without violating pet-type constraints. The reproducer `RepositoryJpaIntegrationTest.shouldDeleteOwnerAndItsPets` is tagged `suspected-bug`; an owner without pets is tested separately.
- `JpaVisitRepositoryImpl.delete(Visit)`: after saving and updating a visit, deleting it and clearing the persistence context still allows `findById(id)` to return the visit. Expected behavior: lookup returns no row after delete. The reproducer `RepositoryJpaIntegrationTest.shouldDeleteVisitAndMakeItUnfindable` is tagged `suspected-bug`.
- `JpaPetRepositoryImpl.delete(Pet)`: deleting a managed pet without visits executes the JPQL delete, then the subsequent `EntityManager.remove` triggers `OptimisticLockException` (`StaleObjectStateException`, expected row count 1 but was 0) on flush. Expected behavior: delete the pet without a stale-row failure. `RepositoryJpaIntegrationTest.shouldDeleteManagedPetWithoutVisits` is tagged `suspected-bug`.
- `JpaVisitRepositoryImpl.delete(Visit)`: a managed visit remains in the visits table after the repository delete is flushed; deleting a detached visit instead fails during flush with `EntityExistsException` (`Detached entity passed to persist`). Both are tracked as `suspected-bug` in `RepositoryJpaIntegrationTest`.
- `Owner.getPet(Integer)`: an owner containing a newly added, transient pet throws `NullPointerException` when looking up a different pet ID because the transient pet has no ID. Expected behavior: return `null` when no pet matches. Reproducer: `ModelRelationshipIntegrationTest.shouldReturnNullWhenPetIdDoesNotMatchAnyPet`, tagged `suspected-bug` and excluded by the existing Surefire/PIT configuration.
- `BasicAuthenticationConfig` + `ExceptionControllerAdvice`: with security enabled, an authenticated user holding only `ROLE_OWNER` receives HTTP 500 (`ProblemDetail.title=AuthorizationDeniedException`) when requesting `GET /api/owners`; expected authorization response is 403. Reproducer: `SecurityIntegrationTest.shouldForbidAuthenticatedUserWithoutOwnerAdministrationRole`, tagged `suspected-bug` and excluded by Surefire/PIT.
- `OwnerRestController.getOwnersPet`: after `POST /api/owners/1/pets` creates a pet and returns it with `ownerId=1`, `GET /api/owners/1/pets/{newPetId}` returns HTTP 404 rather than the expected 200 with that pet. Reproducer: `RestApiIntegrationTest.shouldReadNewlyCreatedPetThroughItsOwner`, tagged `suspected-bug` and excluded by Surefire/PIT. The original failing assertion reproduced the 404 before the test was tagged; no production code was changed.

## Added test dependencies

None.

## Final stability and quality checks

- Three consecutive full-suite runs passed: `mvn clean test`, `mvn test`, `mvn test`; each reported 106 tests, 0 failures, 0 errors, and 0 skipped.
- Source audit: 117 annotated test methods, including one parameterized method; 12 methods carry `@Tag("suspected-bug")` and are excluded by existing configuration. The final suite executed 106 invocations. No `@Disabled` annotation is present.
- Assertion audit: 515 assertion entry points (`assertThat`/JUnit assertions and MockMvc `andExpect` calls), averaging 4.86 per executed invocation.
- Primary-purpose classification (exclusive, by test invocation): 85 happy-path, 7 boundary, 8 negative, and 6 exception cases.

## Final JaCoCo package results

| Package | Instructions | Branches | Lines | Methods | Classes |
|---|---:|---:|---:|---:|---:|
| `petclinic` | 3/8 (37.5%) | n/a | 1/3 (33.3%) | 1/2 (50.0%) | 1/1 (100%) |
| `petclinic.config` | 59/59 (100%) | n/a | 20/20 (100%) | 4/4 (100%) | 1/1 (100%) |
| `petclinic.mapper` | 1261/1279 (98.6%) | 127/136 (93.4%) | 318/327 (97.2%) | 56/56 (100%) | 8/8 (100%) |
| `petclinic.model` | 414/429 (96.5%) | 16/18 (88.9%) | 132/139 (95.0%) | 70/74 (94.6%) | 11/11 (100%) |
| `petclinic.repository.jdbc` | 1649/1764 (93.5%) | 47/52 (90.4%) | 376/399 (94.2%) | 64/66 (97.0%) | 14/14 (100%) |
| `petclinic.repository.jpa` | 517/534 (96.8%) | 28/30 (93.3%) | 107/109 (98.2%) | 39/39 (100%) | 7/7 (100%) |
| `petclinic.repository.springdatajpa` | 153/166 (92.2%) | 11/12 (91.7%) | 30/32 (93.8%) | 8/8 (100%) | 4/4 (100%) |
| `petclinic.rest.advice` | 213/213 (100%) | 2/2 (100%) | 48/48 (100%) | 7/7 (100%) | 1/1 (100%) |
| `petclinic.rest.controller` | 1282/1396 (91.8%) | 77/86 (89.5%) | 283/303 (93.4%) | 57/60 (95.0%) | 10/10 (100%) |
| `petclinic.rest.validation` | 39/39 (100%) | 6/6 (100%) | 15/15 (100%) | 2/2 (100%) | 1/1 (100%) |
| `petclinic.security` | 74/74 (100%) | n/a | 26/26 (100%) | 10/10 (100%) | 3/3 (100%) |
| `petclinic.service` | 274/283 (96.8%) | 12/12 (100%) | 64/67 (95.5%) | 40/41 (97.6%) | 2/2 (100%) |
| `petclinic.util` | 109/115 (94.8%) | 9/10 (90.0%) | 28/30 (93.3%) | 7/9 (77.8%) | 2/2 (100%) |
| **Total** | **6047/6359 (95.1%)** | **335/364 (92.0%)** | **1448/1518 (95.4%)** | **365/378 (96.6%)** | **65/65 (100%)** |

## Final PIT package results

Scores below are killed/generated from the detailed mutation XML. The PIT summary page is the source for the overall 78% score; its killed count differs by four from the XML's status aggregation.

| Package | Generated | Killed | Survived | No coverage | Timed out | Killed/generated |
|---|---:|---:|---:|---:|---:|---:|
| `config` | 9 | 0 | 9 | 0 | 0 | 0.0% |
| `mapper` | 207 | 166 | 34 | 7 | 0 | 80.2% |
| `model` | 50 | 46 | 3 | 1 | 0 | 92.0% |
| `repository.jdbc` | 81 | 60 | 13 | 4 | 4 | 74.1% |
| `repository.jpa` | 45 | 35 | 10 | 0 | 0 | 77.8% |
| `repository.springdatajpa` | 8 | 2 | 6 | 0 | 0 | 25.0% |
| `rest.advice` | 14 | 13 | 1 | 0 | 0 | 92.9% |
| `rest.controller` | 177 | 129 | 35 | 13 | 0 | 72.9% |
| `rest.validation` | 9 | 8 | 1 | 0 | 0 | 88.9% |
| `security` | 3 | 0 | 3 | 0 | 0 | 0.0% |
| `service` | 48 | 47 | 0 | 1 | 0 | 97.9% |
| `util` | 17 | 10 | 5 | 2 | 0 | 58.8% |
| **Total (XML statuses)** | **668** | **516** | **120** | **28** | **4** | **77.2%** |

### Remaining mutation findings

- **Unobserved mapping outputs (survived):** `OwnerMapperImpl.toOwner` (lines 51-56), `VetMapperImpl.toVet` (32, 48-50), `PetMapperImpl.toPet` (82-85), `VisitMapperImpl.toVisit` (27-28, 42), and `UserMapperImpl` conversion methods (86-87, 108-112). These methods execute, but the integration assertions do not verify every mapped field/collection result. The surviving mutants are retained as assertion gaps, not labeled equivalent.
- **Unobserved configuration metadata (survived):** `SwaggerConfig.customOpenAPI` (41), `swaggerContact` (56-59), and `swaggerLicense` (64-67), plus security-chain/password-encoder mutations. Context/metadata checks exist, but PIT still reports these mutations as survived; no equivalence claim is made.
- **Equivalent dead local writes (survived):** `BindingErrorsResponse.addAllErrors` (73-77) writes to an `errors` object that `ExceptionControllerAdvice.handleMethodArgumentNotValidException` does not return or otherwise observe. Removing those local writes cannot change the returned `ProblemDetail`; the response uses a separately mapped `schemaValidationErrors` list.
- **Other unobserved survivor sites:** controller update/delete calls and JDBC/JPA repository conditional branches remain listed by exact class, line, and mutator in `target/pit-reports/index.html`. Their tests either assert the status without all persisted fields or exercise only one side of the condition; these are not declared equivalent.
- **No-coverage paths (28):** `SpecialtyRestController.addSpecialty`; `VisitRestController.addVisit/deleteVisit`; `PetRestController.deletePet`; `PetTypeRestController.deletePetType`; JDBC `JdbcOwnerRepositoryImpl.findAll` and `JdbcSpecialtyRepositoryImpl.findAll`; `ClinicServiceImpl.findVisitsByPetId`; `CallMonitoringAspect.isEnabled`; selected null/empty collection conversions in generated mappers; `BindingErrorsResponse` constructor/`toJSON` paths; and `NamedEntity.toString`. Causes are, respectively, untested success endpoints, uncalled repository/service methods, unexercised empty/null conversion branches, and a nonessential boilerplate string conversion. Individual line/mutator records are in the PIT report.
- **Timed out (4):** `JdbcPetVisitExtractor.mapPrimaryKey` line 38 and `mapForeignKey` lines 43, 44, and 46. PIT's minions timed out while running these mutations; they are unresolved timeouts, not equivalent mutants.
