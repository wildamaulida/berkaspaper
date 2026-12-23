package org.springframework.samples.petclinic;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.samples.petclinic.service.ClinicService;

import static org.assertj.core.api.Assertions.assertThat;

abstract class AbstractVisitDeleteIntegrationTests {

    @Autowired
    private ClinicService clinicService;

    @Test
    void shouldDeletePersistedVisit() {
        Visit visit = new Visit();
        visit.setDate(LocalDate.of(2022, 4, 5));
        visit.setDescription("VisitDeleteLifecycle");
        visit.setPet(clinicService.findPetById(1));
        clinicService.saveVisit(visit);

        assertThat(clinicService.findVisitById(visit.getId())).isNotNull();

        clinicService.deleteVisit(visit);

        assertThat(clinicService.findVisitById(visit.getId())).isNull();
    }
}
