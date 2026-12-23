package org.springframework.samples.petclinic.repository.jpa;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(properties = {
    "spring.datasource.url=jdbc:hsqldb:mem:petclinic_jpa_hsqldb"
})
@ActiveProfiles(value = {"hsqldb", "jpa"}, inheritProfiles = false)
class JpaHsqldbRepositoryIntegrationTest extends JpaRepositoryIntegrationTest {

    @Test
    @Tag("suspected-bug")
    @Override
    void shouldDeleteLinkedSpecialtyAndItsVetLinks() {
        super.shouldDeleteLinkedSpecialtyAndItsVetLinks();
    }

    @Test
    @Tag("suspected-bug")
    @Override
    void shouldDeleteDetachedLinkedSpecialtyAndItsLinks() {
        super.shouldDeleteDetachedLinkedSpecialtyAndItsLinks();
    }
}
