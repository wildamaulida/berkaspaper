# Test suite progress

## Langkah 0 — project dan spike

- Maven project `org.springframework.samples:spring-petclinic-rest:4.0.2`.
- Spring Boot parent `4.0.6`; dependencies include Spring MVC, Security, Validation, JDBC, JPA, H2 dan HSQLDB. Test classpath already includes Spring Boot Test, MVC Test, Data JPA Test, Security Test, Mockito, JSONPath, and AssertJ/JUnit via the starter. No test dependency has been added.
- JaCoCo `0.8.16` reports during `test`; it excludes generated OpenAPI `rest.api` and `rest.dto` code. PIT `1.22.1` with JUnit 5 plugin `1.2.3` has the same generated-code exclusions and excludes `suspected-bug`.
- Java release is 17 (confirmed in Maven compiler output). The POM contains no explicit compiler warning-as-error setting.
- Available application DB profiles: H2, HSQLDB, MySQL, PostgreSQL. Repository profiles: `jdbc`, `jpa`, `spring-data-jpa`; default is H2 + Spring Data JPA. H2/HSQLDB have in-memory configurations; MySQL/PostgreSQL need external database services and are not assumed available.
- Test strategy/order: repository profile implementations first (largest package; actual Spring context and in-memory SQL), then service, REST/web + validation, then model/mappers/config/security/utilities via application flows in Spring context. HTTP behavior uses MockMvc. Test scope remains integration tests; no production files are to be changed.

## Inventory: `src/main/java` class → planned integration test

Package-info files are explicitly excluded: they contain package documentation only. Pure interfaces with no default method are explicitly excluded from direct test targets; concrete implementations and mapped behavior are covered through the listed integration tests. Generated OpenAPI API/DTO sources are outside `src/main/java` and excluded by the existing JaCoCo/PIT configuration.

