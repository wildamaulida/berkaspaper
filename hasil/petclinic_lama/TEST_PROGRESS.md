# Test Progress

## Step 0: inventory and spike

The project currently contains 85 production Java source files and no source
test files. The canonical baseline command was `mvn clean test`; it completed
successfully with 0 tests in 57.639 seconds on 2026-11-11. The generated
OpenAPI sources are under `target/generated-sources` and are not part of this
inventory.

### Production-class inventory

| Production class | Planned test class | Status |
|---|---|---|
| `PetClinicApplication` | `PetClinicApplicationTests` | Planned |
| `config/SwaggerConfig` | `SwaggerConfigTests` | Planned |
| `mapper/OwnerMapper` | `OwnerMapperTests` | Planned |
| `mapper/PetMapper` | `PetMapperTests` | Planned |
| `mapper/PetTypeMapper` | `PetTypeMapperTests` | Planned |
| `mapper/SpecialtyMapper` | `SpecialtyMapperTests` | Planned |
| `mapper/UserMapper` | `UserMapperTests` | Planned |
| `mapper/VetMapper` | `VetMapperTests` | Planned |
| `mapper/VisitMapper` | `VisitMapperTests` | Planned |
| `model/BaseEntity` | `BaseEntityTests` | Planned |
| `model/NamedEntity` | `NamedEntityTests` | Planned |
| `model/Owner` | `OwnerTests` | Planned |
| `model/Person` | `PersonTests` | Planned |
| `model/Pet` | `PetTests` | Planned |
| `model/PetType` | `PetTypeTests` | Planned |
| `model/Role` | `RoleTests` | Planned |
| `model/Specialty` | `SpecialtyTests` | Planned |
| `model/User` | `UserTests` | Planned |
| `model/Vet` | `VetTests` | Planned |
| `model/Visit` | `VisitTests` | Planned |
| `repository/OwnerRepository` | `RepositoryContractTests` | Interface; covered through implementations |
| `repository/PetRepository` | `RepositoryContractTests` | Interface; covered through implementations |
| `repository/PetTypeRepository` | `RepositoryContractTests` | Interface; covered through implementations |
| `repository/SpecialtyRepository` | `RepositoryContractTests` | Interface; covered through implementations |
| `repository/UserRepository` | `RepositoryContractTests` | Interface; covered through implementations |
| `repository/VetRepository` | `RepositoryContractTests` | Interface; covered through implementations |
| `repository/VisitRepository` | `RepositoryContractTests` | Interface; covered through implementations |
| `repository/jdbc/JdbcOwnerRepositoryImpl` | `JdbcRepositoryTests` | Planned |
| `repository/jdbc/JdbcPet` | `JdbcRepositoryTests` | Planned |
| `repository/jdbc/JdbcPetRepositoryImpl` | `JdbcRepositoryTests` | Planned |
| `repository/jdbc/JdbcPetRowMapper` | `JdbcRepositoryTests` | Planned |
| `repository/jdbc/JdbcPetTypeRepositoryImpl` | `JdbcRepositoryTests` | Planned |
| `repository/jdbc/JdbcPetVisitExtractor` | `JdbcRepositoryTests` | Planned |
| `repository/jdbc/JdbcSpecialtyRepositoryImpl` | `JdbcRepositoryTests` | Planned |
| `repository/jdbc/JdbcUserRepositoryImpl` | `JdbcRepositoryTests` | Planned |
| `repository/jdbc/JdbcVetRepositoryImpl` | `JdbcRepositoryTests` | Planned |
| `repository/jdbc/JdbcVisitRepositoryImpl` | `JdbcRepositoryTests` | Planned |
| `repository/jdbc/JdbcVisitRowMapper` | `JdbcRepositoryTests` | Planned |
| `repository/jpa/JpaOwnerRepositoryImpl` | `JpaRepositoryTests` | Planned |
| `repository/jpa/JpaPetRepositoryImpl` | `JpaRepositoryTests` | Planned |
| `repository/jpa/JpaPetTypeRepositoryImpl` | `JpaRepositoryTests` | Planned |
| `repository/jpa/JpaSpecialtyRepositoryImpl` | `JpaRepositoryTests` | Planned |
| `repository/jpa/JpaUserRepositoryImpl` | `JpaRepositoryTests` | Planned |
| `repository/jpa/JpaVetRepositoryImpl` | `JpaRepositoryTests` | Planned |
| `repository/jpa/JpaVisitRepositoryImpl` | `JpaRepositoryTests` | Planned |
| `repository/springdatajpa/PetRepositoryOverride` | `SpringDataRepositoryTests` | Interface; covered through adapter |
| `repository/springdatajpa/PetTypeRepositoryOverride` | `SpringDataRepositoryTests` | Interface; covered through adapter |
| `repository/springdatajpa/SpecialtyRepositoryOverride` | `SpringDataRepositoryTests` | Interface; covered through adapter |
| `repository/springdatajpa/SpringDataOwnerRepository` | `SpringDataRepositoryTests` | Planned |
| `repository/springdatajpa/SpringDataPetRepository` | `SpringDataRepositoryTests` | Planned |
| `repository/springdatajpa/SpringDataPetRepositoryImpl` | `SpringDataRepositoryTests` | Planned |
| `repository/springdatajpa/SpringDataPetTypeRepository` | `SpringDataRepositoryTests` | Planned |
| `repository/springdatajpa/SpringDataPetTypeRepositoryImpl` | `SpringDataRepositoryTests` | Planned |
| `repository/springdatajpa/SpringDataSpecialtyRepository` | `SpringDataRepositoryTests` | Planned |
| `repository/springdatajpa/SpringDataSpecialtyRepositoryImpl` | `SpringDataRepositoryTests` | Planned |
| `repository/springdatajpa/SpringDataUserRepository` | `SpringDataRepositoryTests` | Planned |
| `repository/springdatajpa/SpringDataVetRepository` | `SpringDataRepositoryTests` | Planned |
| `repository/springdatajpa/SpringDataVisitRepository` | `SpringDataRepositoryTests` | Planned |
| `repository/springdatajpa/SpringDataVisitRepositoryImpl` | `SpringDataRepositoryTests` | Planned |
| `repository/springdatajpa/VisitRepositoryOverride` | `SpringDataRepositoryTests` | Interface; covered through adapter |
| `rest/advice/ExceptionControllerAdvice` | `ExceptionControllerAdviceTests` | Planned |
| `rest/controller/BindingErrorsResponse` | `BindingErrorsResponseTests` | Planned |
| `rest/controller/OwnerRestController` | `OwnerRestControllerTests` | Planned |
| `rest/controller/PetRestController` | `PetRestControllerTests` | Planned |
| `rest/controller/PetTypeRestController` | `PetTypeRestControllerTests` | Planned |
| `rest/controller/RootRestController` | `RootRestControllerTests` | Planned |
| `rest/controller/SpecialtyRestController` | `SpecialtyRestControllerTests` | Planned |
| `rest/controller/UserRestController` | `UserRestControllerTests` | Planned |
| `rest/controller/VetRestController` | `VetRestControllerTests` | Planned |
| `rest/controller/VisitRestController` | `VisitRestControllerTests` | Planned |
| `rest/validation/PetAgeValidation` | `PetAgeValidationTests` | Planned |
| `rest/validation/PetAgeValidator` | `PetAgeValidatorTests` | Planned |
| `security/BasicAuthenticationConfig` | `SecurityConfigTests` | Planned |
| `security/DisableSecurityConfig` | `SecurityConfigTests` | Planned |
| `security/Roles` | `RolesTests` | Planned |
| `service/ClinicService` | `ClinicServiceTests` | Interface; covered through implementation |
| `service/ClinicServiceImpl` | `ClinicServiceImplTests` | Planned |
| `service/UserService` | `UserServiceTests` | Interface; covered through implementation |
| `service/UserServiceImpl` | `UserServiceImplTests` | Planned |
| `util/CallMonitoringAspect` | `CallMonitoringAspectTests` | Planned |
| `util/EntityUtils` | `EntityUtilsTests` | Planned |

