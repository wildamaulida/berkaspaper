package org.springframework.samples.petclinic;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.samples.petclinic.service.ClinicService;

import static org.assertj.core.api.Assertions.assertThat;

abstract class AbstractJdbcOwnerCascadeIntegrationTests {

    @Autowired
    private ClinicService clinicService;

    @Test
    void shouldDeleteOwnerAndCascadeItsPetsAndVisits() {
        Owner owner = new Owner();
        owner.setFirstName("Integration");
        owner.setLastName("JdbcCascade");
        owner.setAddress("2 Test Street");
        owner.setCity("Testville");
        owner.setTelephone("1234567890");
        clinicService.saveOwner(owner);

        Pet pet = new Pet();
        pet.setName("JdbcCascadePet");
        pet.setBirthDate(LocalDate.of(2020, 3, 4));
        pet.setType(clinicService.findPetTypeById(1));
        pet.setOwner(owner);
        clinicService.savePet(pet);

        Visit visit = new Visit();
        visit.setDate(LocalDate.of(2022, 1, 2));
        visit.setDescription("JdbcCascadeVisit");
        visit.setPet(pet);
        clinicService.saveVisit(visit);

        Owner loadedOwner = clinicService.findOwnerById(owner.getId());
        assertThat(loadedOwner.getPets()).extracting(Pet::getName).containsExactly("JdbcCascadePet");

        clinicService.deleteOwner(loadedOwner);

        assertThat(clinicService.findOwnerByLastName("JdbcCascade")).isEmpty();
        assertThat(clinicService.findPetById(pet.getId())).isNull();
        assertThat(clinicService.findVisitById(visit.getId())).isNull();
    }
}
