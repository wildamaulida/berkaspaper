package org.springframework.samples.petclinic.repository.jdbc;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(properties = {
    "spring.datasource.url=jdbc:hsqldb:mem:petclinic_jdbc_hsqldb"
})
@ActiveProfiles(value = {"hsqldb", "jdbc"}, inheritProfiles = false)
class JdbcHsqldbRepositoryIntegrationTest extends JdbcRepositoryIntegrationTest {
}
