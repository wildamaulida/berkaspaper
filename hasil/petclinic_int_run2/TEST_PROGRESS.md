# Test Progress

## Langkah 0 — project reconnaissance and clean baseline

- Project: `spring-petclinic-rest` 4.0.2; Spring Boot parent 4.0.6.
- Java: compiler output confirms release 17; Maven Wrapper is 3.9.9 and both Maven/Java enforcer checks passed.
- Test stack already present: Spring Boot starter test, MVC test, Data JPA test, Security test, JUnit 5, Mockito, JSONPath. No additional test dependency planned.
- In-memory database drivers already present at runtime: H2 and HSQLDB. MySQL/PostgreSQL profiles are also configured, but require external database services and are not assumed available for deterministic integration tests.
- JaCoCo 0.8.16 creates reports during `test`; bundle limits are 85% line and 66% branch in `verify`. PITest 1.22.1 with JUnit 5 plugin 1.2.3 uses DEFAULTS and excludes `suspected-bug`.
- Surefire excludes `suspected-bug`; do not change plugin configuration. Generated OpenAPI `rest.dto` and `rest.api` are excluded from JaCoCo and PIT.
- Compiler config uses MapStruct annotation processing and does not configure warnings as errors.
- `mvnw.cmd clean test` baseline: **BUILD SUCCESS**, no tests discovered/executed; JaCoCo skipped its report because no `jacoco.exec` existed. No coverage/mutation number is available from the baseline.
- Initial `src/test` inventory: empty.

## Inventory and planned integration-test mapping

Each listed implementation/logical class is planned for an integration test running a Spring context. Repository/database tests will use actual H2/HSQLDB data, REST tests use MockMvc, and model/mapper behavior is exercised through application flows rather than isolated unit tests.

