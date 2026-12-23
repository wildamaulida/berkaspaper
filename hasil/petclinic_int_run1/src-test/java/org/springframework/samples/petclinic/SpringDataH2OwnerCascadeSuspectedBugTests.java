package org.springframework.samples.petclinic;

import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
    "spring.profiles.active=h2,spring-data-jpa",
    "spring.datasource.url=jdbc:h2:mem:repo_springdata_owner_suspected;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE"
})
class SpringDataH2OwnerCascadeSuspectedBugTests extends AbstractJpaOwnerCascadeSuspectedBugTests {
}
