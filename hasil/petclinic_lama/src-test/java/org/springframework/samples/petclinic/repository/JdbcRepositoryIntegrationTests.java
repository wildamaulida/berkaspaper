package org.springframework.samples.petclinic.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.samples.petclinic.service.ClinicService;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(properties = {
    "spring.jpa.hibernate.ddl-auto=none",
    "spring.datasource.url=jdbc:h2:mem:jdbc-repository-test;DB_CLOSE_DELAY=-1"
})
@ActiveProfiles({"h2", "jdbc"})
@Transactional
class JdbcRepositoryIntegrationTests {

    @Autowired
    private ClinicService clinicService;

    @Test
    void shouldReadOwnersThroughJdbcRepository() {
        assertThat(clinicService.findAllOwners()).isNotEmpty();
        assertThat(clinicService.findOwnerByLastName("Davis")).isNotEmpty();
    }
}