| Class | Planned test / disposition |
|---|---|
| `PetClinicApplication` | `IntegrationSmokeTests` |
| `SwaggerConfig` | `ApplicationConfigurationIntegrationTests` |
| `OwnerMapper` | Pure MapStruct interface; exercise generated mapper via `MapperIntegrationTests` |
| `PetMapper` | Pure MapStruct interface; exercise generated mapper via `MapperIntegrationTests` |
| `PetTypeMapper` | Pure MapStruct interface; exercise generated mapper via `MapperIntegrationTests` |
| `SpecialtyMapper` | Pure MapStruct interface; exercise generated mapper via `MapperIntegrationTests` |
| `UserMapper` | Pure MapStruct interface; exercise generated mapper via `MapperIntegrationTests` |
| `VetMapper` | Pure MapStruct interface; exercise generated mapper via `MapperIntegrationTests` |
| `VisitMapper` | Pure MapStruct interface; exercise generated mapper via `MapperIntegrationTests` |
| `BaseEntity` | `ModelIntegrationTests` |
| `NamedEntity` | `ModelIntegrationTests` |
| `Owner` | `ModelIntegrationTests` |
| `Person` | `ModelIntegrationTests` |
| `Pet` | `ModelIntegrationTests` |
| `PetType` | `ModelIntegrationTests` |
| `Role` | `ModelIntegrationTests` |
| `Specialty` | `ModelIntegrationTests` |
| `User` | `ModelIntegrationTests` |
| `Vet` | `ModelIntegrationTests` |
| `Visit` | `ModelIntegrationTests` |
| `OwnerRepository` | Pure interface; exercised via selected repository profile |
| `PetRepository` | Pure interface; exercised via selected repository profile |
| `PetTypeRepository` | Pure interface; exercised via selected repository profile |
| `SpecialtyRepository` | Pure interface; exercised via selected repository profile |
| `UserRepository` | Pure interface; exercised via selected repository profile |
| `VetRepository` | Pure interface; exercised via selected repository profile |
| `VisitRepository` | Pure interface; exercised via selected repository profile |
| `JdbcOwnerRepositoryImpl` | `JdbcRepositoryIntegrationTests` |
| `JdbcPet` | `JdbcRepositoryIntegrationTests` |
| `JdbcPetRepositoryImpl` | `JdbcRepositoryIntegrationTests` |
| `JdbcPetRowMapper` | `JdbcRepositoryIntegrationTests` |
| `JdbcPetTypeRepositoryImpl` | `JdbcRepositoryIntegrationTests` |
| `JdbcPetVisitExtractor` | `JdbcRepositoryIntegrationTests` |
| `JdbcSpecialtyRepositoryImpl` | `JdbcRepositoryIntegrationTests` |
| `JdbcUserRepositoryImpl` | `JdbcRepositoryIntegrationTests` |
| `JdbcVetRepositoryImpl` | `JdbcRepositoryIntegrationTests` |
| `JdbcVisitRepositoryImpl` | `JdbcRepositoryIntegrationTests` |
| `JdbcVisitRowMapper` | `JdbcRepositoryIntegrationTests` |
| `JpaOwnerRepositoryImpl` | `JpaRepositoryIntegrationTests` |
| `JpaPetRepositoryImpl` | `JpaRepositoryIntegrationTests` |
| `JpaPetTypeRepositoryImpl` | `JpaRepositoryIntegrationTests` |
| `JpaSpecialtyRepositoryImpl` | `JpaRepositoryIntegrationTests` |
| `JpaUserRepositoryImpl` | `JpaRepositoryIntegrationTests` |
| `JpaVetRepositoryImpl` | `JpaRepositoryIntegrationTests` |
| `JpaVisitRepositoryImpl` | `JpaRepositoryIntegrationTests` |
| `PetRepositoryOverride` | Pure interface; exercised via `SpringDataRepositoryIntegrationTests` |
| `PetTypeRepositoryOverride` | Pure interface; exercised via `SpringDataRepositoryIntegrationTests` |
| `SpecialtyRepositoryOverride` | Pure interface; exercised via `SpringDataRepositoryIntegrationTests` |
| `SpringDataOwnerRepository` | Pure Spring Data interface; exercised via `SpringDataRepositoryIntegrationTests` |
| `SpringDataPetRepository` | Pure Spring Data interface; exercised via `SpringDataRepositoryIntegrationTests` |
| `SpringDataPetRepositoryImpl` | `SpringDataRepositoryIntegrationTests` |
| `SpringDataPetTypeRepository` | Pure Spring Data interface; exercised via `SpringDataRepositoryIntegrationTests` |
| `SpringDataPetTypeRepositoryImpl` | `SpringDataRepositoryIntegrationTests` |
| `SpringDataSpecialtyRepository` | Pure Spring Data interface; exercised via `SpringDataRepositoryIntegrationTests` |
| `SpringDataSpecialtyRepositoryImpl` | `SpringDataRepositoryIntegrationTests` |
| `SpringDataUserRepository` | Pure Spring Data interface; exercised via `SpringDataRepositoryIntegrationTests` |
| `SpringDataVetRepository` | Pure Spring Data interface; exercised via `SpringDataRepositoryIntegrationTests` |
| `SpringDataVisitRepository` | Pure Spring Data interface; exercised via `SpringDataRepositoryIntegrationTests` |
| `SpringDataVisitRepositoryImpl` | `SpringDataRepositoryIntegrationTests` |
| `VisitRepositoryOverride` | Pure interface; exercised via `SpringDataRepositoryIntegrationTests` |
| `ExceptionControllerAdvice` | `RestApiIntegrationTests` |
| `BindingErrorsResponse` | `RestApiIntegrationTests` |
| `OwnerRestController` | `RestApiIntegrationTests` |
| `PetRestController` | `RestApiIntegrationTests` |
| `PetTypeRestController` | `RestApiIntegrationTests` |
| `RootRestController` | `RestApiIntegrationTests` |
| `SpecialtyRestController` | `RestApiIntegrationTests` |
| `UserRestController` | `RestApiIntegrationTests` |
| `VetRestController` | `RestApiIntegrationTests` |
| `VisitRestController` | `RestApiIntegrationTests` |
| `PetAgeValidation` | `ValidationIntegrationTests` |
| `PetAgeValidator` | `ValidationIntegrationTests` |
| `BasicAuthenticationConfig` | `SecurityIntegrationTests` |
| `DisableSecurityConfig` | `SecurityIntegrationTests` |
| `Roles` | `SecurityIntegrationTests` |
| `ClinicService` | Pure interface; exercised through its Spring bean |
| `ClinicServiceImpl` | `ClinicServiceIntegrationTests` |
| `UserService` | Pure interface; exercised through its Spring bean |
| `UserServiceImpl` | `UserServiceIntegrationTests` |
| `CallMonitoringAspect` | `ApplicationConfigurationIntegrationTests` |
| `EntityUtils` | Exercised through repository integration flows |
| `BindingErrorsResponse.BindingError` | `RestApiIntegrationTests` (nested response behavior) |
| `org.springframework.samples.petclinic.model.package-info` | Excluded: package documentation only |
| `org.springframework.samples.petclinic.repository.jdbc.package-info` | Excluded: package documentation only |
| `org.springframework.samples.petclinic.repository.jpa.package-info` | Excluded: package documentation only |
| `org.springframework.samples.petclinic.rest.package-info` | Excluded: package documentation only |