| Production class | Planned test file / disposition |
|---|---|
| `PetClinicApplication` | `ApplicationIntegrationTest.java` |
| `config.SwaggerConfig` | `IntegrationTechniqueSpikeTest.java` (application context and configuration bean) |
| `security.BasicAuthenticationConfig` | `SecurityIntegrationTest.java` |
| `security.DisableSecurityConfig` | `SecurityIntegrationTest.java` |
| `security.Roles` | `SecurityIntegrationTest.java` |
| `util.CallMonitoringAspect` | `UtilityIntegrationTest.java` (Spring AOP with a real repository) |
| `util.EntityUtils` | `UtilityIntegrationTest.java` (database-backed entity collection) |
| `service.ClinicService` | Excluded from standalone test: interface with no default method; implementation contract exercised by `ServiceIntegrationTest.java` |
| `service.ClinicServiceImpl` | `ServiceIntegrationTest.java` |
| `service.UserService` | Excluded from standalone test: interface with no default method; implementation contract exercised by `ServiceIntegrationTest.java` |
| `service.UserServiceImpl` | `ServiceIntegrationTest.java` |
| `mapper.OwnerMapper` | `MapperIntegrationTest.java` and `RestIntegrationTest.java`; interface has no hand-written implementation |
| `mapper.PetMapper` | `MapperIntegrationTest.java` and `RestIntegrationTest.java`; interface has no hand-written implementation |
| `mapper.PetTypeMapper` | `MapperIntegrationTest.java` and `RestIntegrationTest.java`; interface has no hand-written implementation |
| `mapper.SpecialtyMapper` | `MapperIntegrationTest.java` and `RestIntegrationTest.java`; interface has no hand-written implementation |
| `mapper.UserMapper` | `MapperIntegrationTest.java` and `RestIntegrationTest.java`; interface has no hand-written implementation |
| `mapper.VetMapper` | `MapperIntegrationTest.java` and `RestIntegrationTest.java`; interface has no hand-written implementation |
| `mapper.VisitMapper` | `MapperIntegrationTest.java` and `RestIntegrationTest.java`; interface has no hand-written implementation |
| `model.BaseEntity` | `ServiceIntegrationTest.java` and repository integration flows |
| `model.NamedEntity` | `ModelIntegrationTest.java` and REST/repository integration flows |
| `model.Owner` | `ModelIntegrationTest.java` and REST/repository integration flows |
| `model.Person` | `ModelIntegrationTest.java` and REST/repository integration flows |
| `model.Pet` | `ModelIntegrationTest.java` and REST/repository integration flows |
| `model.PetType` | `ModelIntegrationTest.java` and REST/repository integration flows |
| `model.Role` | `ModelIntegrationTest.java` and `ServiceIntegrationTest.java` |
| `model.Specialty` | `ModelIntegrationTest.java` and REST/repository integration flows |
| `model.User` | `ModelIntegrationTest.java` and `ServiceIntegrationTest.java` |
| `model.Vet` | `ModelIntegrationTest.java` and REST/repository integration flows |
| `model.Visit` | `ModelIntegrationTest.java` and REST/repository integration flows |
| `repository.OwnerRepository` | Excluded from standalone test: interface without default methods; exercised through each active repository profile |
| `repository.PetRepository` | Excluded from standalone test: interface without default methods; exercised through each active repository profile |
| `repository.PetTypeRepository` | Excluded from standalone test: interface without default methods; exercised through each active repository profile |
| `repository.SpecialtyRepository` | Excluded from standalone test: interface without default methods; exercised through each active repository profile |
| `repository.UserRepository` | Excluded from standalone test: interface without default methods; exercised through each active repository profile |
| `repository.VetRepository` | Excluded from standalone test: interface without default methods; exercised through each active repository profile |
| `repository.VisitRepository` | Excluded from standalone test: interface without default methods; exercised through each active repository profile |
| `repository.jdbc.JdbcOwnerRepositoryImpl` | `JdbcRepositoryIntegrationTest.java` |
| `repository.jdbc.JdbcPetRepositoryImpl` | `JdbcRepositoryIntegrationTest.java` |
| `repository.jdbc.JdbcPetTypeRepositoryImpl` | `JdbcRepositoryIntegrationTest.java` |
| `repository.jdbc.JdbcSpecialtyRepositoryImpl` | `JdbcRepositoryIntegrationTest.java` |
| `repository.jdbc.JdbcUserRepositoryImpl` | `JdbcRepositoryIntegrationTest.java` |
| `repository.jdbc.JdbcVetRepositoryImpl` | `JdbcRepositoryIntegrationTest.java` |
| `repository.jdbc.JdbcVisitRepositoryImpl` | `JdbcRepositoryIntegrationTest.java` |
| `repository.jdbc.JdbcPet` | `JdbcRepositoryIntegrationTest.java` (through JDBC mapping/persistence flow) |
| `repository.jdbc.JdbcPetRowMapper` | `JdbcRepositoryIntegrationTest.java` |
| `repository.jdbc.JdbcPetVisitExtractor` | `JdbcRepositoryIntegrationTest.java` |
| `repository.jdbc.JdbcVisitRowMapper` | `JdbcRepositoryIntegrationTest.java` |
| `repository.jpa.JpaOwnerRepositoryImpl` | `JpaRepositoryIntegrationTest.java` |
| `repository.jpa.JpaPetRepositoryImpl` | `JpaRepositoryIntegrationTest.java` |
| `repository.jpa.JpaPetTypeRepositoryImpl` | `JpaRepositoryIntegrationTest.java` |
| `repository.jpa.JpaSpecialtyRepositoryImpl` | `JpaRepositoryIntegrationTest.java` |
| `repository.jpa.JpaUserRepositoryImpl` | `JpaRepositoryIntegrationTest.java` |
| `repository.jpa.JpaVetRepositoryImpl` | `JpaRepositoryIntegrationTest.java` |
| `repository.jpa.JpaVisitRepositoryImpl` | `JpaRepositoryIntegrationTest.java` |
| `repository.springdatajpa.PetRepositoryOverride` | Excluded from standalone test: profile interface without default methods; exercised through Spring Data JPA repository |
| `repository.springdatajpa.PetTypeRepositoryOverride` | Excluded from standalone test: profile interface without default methods; exercised through Spring Data JPA repository |
| `repository.springdatajpa.SpecialtyRepositoryOverride` | Excluded from standalone test: profile interface without default methods; exercised through Spring Data JPA repository |
| `repository.springdatajpa.VisitRepositoryOverride` | Excluded from standalone test: profile interface without default methods; exercised through Spring Data JPA repository |
| `repository.springdatajpa.SpringDataOwnerRepository` | Excluded from standalone test: repository interface without default methods; exercised by `SpringDataJpaRepositoryIntegrationTest.java` |
| `repository.springdatajpa.SpringDataPetRepository` | Excluded from standalone test: repository interface without default methods; exercised by `SpringDataJpaRepositoryIntegrationTest.java` |
| `repository.springdatajpa.SpringDataPetRepositoryImpl` | `SpringDataJpaRepositoryIntegrationTest.java` |
| `repository.springdatajpa.SpringDataPetTypeRepository` | Excluded from standalone test: repository interface without default methods; exercised by `SpringDataJpaRepositoryIntegrationTest.java` |
| `repository.springdatajpa.SpringDataPetTypeRepositoryImpl` | `SpringDataJpaRepositoryIntegrationTest.java` |
| `repository.springdatajpa.SpringDataSpecialtyRepository` | Excluded from standalone test: repository interface without default methods; exercised by `SpringDataJpaRepositoryIntegrationTest.java` |
| `repository.springdatajpa.SpringDataSpecialtyRepositoryImpl` | `SpringDataJpaRepositoryIntegrationTest.java` |
| `repository.springdatajpa.SpringDataUserRepository` | Excluded from standalone test: repository interface without default methods; exercised by `SpringDataJpaRepositoryIntegrationTest.java` |
| `repository.springdatajpa.SpringDataVetRepository` | Excluded from standalone test: repository interface without default methods; exercised by `SpringDataJpaRepositoryIntegrationTest.java` |
| `repository.springdatajpa.SpringDataVisitRepository` | Excluded from standalone test: repository interface without default methods; exercised by `SpringDataJpaRepositoryIntegrationTest.java` |
| `repository.springdatajpa.SpringDataVisitRepositoryImpl` | `SpringDataJpaRepositoryIntegrationTest.java` |
| `rest.advice.ExceptionControllerAdvice` | `RestIntegrationTest.java` |
| `rest.controller.BindingErrorsResponse` | `RestIntegrationTest.java` |
| `rest.controller.OwnerRestController` | `RestIntegrationTest.java` |
| `rest.controller.PetRestController` | `RestIntegrationTest.java` |
| `rest.controller.PetTypeRestController` | `RestIntegrationTest.java` |
| `rest.controller.RootRestController` | `RestIntegrationTest.java` |
| `rest.controller.SpecialtyRestController` | `RestIntegrationTest.java` |
| `rest.controller.UserRestController` | `RestIntegrationTest.java` |
| `rest.controller.VetRestController` | `RestIntegrationTest.java` |
| `rest.controller.VisitRestController` | `RestIntegrationTest.java` |
| `rest.validation.PetAgeValidation` | `PetAgeValidationIntegrationTest.java` (through Spring Bean Validation) |
| `rest.validation.PetAgeValidator` | `PetAgeValidationIntegrationTest.java` (through Spring Bean Validation) |

