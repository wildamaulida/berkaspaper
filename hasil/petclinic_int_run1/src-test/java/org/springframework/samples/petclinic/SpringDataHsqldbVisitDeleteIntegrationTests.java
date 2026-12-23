package org.springframework.samples.petclinic;

import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
    "spring.profiles.active=hsqldb,spring-data-jpa",
    "spring.datasource.url=jdbc:hsqldb:mem:repo_springdata_hsqldb"
})
class SpringDataHsqldbVisitDeleteIntegrationTests extends AbstractVisitDeleteIntegrationTests {
}
