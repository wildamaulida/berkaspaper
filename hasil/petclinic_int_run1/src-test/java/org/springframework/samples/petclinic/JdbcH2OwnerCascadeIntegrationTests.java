package org.springframework.samples.petclinic;

import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
    "spring.profiles.active=h2,jdbc",
    "spring.datasource.url=jdbc:h2:mem:repo_jdbc_h2;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE"
})
class JdbcH2OwnerCascadeIntegrationTests extends AbstractJdbcOwnerCascadeIntegrationTests {
}
