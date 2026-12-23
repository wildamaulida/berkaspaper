package org.springframework.samples.petclinic;

import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
    "spring.profiles.active=hsqldb,jdbc",
    "spring.datasource.url=jdbc:hsqldb:mem:repo_jdbc_hsqldb"
})
class JdbcHsqldbOwnerCascadeIntegrationTests extends AbstractJdbcOwnerCascadeIntegrationTests {
}