## Batch status and latest measured results

| Batch | Status | Test count | JaCoCo / PIT |
|---|---|---:|---|
| Spike: default Spring context, seeded DB read, MockMvc GET | Passed with `mvnw.cmd test` | 2 passed, 0 failures/errors/skips | Default context: root package line 33.3%, model 15.1% (branch 5.6%), service 14.9% (branch 0%), repository Spring Data JPA 12.5% (branch 0%), repository JDBC/JPA 0%; config 100%. Initial smoke coverage is diagnostic only. |
| Repository profile contract + CRUD/query/managed-entity/cascade coverage: H2/HSQLDB × JDBC/JPA/Spring Data JPA | Gate met for all three repository packages | 110 passed, 0 failures/errors/skips | `repository.jdbc`: line 93.2%, branch 86.5%; `repository.jpa`: line 94.5%, branch 86.7%; `repository.springdatajpa`: line 100.0%, branch 100.0%. |

Spike note: Boot 4's `AutoConfigureMockMvc` is in `org.springframework.boot.webmvc.test.autoconfigure`; verified the class is present in the declared `spring-boot-webmvc-test` dependency and compiled the corrected test. The initial import compile failure was fixed without adding dependencies.

The first invocation with `-Dstyle.color=never` failed because Maven interpreted `.color=never` as an unknown lifecycle phase; use the existing wrapper without that flag. The subsequent spike command succeeded.

Clean baseline: `mvnw.cmd clean test` passed; Maven reported 2 tests, 0 failures, 0 errors, 0 skipped. The compiler confirms Java release 17. Proceeding to repository package tests.

Suspected production bugs discovered by original, unmodified behavior (tests are retained with `@Tag("suspected-bug")` and excluded by the existing Surefire/PIT config):

- `JpaVisitDeleteSuspectedBugTests.shouldDeletePersistedVisit`: with a persisted visit created for pet id 1, `ClinicService.deleteVisit(visit)` returns but a subsequent `findVisitById(visit.getId())` still returns a Visit under the JPA profile (reproduced with H2 and HSQLDB in the untagged integration contract). Expected: visit no longer exists.
- `SpringDataUserUpdateSuspectedBugTests.shouldUpdateUserWithoutDuplicatingItsExistingRole`: saving a new user with role `TEST`, then saving that same user instance again causes a unique-constraint error for the duplicate `(role, username)` row under Spring Data JPA + H2. Expected: update succeeds, password changes, and exactly one role remains.
- `AbstractJpaOwnerCascadeSuspectedBugTests.shouldDeleteOwnerWithoutDeletingSharedPetTypeOrOtherOwnersPets`: deleting a newly created owner with a pet linked to shared pet type id 1 attempted to delete the shared pet type; under HSQLDB this failed with a foreign-key violation, and test state caused other seeded-data queries to lose expected rows in H2. Expected: remove only the owner's pet/visits and preserve the shared type and other owners' pets. The equivalent JDBC cascade behavior is covered by passing H2/HSQLDB integration tests.