`package-info.java` files are metadata only and are excluded from behavioral tests: `model`, `repository.jdbc`, `repository.jpa`, and `rest`.

## Class groupings and batch order

1. SPIKE one test per technique: real profile-backed repository/database, Spring service flow, MockMvc endpoint, application/configuration bean formation, and mapper/entity/validation through a Spring-backed API/data flow.
2. `repository.springdatajpa` (largest implementation package), then `repository.jdbc`, `repository.jpa`, and shared `repository`; run package gate and JaCoCo after each.
3. `rest.controller`, `rest.advice`, `rest.validation`; run endpoint gates and JaCoCo after each.
4. `service`; then `mapper` and `model` through consumers; then `security`, `config`, `util`, and application context.
5. Coverage iteration; PIT iteration; final three consecutive test runs.

## Batch status and latest verified metrics

| Batch | Status | Latest command/result |
|---|---|---|
| Langkah 0 baseline | Complete | `mvnw.cmd clean test`: BUILD SUCCESS, 0 tests; JaCoCo report skipped (no execution data) |
| Integration-test SPIKE | Complete | Latest full `mvnw.cmd test`: included in 114 tests, 0 failures/errors/skips; BUILD SUCCESS |
| `repository.springdatajpa` | Complete | Latest full `mvnw.cmd test`: 114 tests, 0 failures/errors/skips; JaCoCo line 100.0%, branch 100.0% |
| `repository.jdbc` | Complete on H2 and HSQLDB | Latest full `mvnw.cmd test`: 114 tests, 0 failures/errors/skips; JaCoCo line 99.5%, branch 96.2% |
| `repository.jpa` | Complete on H2 and HSQLDB | Latest full `mvnw.cmd test`: 114 tests, 0 failures/errors/skips; JaCoCo line 100.0%, branch 100.0% |
| `repository` shared interfaces | Complete by documented exclusion | Seven interfaces have no default methods; contracts exercised through the JDBC/JPA/Spring Data integration suites |
| `rest.controller` and `rest.advice` | Complete | Latest full run: 113 tests, 0 failures/errors/skips; JaCoCo controller line 297/302 (98.3%), branch 82/86 (95.3%); advice line 100%, branch 100% |
| `service` | Complete | Latest full run: 114 tests, 0 failures/errors/skips; JaCoCo line 100%, branch 100% |
| `model` | Complete | Latest full run: 114 tests, 0 failures/errors/skips; JaCoCo line 133/139 (95.7%), branch 18/18 (100%) |
| `mapper` | Complete | Latest full run: 114 tests, 0 failures/errors/skips; JaCoCo line 333/347 (96.0%), branch 124/136 (91.2%) |
| `rest.validation` | Complete | Latest full run: 114 tests, 0 failures/errors/skips; JaCoCo line 100%, branch 100% |
| `security`, `config`, `util`, application | Complete | Latest full run: 114 tests, 0 failures/errors/skips; security/config/application are 100% line; util 29/30 lines (96.7%) and 9/10 branches (90%) |
| Coverage/PIT/final stability | Complete | Final JaCoCo thresholds met; PITest score 92%; 3 consecutive runs each pass 114 tests |

### Latest verified JaCoCo snapshot

The final complete JaCoCo snapshot is recorded below under **Final acceptance report**; it supersedes earlier batch snapshots.

SPIKE discovered Spring Boot 4's MockMvc annotation is in `org.springframework.boot.webmvc.test.autoconfigure`, confirmed from the locally cached 4.0.6 test artifact. The first test assertion also counted required-field violations on `PetFieldsDto`; it was corrected to assert the specific future-date violation. The final SPIKE run passed. No suspected production bug was found.

### Batch `repository.springdatajpa`

