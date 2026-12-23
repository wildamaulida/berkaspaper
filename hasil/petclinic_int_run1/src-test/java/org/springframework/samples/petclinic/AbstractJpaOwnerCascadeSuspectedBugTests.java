package org.springframework.samples.petclinic;

import java.time.LocalDate;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.service.ClinicService;

import static org.assertj.core.api.Assertions.assertThat;

abstract class AbstractJpaOwnerCascadeSuspectedBugTests {

    @Autowired
    private ClinicService clinicService;

    @Tag("suspected-bug")
    @Test
    void shouldDeleteOwnerWithoutDeletingSharedPetTypeOrOtherOwnersPets() {
        Owner owner = new Owner();
        owner.setFirstName("Integration");
        owner.setLastName("OrmCascade");
        owner.setAddress("3 Test Street");
        owner.setCity("Testville");
        owner.setTelephone("1234567890");
        clinicService.saveOwner(owner);

        Pet pet = new Pet();
        pet.setName("OrmCascadePet");
        pet.setBirthDate(LocalDate.of(2020, 4, 5));
        pet.setType(clinicService.findPetTypeById(1));
        pet.setOwner(owner);
        clinicService.savePet(pet);

        clinicService.deleteOwner(clinicService.findOwnerById(owner.getId()));

        assertThat(clinicService.findPetTypeById(1)).isNotNull();
        assertThat(clinicService.findPetById(1)).isNotNull();
    }
}