An initial HSQLDB fixture exceeded the schema's 20-character username/role width; corrected test data to stay within the existing schema, not by changing production assertions. Additional test dependencies: none.

## Latest integration and coverage batch

- Added integration coverage for mapper beans, model behavior backed by seeded repositories, authenticated HTTP flows, Swagger metadata, response error formatting, application startup, and call monitoring.
- Expanded MockMvc coverage for REST collection/detail/create/update/delete paths, missing resources, invalid input, validation, foreign-key problem responses, visit creation via owner route, and the empty-binding-result advice branch.
- Every test starts or uses a Spring context; `PetClinicApplicationIntegrationTests` starts the actual application through `main` on a random local port. It needs a servlet context because `RootRestController` reads `servletContextPath`.
- Database names are unique per test context. The first run exposed H2 index collisions when tests without explicit URLs shared the default database; the newly added contexts now configure unique in-memory database URLs.
- Current clean full-suite gate: `mvnw.cmd clean test` passed with 145 tests, 0 failures, 0 errors, 0 skipped.
- JaCoCo from that clean run:

| Package | Instructions | Branches | Lines | Methods | Classes |
|---|---:|---:|---:|---:|---:|
| `org.springframework.samples.petclinic` | 8/8 (100.0%) | n/a | 3/3 (100.0%) | 2/2 (100.0%) | 1/1 (100.0%) |
| `model` | 417/429 (97.2%) | 17/18 (94.4%) | 133/139 (95.7%) | 71/74 (95.9%) | 11/11 (100.0%) |
| `service` | 283/283 (100.0%) | 12/12 (100.0%) | 67/67 (100.0%) | 41/41 (100.0%) | 2/2 (100.0%) |
| `security` | 74/74 (100.0%) | n/a | 26/26 (100.0%) | 10/10 (100.0%) | 3/3 (100.0%) |
| `rest.validation` | 39/39 (100.0%) | 6/6 (100.0%) | 15/15 (100.0%) | 2/2 (100.0%) | 1/1 (100.0%) |
| `repository.jpa` | 495/534 (92.7%) | 26/30 (86.7%) | 103/109 (94.5%) | 39/39 (100.0%) | 7/7 (100.0%) |
| `mapper` | 1197/1279 (93.6%) | 118/136 (86.8%) | 324/347 (93.4%) | 56/56 (100.0%) | 8/8 (100.0%) |
| `rest.controller` | 1368/1396 (98.0%) | 77/86 (89.5%) | 295/302 (97.7%) | 60/60 (100.0%) | 10/10 (100.0%) |
| `config` | 59/59 (100.0%) | n/a | 20/20 (100.0%) | 4/4 (100.0%) | 1/1 (100.0%) |
| `repository.springdatajpa` | 166/166 (100.0%) | 12/12 (100.0%) | 32/32 (100.0%) | 8/8 (100.0%) | 4/4 (100.0%) |
| `util` | 109/115 (94.8%) | 9/10 (90.0%) | 28/30 (93.3%) | 7/9 (77.8%) | 2/2 (100.0%) |
| `repository.jdbc` | 1637/1764 (92.8%) | 45/52 (86.5%) | 372/399 (93.2%) | 66/66 (100.0%) | 14/14 (100.0%) |
| `rest.advice` | 213/213 (100.0%) | 2/2 (100.0%) | 45/45 (100.0%) | 7/7 (100.0%) | 1/1 (100.0%) |