- Added `SpringDataJpaRepositoryIntegrationTest.java` using the real Spring Data JPA repositories and H2, covering paging/prefix queries, owner insert/update, related-record deletion, specialty links, and managed/detached delete paths.
- `mvnw.cmd test`: **15 tests, 0 failures, 0 errors, 0 skipped; BUILD SUCCESS** (5 SPIKE + 10 regular repository tests).
- JaCoCo package totals: instruction 166/166 (100.0%), branch 12/12 (100.0%), line 32/32 (100.0%). This package meets the 90% line / 85% branch gate.
- Two detached-entity integration cases are tagged `suspected-bug` and excluded by the existing Surefire/PIT settings. Their ID-only detached-reference variants pass and exercise the alternate `EntityManager.contains` branches.
- Suspected production bugs (production unchanged):
  - `SpringDataPetRepositoryImpl.delete`, input: detached, previously loaded `Pet` id 7 with its visits/relations; actual: `InvalidDataAccessApiUsageException` wrapping `PersistentObjectException: Detached entity passed to persist: Pet` while running the bulk visit delete; expected: delete the pet and its visits.
  - `SpringDataVisitRepositoryImpl.delete`, input: detached, previously loaded `Visit` id 1 with its pet relation; actual: `InvalidDataAccessApiUsageException` wrapping `PersistentObjectException: Detached entity passed to persist: Visit` while running the bulk delete; expected: delete the visit.
- Test-isolation correction: separate Spring contexts initially reused the default H2 `mem:petclinic` database and failed on duplicate index creation. The repository test now uses a uniquely named in-memory database. A post-delete assertion also clears the JPA first-level cache before verifying persisted state.

### Batch `repository.jdbc`

- Added real JDBC/H2 integration scenarios and reran the same scenarios against HSQLDB using the project's existing database profiles. Tests cover lookup, prefix/paging, nested pet/visit mapping, insert/update/delete/cascades, empty/missing results, vet-specialty links, and user-role replacement.
- Full `mvnw.cmd test`: **37 tests, 0 failures, 0 errors, 0 skipped; BUILD SUCCESS** (11 SPIKE, JDBC H2, HSQLDB, and Spring Data repository tests combined).
- JaCoCo package totals: instruction 1753/1764 (99.4%), branch 50/52 (96.2%), line 397/399 (99.5%). Package meets line/branch thresholds; no JDBC class has 0% line coverage.
- Early expectation corrections based on actual SQL: pet types are sorted alphabetically (`bird` first), the Samantha fixture has two visits, and `findByPetId` requires the pet row to exist. Verification after cascade deletions uses SQL row counts rather than asking the repository for visits under a deleted pet.

### Current finding — `repository.jpa` (batch in progress)

- `JpaRepositoryIntegrationTest.shouldDeleteOwnerWithPetsAndVisits` is tagged `suspected-bug`: input is seeded owner id 6 with pets and visits; actual is `ConstraintViolationException` during flush (`NULL not allowed for column TYPE_ID`, on update of `pets.type_id`); expected is deletion of the owner graph. Production is unchanged. The test is separated from insert/update checks and will remain excluded by the existing Surefire/PIT tag rule.
- JPA repository missing-result assertions are being aligned with actual Spring exception translation (`EmptyResultDataAccessException` for single-result queries).
- `JpaVisitRepositoryIntegrationTest.shouldDeleteDetachedVisit` is tagged `suspected-bug`: input is detached, previously loaded `Visit` id 1 with its pet relation; actual is `EntityExistsException` wrapping `PersistentObjectException: Detached entity passed to persist: Visit` during flush; expected is deletion of the visit.
- `JpaRepositoryIntegrationTest.shouldDeleteVisitFromDetachedReference` is also tagged `suspected-bug`: input is a detached Visit id 1 populated with its valid date, description, and Pet id 7; actual: after `delete` and `flush`, `findById(1)` still returns the Visit; expected: no Visit remains.
- HSQLDB exposed another profile-specific suspected bug in `JpaSpecialtyRepositoryImpl.delete`: deleting linked Specialty id 2 (`surgery`) or detached linked id 3 (`dentistry`) fails with `DataIntegrityViolationException` for `FK_VET_SPECIALTIES_SPECIALTIES`; expected: remove its vet link rows and then the Specialty. The HSQLDB-specific cases remain tagged in `JpaHsqldbRepositoryIntegrationTest`; unlinked Specialty deletion still runs on HSQLDB.

### Batch `repository.jpa`

- Added JPA integration tests on both H2 and HSQLDB, covering query/paging, persistence/update, nested records, delete paths, user roles, and linked/unlinked entities. HSQLDB-specific linked-specialty cases are tagged `suspected-bug` as documented above.
- Full `mvnw.cmd test`: **69 tests, 0 failures, 0 errors, 0 skipped; BUILD SUCCESS**.
- JaCoCo package totals: instruction 531/534 (99.4%), branch 30/30 (100.0%), line 108/109 (99.1%). Package meets the 90% line / 85% branch gate; all JPA implementation classes have non-zero line coverage.

The seven shared `repository` interfaces have no default methods and are permitted inventory exclusions; their contracts are exercised through the three profile-specific integration test suites.

### Batch `rest.controller` and `rest.advice`