### Explicit exclusions

`model/package-info`, `repository/jdbc/package-info`,
`repository/jpa/package-info`, and `rest/package-info` contain package
metadata only. Repository and service interfaces without default methods are
covered by their concrete implementations and contract tests. Generated
OpenAPI DTO/API sources and annotations are excluded from hand-written tests.

### Spike plan

Before adding the full suite, add and compile one focused test for each
required technique: pure unit, standalone MockMvc, `@SpringBootTest` with H2,
`@WebMvcTest`, and security. The spike must pass with Spring Boot 4.0.6
imports before batch implementation begins.

### Spike result

The five spike tests pass with `mvn -Dtest="*SpikeTest" test` (5 tests,
0 failures, 0 errors). Spring Boot 4 test-slice annotations resolve from
`org.springframework.boot.webmvc.test.autoconfigure`; the dedicated
`spring-boot-starter-webmvc-test` and `spring-boot-starter-data-jpa-test`
dependencies are now declared with test scope. The full-context database spike
requires `spring.jpa.hibernate.ddl-auto=none` and
`spring.sql.init.mode=never` because the existing H2 schema script conflicts
with Hibernate-created indexes; this is isolated to the spike and will not
silently mask repository integration failures. The Web MVC spike disables
filters explicitly so it tests MVC wiring rather than the default security
chain.

