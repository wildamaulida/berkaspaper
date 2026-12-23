package org.springframework.samples.petclinic;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.samples.petclinic.service.ClinicService;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(properties = {
    "spring.profiles.active=h2,spring-data-jpa",
    "spring.datasource.url=jdbc:h2:mem:repo_springdata_pettype_cascade;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE"
})
class SpringDataH2PetTypeCascadeIntegrationTests {

    @Autowired
    private ClinicService clinicService;

    @Test
    void shouldDeletePetTypeAndCascadePetsAndVisits() {
        PetType petType = new PetType();
        petType.setName("cascade-type");
        clinicService.savePetType(petType);

        Pet pet = new Pet();
        pet.setName("CascadeTypePet");
        pet.setBirthDate(LocalDate.of(2021, 6, 7));
        pet.setType(petType);
        Owner owner = clinicService.findOwnerById(1);
        pet.setOwner(owner);
        clinicService.savePet(pet);

        Visit visit = new Visit();
        visit.setDate(LocalDate.of(2022, 7, 8));
        visit.setDescription("CascadeTypeVisit");
        visit.setPet(pet);
        clinicService.saveVisit(visit);

        clinicService.deletePetType(petType);

        assertThat(clinicService.findPetTypeById(petType.getId())).isNull();
        assertThat(clinicService.findPetById(pet.getId())).isNull();
        assertThat(clinicService.findVisitById(visit.getId())).isNull();
    }
}