- Added `RestIntegrationTest` with 17 Spring Boot / MockMvc integration tests against the H2 JDBC profile, covering owner paging and CRUD, nested pet/visit routes, pets, pet types, specialties, vets, visits, user creation, validation and exception responses, missing resources, empty collections, root redirect, and validation-error serialization.
- No dependencies were added. No production source or Maven plugin configuration was changed.
- Full `.\mvnw.cmd test`: 86 tests, 0 failures, 0 errors, 0 skipped; BUILD SUCCESS.
- JaCoCo `rest.controller`: line 295/302 (97.7%), branch 81/86 (94.2%); `rest.advice`: line 45/45 (100%), branch 2/2 (100%). Both packages exceed the line and branch gates.
- A first REST run exposed incorrect test assumptions (fixture specialty count, validation error count, and root redirect path); those assertions were corrected to match observed project behavior. No production bug was inferred from these mismatches.

### Batch `service`

- Added `ServiceIntegrationTest` with database-backed Spring integration coverage for owner search and paging, entity lookups including missing IDs, pet/visit/type/vet/specialty collections, and user role validation and persistence.
- Full `.\mvnw.cmd test`: 92 tests, 0 failures, 0 errors, 0 skipped; BUILD SUCCESS.
- JaCoCo `service`: line 67/67 (100%), branch 12/12 (100%). Package exceeds the line and branch gates.
- No dependencies were added. No production source or Maven plugin configuration was changed.

### Batch `model`

- Added `ModelIntegrationTest` with Spring context and real H2-backed entities, covering owner/pet lookup, new-entity filtering, sorted and immutable collections, bidirectional associations, visit dates, vet specialties, and user-role addition/persistence.
- Full `.\mvnw.cmd test`: 97 tests, 0 failures, 0 errors, 0 skipped; BUILD SUCCESS.
- JaCoCo `model`: line 129/139 (92.8%), branch 18/18 (100%). Package exceeds both gates; every model class has non-zero line coverage.
- No dependencies were added. No production source or Maven plugin configuration was changed.

### Batch `mapper`

- Added `MapperIntegrationTest`, loading mapper beans in the Spring context and mapping real database-backed entities, nested relationships, editable DTOs, null inputs, and null/empty collections in both directions.
- Full `.\mvnw.cmd test`: 104 tests, 0 failures, 0 errors, 0 skipped; BUILD SUCCESS.
- JaCoCo `mapper`: line 315/327 (96.3%), branch 124/136 (91.2%). Package exceeds both gates; each mapper implementation has non-zero line coverage.
- No dependencies were added. No production source or Maven plugin configuration was changed.

### Batch `rest.validation`

- Added `PetAgeValidationIntegrationTest`, validating null handling, current-date and 50-year boundaries, future dates, and dates older than the supported range through the Spring-managed Bean Validation provider.
- Full `.\mvnw.cmd test`: 107 tests, 0 failures, 0 errors, 0 skipped; BUILD SUCCESS.
- JaCoCo `rest.validation`: line 15/15 (100%), branch 6/6 (100%). Package exceeds both gates.
- No dependencies were added. No production source or Maven plugin configuration was changed.

No dependency was added. No production source or Maven plugin configuration was changed.

### Batches `security`, `util`, and application entrypoint

- `SecurityIntegrationTest` exercises HTTP Basic authentication and owner authorization through MockMvc and the real H2-backed user/role tables. Security package coverage is line 26/26 (100%); it has no branches.
- `UtilityIntegrationTest` exercises entity lookup/error behavior and `CallMonitoringAspect` enabled/disabled/reset/exception paths through a Spring context and real repository calls. Utility coverage is line 29/30 (96.7%) and branch 9/10 (90%). The missed line is the implicit constructor of abstract `EntityUtils`; its untested type-mismatch branch is unreachable through type-safe `Collection<T>`/`Class<T>` calls.
- `ApplicationIntegrationTest` starts `PetClinicApplication.main` as a web application on an ephemeral port, captures and closes its context, and verifies the seeded database via `ClinicService`. The earlier non-web startup attempt failed because `RootRestController` requires `servletContext`; the web entrypoint test passes and application-package line coverage is 3/3 (100%).
- `SwaggerConfig` is exercised by the context-configuration SPIKE. Config package coverage is line 20/20 (100%).
- Latest full `mvnw.cmd test`: **114 tests, 0 failures, 0 errors, 0 skipped; BUILD SUCCESS**. JaCoCo CSV regenerated from this run. No dependency, production source, or Maven plugin configuration was changed.
- Suspected production bug (excluded from Surefire and PIT by its tag): `GET /api/owners/1` with valid HTTP Basic credentials for a `ROLE_VET_ADMIN` user returns HTTP 500 with `AuthorizationDeniedException` in the error body; expected authorization response is 403. The general exception advice currently catches/maps this access-denied exception as an unexpected error. Test: `SecurityIntegrationTest.shouldReturnForbiddenForAuthenticatedUserWithoutOwnerRole`.
- The prior JaCoCo summary table is now replaced with the latest package line/branch percentages; the last full run covers every reported production class.