No measured source class has 0% line coverage. All logic packages meet the requested line/branch thresholds. There are no new production changes or test dependencies. PIT mutation analysis and three consecutive full test runs are still pending.

## Mutation follow-up validation

- Focused rerun of `EmptyDatabaseRestIntegrationTests`, `MapperIntegrationTests`, `RestApiIntegrationTests`, `BindingErrorsResponseIntegrationTests`, and `CallMonitoringAspectIntegrationTests`: passed, 30 tests, 0 failures/errors/skips.
- The first focused run exposed that a newly constructed `UserDto` initializes roles to an empty collection. The mapper test now asserts the observed empty-collection mapping and separately sets roles to `null` to verify null preservation. No production code was changed and the expected behavior was not weakened.
- Latest `mvnw.cmd clean test`: passed, 148 tests, 0 failures, 0 errors, 0 skipped.
- Latest JaCoCo results (from `target/site/jacoco/jacoco.xml`):

| Package | Instructions | Branches | Lines | Methods | Classes |
|---|---:|---:|---:|---:|---:|
| `org.springframework.samples.petclinic` | 8/8 (100.0%) | n/a | 3/3 (100.0%) | 2/2 (100.0%) | 1/1 (100.0%) |
| `model` | 417/429 (97.2%) | 17/18 (94.4%) | 133/139 (95.7%) | 71/74 (95.9%) | 11/11 (100.0%) |
| `service` | 283/283 (100.0%) | 12/12 (100.0%) | 67/67 (100.0%) | 41/41 (100.0%) | 2/2 (100.0%) |
| `security` | 74/74 (100.0%) | n/a | 26/26 (100.0%) | 10/10 (100.0%) | 3/3 (100.0%) |
| `rest.validation` | 39/39 (100.0%) | 6/6 (100.0%) | 15/15 (100.0%) | 2/2 (100.0%) | 1/1 (100.0%) |
| `repository.jpa` | 495/534 (92.7%) | 26/30 (86.7%) | 103/109 (94.5%) | 39/39 (100.0%) | 7/7 (100.0%) |
| `mapper` | 1230/1279 (96.2%) | 125/136 (91.9%) | 333/347 (96.0%) | 56/56 (100.0%) | 8/8 (100.0%) |
| `rest.controller` | 1393/1396 (99.8%) | 82/86 (95.3%) | 300/302 (99.3%) | 60/60 (100.0%) | 10/10 (100.0%) |
| `config` | 59/59 (100.0%) | n/a | 20/20 (100.0%) | 4/4 (100.0%) | 1/1 (100.0%) |
| `repository.springdatajpa` | 166/166 (100.0%) | 12/12 (100.0%) | 32/32 (100.0%) | 8/8 (100.0%) | 4/4 (100.0%) |
| `util` | 112/115 (97.4%) | 9/10 (90.0%) | 29/30 (96.7%) | 8/9 (88.9%) | 2/2 (100.0%) |
| `repository.jdbc` | 1637/1764 (92.8%) | 45/52 (86.5%) | 372/399 (93.2%) | 66/66 (100.0%) | 14/14 (100.0%) |
| `rest.advice` | 213/213 (100.0%) | 2/2 (100.0%) | 45/45 (100.0%) | 7/7 (100.0%) | 1/1 (100.0%) |

- No test dependency was added; no `src/main` or `pom.xml` changes were made.
- PITest is running against the expanded suite; its final results and the three consecutive full-suite runs remain outstanding.
- Source-based quality snapshot for the 148 reported test cases: 2 `@ParameterizedTest` methods, 390 counted assertion calls (AssertJ/JUnit/MockMvc `andExpect` patterns), average 2.64 counted calls per test, and 0 `@Disabled` annotations. Method-name classification (negative terms prioritized over boundary terms) gives 27 negative/exception-oriented, 36 boundary-oriented, and 85 other/happy-path-oriented cases; treat these as naming-based categories rather than semantic annotations.

