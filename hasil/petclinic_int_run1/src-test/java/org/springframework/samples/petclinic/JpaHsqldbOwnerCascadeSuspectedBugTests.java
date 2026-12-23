package org.springframework.samples.petclinic;

import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
    "spring.profiles.active=hsqldb,jpa",
    "spring.datasource.url=jdbc:hsqldb:mem:repo_jpa_owner_suspected"
})
class JpaHsqldbOwnerCascadeSuspectedBugTests extends AbstractJpaOwnerCascadeSuspectedBugTests {
}