### Mutation pass 1 and assertion-strengthening iteration

- Required command `mvnw.cmd test-compile org.pitest:pitest-maven:mutationCoverage`: **BUILD SUCCESS**. PITest console reported 668 generated mutations, 552 killed, and 83% mutation score. `mutations.xml` separately records 548 `KILLED`, 102 `SURVIVED`, 14 `NO_COVERAGE`, and 4 `TIMED_OUT`; the console's killed count includes the four timed-out mutants.
- The first mutation report identified weak response assertions for create/update endpoints and incomplete field assertions in mapper/model integrations. Strengthened exact `Location` headers, persisted visit state, updated owner/pet/vet/visit fields, and mapped nested entity/DTO values.
- Focused validation after the final assertion strengthening: **31 tests, 0 failures, 0 errors, 0 skipped; BUILD SUCCESS**.
- Static test-quality tally: 95 declared test methods (94 `@Test`, one `@ParameterizedTest`), 609 assertion call sites (`assert*` plus MockMvc `andExpect`), averaging 6.41 call sites per declared method. Primary-intent name classification: 62 happy-path, 14 boundary, 14 negative, and 5 exception-focused methods. No `@Disabled` annotation is present. Surefire executes 114 invocations, including inherited JDBC/HSQLDB profile tests.

## Final acceptance report

### JaCoCo

Source: `target/site/jacoco/jacoco.csv`, regenerated by the third consecutive final `mvnw.cmd test`. Coverage values are covered/total; all production classes have non-zero line coverage.

| Package | Instructions | Branches | Lines | Methods | Classes |
|---|---:|---:|---:|---:|---:|
| `org.springframework.samples.petclinic` | 8/8 (100%) | 0/0 (N/A) | 3/3 (100%) | 2/2 (100%) | 1/1 (100%) |
| `model` | 417/429 (97.2%) | 18/18 (100%) | 133/139 (95.7%) | 71/74 (95.9%) | 11/11 (100%) |
| `service` | 283/283 (100%) | 12/12 (100%) | 67/67 (100%) | 41/41 (100%) | 2/2 (100%) |
| `security` | 74/74 (100%) | 0/0 (N/A) | 26/26 (100%) | 10/10 (100%) | 3/3 (100%) |
| `rest.validation` | 39/39 (100%) | 6/6 (100%) | 15/15 (100%) | 2/2 (100%) | 1/1 (100%) |
| `repository.jpa` | 534/534 (100%) | 30/30 (100%) | 109/109 (100%) | 39/39 (100%) | 7/7 (100%) |
| `mapper` | 1259/1279 (98.4%) | 126/136 (92.6%) | 337/347 (97.1%) | 56/56 (100%) | 8/8 (100%) |
| `rest.controller` | 1387/1396 (99.4%) | 82/86 (95.3%) | 300/303 (99.0%) | 59/60 (98.3%) | 10/10 (100%) |
| `config` | 59/59 (100%) | 0/0 (N/A) | 20/20 (100%) | 4/4 (100%) | 1/1 (100%) |
| `repository.springdatajpa` | 166/166 (100%) | 12/12 (100%) | 32/32 (100%) | 8/8 (100%) | 4/4 (100%) |
| `util` | 112/115 (97.4%) | 9/10 (90%) | 29/30 (96.7%) | 8/9 (88.9%) | 2/2 (100%) |
| `repository.jdbc` | 1753/1764 (99.4%) | 50/52 (96.2%) | 397/399 (99.5%) | 66/66 (100%) | 14/14 (100%) |
| `rest.advice` | 213/213 (100%) | 2/2 (100%) | 45/45 (100%) | 7/7 (100%) | 1/1 (100%) |

Every package with branches exceeds 85% branch coverage; every package exceeds 90% line coverage. No class has 0% line coverage. The remaining uncovered source lines and branch outcomes are itemized here rather than hidden by the package aggregates.

**Fully uncovered executable lines (22):**

- `model/Owner.java:87-88`, `model/Vet.java:50-51`, `model/Pet.java:80-81`: null-repair fallback for lazily initialized association collections; normal constructors and persisted graphs provide initialized collections.
- Generated MapStruct helpers: `mapper/PetMapperImpl.java:158,171,183`, `mapper/OwnerMapperImpl.java:109,122`, `mapper/VetMapperImpl.java:87,100`, `mapper/VisitMapperImpl.java:80`, `mapper/UserMapperImpl.java:109,122`. These are null-collection early returns in nested generated helpers; regular mappings use initialized collections, while public top-level null inputs return before entering these helpers.
- `rest/controller/BindingErrorsResponse.java:88-89`: the empty-string fallback is overwritten by successful serialization; Jackson's exception handler is unreachable for the serializable `List<BindingError>` and string fields used here.
- `rest/controller/OwnerRestController.java:83`: OpenAPI `getRequest()` stub returns `Optional.empty()` and is not called by the exercised HTTP routes.
- `util/EntityUtils.java:33`: implicit constructor of an abstract utility class; normal code cannot instantiate it.
- `repository/jdbc/JdbcSpecialtyRepositoryImpl.java:84-85`: `EmptyResultDataAccessException` handler around a collection query; the JDBC query returns an empty collection for no rows rather than throwing this single-result exception.