## Measurements

| Measure | Value |
|---|---|
| Baseline test command | `mvn clean test` |
| Baseline result | PASS, 0 tests |
| Baseline elapsed time | 57.639 seconds |
| JaCoCo report | Pending |
| PITest report | Latest: 669 mutants, 173 killed, 112 survived, 380 no coverage, 4 timed out; mutation score 60.7% excluding no-coverage/timed-out mutants |

## Batch status

Spike batch is complete and green. Full coverage batches have not started.
Production code has not been modified.

## Completed batches

| Batch | Tests | Result |
|---|---:|---|
| Spike tests | 5 | PASS |
| Model behavior | 9 | PASS |
| Mapper behavior | 8 | PASS |
| Utility/validation/advice | 11 | PASS |
| Controller behavior | 6 | PASS |
| Service unit behavior | 4 | PASS |
| Spring Data H2 integration | 2 | PASS |
| JPA H2 integration | 1 | PASS |
| JDBC H2 integration | 1 | PASS |
| Security behavior | 2 | PASS |

The current full suite contains 49 tests and passed after the repository
profile additions. The latest `mvn jacoco:report` analyzed 65 classes.
The expanded PITest run completed successfully in 12:33 minutes and examined
96 test methods. The raw report is `target/pit-reports/mutations.xml`.

### Current measured JaCoCo coverage

The report was generated by `mvn test` with HTML, XML, and CSV formats. The
current package totals are recorded as covered/total counts:

| Package | Instruction | Branch | Line | Method |
|---|---:|---:|---:|---:|
| model | 354/429 | 18/18 | 113/138 | 65/74 |
| mapper | 525/1279 | 35/136 | 141/327 | 33/56 |
| service | 119/283 | 2/12 | 31/66 | 17/41 |
| rest.controller | 455/1396 | 18/86 | 125/302 | 33/60 |
| rest.validation | 39/39 | 6/6 | 17/17 | 2/2 |
| rest.advice | 213/213 | 2/2 | 48/48 | 7/7 |
| util | 106/115 | 8/10 | 25/28 | 7/9 |
| security | 36/71 | 0/0 | 12/26 | 5/10 |
| repository.springdatajpa | 12/172 | 0/12 | 4/30 | 4/8 |
| repository.jpa | 0/540 | 0/30 | 0/114 | 0/39 |
| repository.jdbc | 0/1765 | 0/52 | 0/451 | 0/66 |