## Mutation-strengthening batch

- Reviewed the first expanded-suite PIT report: HTML summary showed mutation coverage 86% (573/668), test strength 87% (573/661), 57 classes, and 96% line coverage (1470/1527). PIT reported 7 mutants with no coverage. XML classified 569 as `KILLED`, 88 `SURVIVED`, 7 `NO_COVERAGE`, and 4 `TIMED_OUT`; the HTML/log count includes the four timeouts in its killed tally, so report both sources and keep timeout counts separate.
- Strengthened observed behavior assertions for mapper output fields/page content, REST update and delete persistence, validation response cardinality, error detail metadata, security beans, model ordering, and repository-loaded relationships. Added no mocks beyond the existing error-condition tests.
- `mvnw.cmd clean test` after this batch passed: 150 tests, 0 failures, 0 errors, 0 skipped. The prior incremental compile error after PIT named a missing generated MapStruct source under `target`; a clean build regenerated it and passed.
- Latest JaCoCo counters from the clean run:

| Package | Instructions | Branches | Lines | Methods | Classes |
|---|---:|---:|---:|---:|---:|
| `org.springframework.samples.petclinic` | 8/8 (100.0%) | n/a | 3/3 (100.0%) | 2/2 (100.0%) | 1/1 (100.0%) |
| `model` | 417/429 (97.2%) | 17/18 (94.4%) | 132/138 (95.7%) | 71/74 (95.9%) | 11/11 (100.0%) |
| `service` | 283/283 (100.0%) | 12/12 (100.0%) | 66/66 (100.0%) | 41/41 (100.0%) | 2/2 (100.0%) |
| `security` | 71/71 (100.0%) | n/a | 26/26 (100.0%) | 10/10 (100.0%) | 3/3 (100.0%) |
| `rest.validation` | 39/39 (100.0%) | 6/6 (100.0%) | 17/17 (100.0%) | 2/2 (100.0%) | 1/1 (100.0%) |
| `repository.jpa` | 500/540 (92.6%) | 26/30 (86.7%) | 110/114 (96.5%) | 39/39 (100.0%) | 7/7 (100.0%) |
| `mapper` | 1233/1279 (96.4%) | 125/136 (91.9%) | 316/327 (96.6%) | 56/56 (100.0%) | 8/8 (100.0%) |
| `rest.controller` | 1393/1396 (99.8%) | 83/86 (96.5%) | 301/302 (99.7%) | 60/60 (100.0%) | 10/10 (100.0%) |
| `config` | 59/59 (100.0%) | n/a | 21/21 (100.0%) | 4/4 (100.0%) | 1/1 (100.0%) |
| `repository.springdatajpa` | 172/172 (100.0%) | 12/12 (100.0%) | 30/30 (100.0%) | 8/8 (100.0%) | 4/4 (100.0%) |
| `util` | 112/115 (97.4%) | 9/10 (90.0%) | 27/28 (96.4%) | 8/9 (88.9%) | 2/2 (100.0%) |
| `repository.jdbc` | 1640/1765 (92.9%) | 45/52 (86.5%) | 429/449 (95.5%) | 66/66 (100.0%) | 14/14 (100.0%) |
| `rest.advice` | 213/213 (100.0%) | 2/2 (100.0%) | 48/48 (100.0%) | 7/7 (100.0%) | 1/1 (100.0%) |