**Uncovered branch outcomes (17):**

- Generated mapper null-input branches: `mapper/PetMapperImpl.java:157,170,182`, `mapper/OwnerMapperImpl.java:108,121`, `mapper/VetMapperImpl.java:86,99`, `mapper/VisitMapperImpl.java:79`, and `mapper/UserMapperImpl.java:108,121`. The tested mapping flows use non-null nested collections; public top-level null mapping is tested separately.
- `rest/controller/BindingErrorsResponse.java:49`: the path-ID-only constructor combination is not separately exercised; body-only, matching, mismatched, and empty-ID cases are.
- `rest/controller/OwnerRestController.java:104-105`: null page/size fallbacks cannot be reached through HTTP because the generated request parameters have defaults. `OwnerRestController.java:185` is the not-found-owner branch for updating an owner's pet; the current negative case covers a missing pet under an existing owner.
- `util/EntityUtils.java:47`: type-mismatch branch cannot be produced through the method's type-safe `Collection<T>`/`Class<T>` API.
- `repository/jdbc/JdbcOwnerRepositoryImpl.java:111,210`: `COUNT(*)` returning null fallback; database COUNT queries return a non-null value.
- The remaining JDBC owner relationship loader line coverage and all model collection initialization paths are otherwise exercised through real profile-backed data.

### PITest

Required command `mvnw.cmd test-compile org.pitest:pitest-maven:mutationCoverage`: **BUILD SUCCESS**. Console: 668 generated, 615 killed (92%, including the four timed-out mutants), 9 with no coverage; 96 test classes examined. `mutations.xml` status totals: **611 KILLED, 44 SURVIVED, 9 NO_COVERAGE, 4 TIMED_OUT**. The per-package score below uses `(KILLED + TIMED_OUT) / GENERATED`, matching the console's timeout-as-killed total.

| Package | Generated | Killed | Survived | No coverage | Timed out | Score |
|---|---:|---:|---:|---:|---:|---:|
| `config` | 9 | 9 | 0 | 0 | 0 | 100% |
| `mapper` | 207 | 186 | 13 | 8 | 0 | 89.9% |
| `model` | 50 | 48 | 2 | 0 | 0 | 96.0% |
| `repository.jdbc` | 81 | 72 | 5 | 0 | 4 | 93.8% |
| `repository.jpa` | 45 | 37 | 8 | 0 | 0 | 82.2% |
| `repository.springdatajpa` | 8 | 5 | 3 | 0 | 0 | 62.5% |
| `rest.advice` | 14 | 13 | 1 | 0 | 0 | 92.9% |
| `rest.controller` | 177 | 167 | 9 | 1 | 0 | 94.4% |
| `rest.validation` | 9 | 9 | 0 | 0 | 0 | 100% |
| `security` | 3 | 1 | 2 | 0 | 0 | 33.3% |
| `service` | 48 | 48 | 0 | 0 | 0 | 100% |
| `util` | 17 | 16 | 1 | 0 | 0 | 94.1% |
| **Total** | **668** | **611** | **44** | **9** | **4** | **92.1%** |

#### Surviving mutants and cause

The report lists each surviving mutant by production class, method, line, and mutator. Reasons are grouped only where the same limitation applies:

