package org.springframework.samples.petclinic;

import java.time.LocalDate;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.samples.petclinic.service.ClinicService;

import static org.assertj.core.api.Assertions.assertThat;

@Tag("suspected-bug")
@SpringBootTest(properties = {
    "spring.profiles.active=h2,jpa",
    "spring.datasource.url=jdbc:h2:mem:repo_jpa_visit_delete_suspected;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE"
})
class JpaVisitDeleteSuspectedBugTests {

    @Autowired
    private ClinicService clinicService;

    @Test
    void shouldDeletePersistedVisit() {
        Visit visit = new Visit();
        visit.setDate(LocalDate.of(2022, 4, 5));
        visit.setDescription("VisitDeleteSuspectedBug");
        visit.setPet(clinicService.findPetById(1));
        clinicService.saveVisit(visit);

        assertThat(clinicService.findVisitById(visit.getId())).isNotNull();

        clinicService.deleteVisit(visit);

        assertThat(clinicService.findVisitById(visit.getId())).isNull();
    }
}