- No source/package class had 0% line coverage; every logic package still meets its JaCoCo line/branch threshold.
- Uncovered MapStruct null-helper paths are constrained by model getters/setters (getters normalize null collections and setters reject null); `BindingErrorsResponse.toJSON`'s Jackson failure catch cannot be provoked through its private, fixed mapper and scalar-only payload. The four extractor timeouts are in `JdbcPetVisitExtractor.mapPrimaryKey` / `mapForeignKey`; PITest's configured timeout is unchanged.
- The new strengthened tests must be evaluated by a fresh PITest run; afterward rerun the full suite three consecutive times and record each result.
- Final source-based quality snapshot for the 150 Surefire-reported cases: 461 counted assertion calls (3.07 per case), 2 parameterized test methods, 0 `@Disabled`, and 3 excluded `suspected-bug` test tags. Name-based primary-category buckets are 27 negative/exception-oriented, 36 boundary-oriented, and 87 other/happy-path-oriented.
- A follow-up added mapper assertions for full `OwnerDto`/`VetFieldsDto` round trips, pet type names, and an all-owners pageable query's nested visits; REST vet creation/update now verifies specialty lookup by name without relying on client-supplied IDs. The clean suite passed again with 150/0/0/0.
- A temporary mapper expectation that a non-null `VisitDto` with a missing optional field yields a null Pet was removed: `VisitDto` requires `id` and `petId` in the OpenAPI contract, and the mapper intentionally creates a relationship placeholder for non-null DTOs. This was an invalid test assumption, not a confirmed production bug.
- Most recent PIT (before the just-added assertions): HTML 93% (618/668; test strength 618/661); XML statuses were 607 `KILLED`, 43 `SURVIVED`, 7 `NO_COVERAGE`, 7 `RUN_ERROR`, 4 `TIMED_OUT`. PIT's killed tally includes all 11 abnormal minions; conservatively, confirmed `KILLED`/generated is 90.9%, still above the 75% target. The detailed cause of the seven minion `RUN_ERROR`s is not present in the report/log, which only states abnormal minion exit.

## Final mutation follow-up batch

- Strengthened the `VetFieldsDto` mapping assertion to check a non-empty specialty's ID and name; added coverage for `Owner.getPet(existingName, true)`; and added a JDBC H2 integration case proving an existing user's full replacement role set is persisted.
- Focused clean run of `MapperIntegrationTests`, `ModelIntegrationTests`, and `JdbcH2UserUpdateIntegrationTests` passed: 12 tests, 0 failures, 0 errors, 0 skipped.
- Full `mvnw.cmd test` passed after production classes were rebuilt: 151 tests, 0 failures, 0 errors, 0 skipped. An initial full `clean test` attempt failed with `NoClassDefFoundError: ClinicService`; inspection found a malformed controller class descriptor in `target/classes`. `mvnw.cmd clean compile` regenerated the expected fully qualified descriptor, then the smoke test (2/2) and full suite passed. No source production code was changed.
- PIT showed the role-replacement mutant survived while tests reused named users in H2 databases configured with `DB_CLOSE_DELAY=-1`. Both role-update cases now delete their named test rows first; a targeted PIT run of `JdbcUserRepositoryImpl` generated 3 mutants and killed the role-update mutant (2 killed, 1 survived, 0 timed out).
- A model test now supplies pets through a deterministic insertion-ordered set in reverse name order; the targeted Owner PIT run killed the `List.sort` removal mutant. Its focus report generated 17 mutations across Owner methods, with 11 killed; other statuses in that restricted report do not represent full-suite totals.
- Added model assertions for the bidirectional owner/pet association and ID lookup among multiple pets. A stricter `toString` assertion first used the wrong formatting and failed; after matching the observed `ToStringCreator` format, the focused `ModelIntegrationTests` rerun passed: 7/7, 0 failures/errors/skips.
- A full PIT attempt then failed its baseline with 14 tests not passing. `javap` confirmed a leftover PIT-mutated `Owner.getPetsInternal` class in `target/classes` (the null-initialization branch was absent); `mvnw.cmd clean test` rebuilt canonical classes and passed 154 tests, 0 failures/errors/skips, and the branch was restored. This is a build-output contamination issue, not a production source change.
- Run full PIT only after the clean build; after PIT, clean again before the final three consecutive test runs. Final PIT and repeated-run totals remain pending.