- **API/default or equivalent setup mutations:** `OwnerRestController.addPetToOwner@171` (`Owner.setId`) is redundant because `findOwnerById(ownerId)` already returns that ID; `@173` (`PetType.setName(null)`) is normalized by `ClinicService.savePet` using the persisted type ID. `OwnerRestController.listOwnersPage@104,@105` null-default checks cannot be reached through HTTP because request parameters have framework defaults. `VetRestController.addVet@81` boundary and conditional mutations and `updateVet@103` boundary mutation do not change the tested empty/non-empty specialty outcomes; `addVet@83` (`Vet.setSpecialties`) leaves the valid mapped specialty unchanged in the tested case. `PetRestController.updatePet@82` (`Pet.setType`) is normalized by the service from the persisted type ID.
- **Generated mapper null/equivalent branches:** `PetMapperImpl.petDtoToOwner@170`, `visitDtoListToVisitList@182`, `visitListToVisitDtoList@157`; `OwnerMapperImpl.petDtoListToPetList@121`, `petListToPetDtoList@108`; `UserMapperImpl.roleDtoListToRoleSet@108`, `roleSetToRoleDtoList@121`; `VetMapperImpl.specialtyDtoListToSpecialtyList@86`, `specialtyListToSpecialtyDtoList@99`; and `VisitMapperImpl.visitDtoToPet@79` are MapStruct null guards whose mutants did not alter tested API/database output. `UserMapperImpl.roleDtoListToRoleSet@112` has two capacity-calculation arithmetic mutants (float division→multiplication, integer addition→subtraction); they change collection preallocation only, not mapped roles. `UserMapperImpl.toUserDto@86` removes password mapping; tests intentionally do not assert credential serialization.
- **Endpoint/error mapping:** `ExceptionControllerAdvice.handleMethodArgumentNotValidException@125` removes `addAllErrors`; the HTTP response schema errors are built from the `BindingResult` separately, so removing this intermediate accumulator does not change the asserted response. The two `BindingErrorsResponse.addBodyIdError@57,@58` mutants were killed after adding assertions for body-ID `objectName` and `fieldName`.
- **JDBC/repository behavior not distinguished by current fixtures:** `JdbcOwnerRepositoryImpl.findAll@204,@210` and `findByLastName@105,@111` remove nested-loading calls/conditions; existing fixtures already expose the relationships through other query paths, so the mutant does not alter asserted data. `JdbcUserRepositoryImpl.getByUsername@53` replaces a result with null on the untested duplicate-username lookup path. JPA delete survivors: `JpaOwnerRepositoryImpl.delete@123`, `JpaSpecialtyRepositoryImpl.delete@74` (conditional and `EntityManager.remove`), `JpaPetTypeRepositoryImpl.delete@77` (conditional and `remove`), `JpaVisitRepositoryImpl.delete@81`, `JpaVetRepositoryImpl.delete@67`; Spring Data variants `SpringDataSpecialtyRepositoryImpl.delete@38` and `SpringDataPetTypeRepositoryImpl.delete@42` (conditional and `remove`); and `JpaUserRepositoryImpl.save@21` (new/existing branch). The tested lifecycle/database paths do not distinguish these mutants; profile-specific deletion and detached-reference limitations are separately recorded in the suspected-bug section.
- **Model/order and timing:** `Owner.getPet@124` changes a condition in name/new-entity filtering; tested owner lookup and new-pet exclusion yielded identical results. `Pet.getVisits@85` removes sorting, but the tested fixture/addition order still satisfies the asserted latest visit. `CallMonitoringAspect.getCallTime@71` changes long division to multiplication; exact elapsed values are nondeterministic and are intentionally not asserted.
- **Security configuration:** `BasicAuthenticationConfig.filterChain@42` and `passwordEncoder@28` replace bean results with null; the active test profile's security behavior does not observe these bean return values directly, while HTTP authentication and role behavior are exercised through the configured context.

#### No-coverage and timed-out mutants

- **No coverage (9):** `PetMapperImpl.visitDtoListToVisitList@183` and `visitListToVisitDtoList@158`; `OwnerMapperImpl.petDtoListToPetList@122` and `petListToPetDtoList@109`; `UserMapperImpl.roleDtoListToRoleSet@109` and `roleSetToRoleDtoList@122`; `VetMapperImpl.specialtyDtoListToSpecialtyList@87` and `specialtyListToSpecialtyDtoList@100` replace the empty-list/set return for empty input with another empty collection. The affected generated branches return the same observable empty result. `BindingErrorsResponse.toJSON@89` removes `printStackTrace` from Jackson's serialization-exception handler; normal string-list serialization does not throw.
- **Timed out (4):** `JdbcPetVisitExtractor.mapForeignKey@43` (conditional), `@44` (empty integer return), `@46` (empty integer return), and `mapPrimaryKey@38` (empty integer return). PITest marked these four integration mutation runs `TIMED_OUT`; the JDBC nested Pet/Visit hydration behavior is covered in regular JDBC integration tests. They are reported separately and are not represented as surviving mutants.

### Test quality and stability

| Measure | Result |
|---|---:|
| Declared test methods | 95 |
| JUnit `@Test` / `@ParameterizedTest` | 94 / 1 |
| Assertion call sites (`assert*` plus MockMvc `andExpect`) | 609 |
| Mean assertion call sites per declared test method | 6.41 |
| Primary intent (name-based classification) | 62 happy-path, 14 boundary, 14 negative, 5 exception-focused |
| `@Disabled` occurrences | 0 |
| Final stability run 1 | 114 tests, 0 failures, 0 errors, 0 skipped; BUILD SUCCESS |
| Final stability run 2 | 114 tests, 0 failures, 0 errors, 0 skipped; BUILD SUCCESS |
| Final stability run 3 | 114 tests, 0 failures, 0 errors, 0 skipped; BUILD SUCCESS |

### Constraints and known production findings

- No files under `src/main` or Maven plugin configuration were changed. No test dependency was added.
- Interface-only repository contracts and `package-info.java` metadata are the documented inventory exclusions; generated OpenAPI API/DTO sources are already excluded by the existing build configuration.
- Known suspected production bugs remain unchanged and are described in the batch findings above: detached JPA entity deletion and owner-graph deletion failures; HSQLDB linked specialty deletion FK failure; and `ROLE_VET_ADMIN` receiving HTTP 500 rather than 403 for owner access. Their regression tests remain tagged `suspected-bug` and excluded by the pre-existing Surefire/PIT rules.
- Definition-of-done thresholds pass: all logical production classes have non-zero line coverage, every package meets JaCoCo line/branch thresholds where branches exist, total PIT score is 92%, and the full suite passed three consecutive final runs.
