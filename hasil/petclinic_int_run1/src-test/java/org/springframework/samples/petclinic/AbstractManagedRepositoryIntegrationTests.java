package org.springframework.samples.petclinic;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Vet;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.samples.petclinic.service.ClinicService;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@Transactional
abstract class AbstractManagedRepositoryIntegrationTests {

    @Autowired
    private ClinicService clinicService;

    @Test
    void shouldDeleteManagedPet() {
        Pet pet = new Pet();
        pet.setName("ManagedPetDelete");
        pet.setBirthDate(LocalDate.of(2021, 1, 2));
        pet.setType(clinicService.findPetTypeById(1));
        pet.setOwner(clinicService.findOwnerById(1));
        clinicService.savePet(pet);

        clinicService.deletePet(pet);

        assertThat(clinicService.findPetById(pet.getId())).isNull();
    }

    @Test
    void shouldDeleteManagedPetTypeWithoutChildren() {
        PetType petType = new PetType();
        petType.setName("ManagedPetTypeDelete");
        clinicService.savePetType(petType);

        clinicService.deletePetType(petType);

        assertThat(clinicService.findPetTypeById(petType.getId())).isNull();
    }

    @Test
    void shouldDeleteManagedSpecialty() {
        Specialty specialty = new Specialty();
        specialty.setName("ManagedSpecialtyDelete");
        clinicService.saveSpecialty(specialty);

        clinicService.deleteSpecialty(specialty);

        assertThat(clinicService.findSpecialtyById(specialty.getId())).isNull();
    }

    @Test
    void shouldDeleteManagedVet() {
        Vet vet = new Vet();
        vet.setFirstName("Managed");
        vet.setLastName("VetDelete");
        clinicService.saveVet(vet);

        clinicService.deleteVet(vet);

        assertThat(clinicService.findVetById(vet.getId())).isNull();
    }

    @Test
    void shouldDeleteManagedOwnerWithoutChildren() {
        Owner owner = new Owner();
        owner.setFirstName("Managed");
        owner.setLastName("OwnerDelete");
        owner.setAddress("4 Test Street");
        owner.setCity("Testville");
        owner.setTelephone("1234567890");
        clinicService.saveOwner(owner);

        clinicService.deleteOwner(owner);

        assertThat(clinicService.findOwnerById(owner.getId())).isNull();
    }

    @Test
    void shouldDeleteManagedVisit() {
        Visit visit = new Visit();
        visit.setDate(LocalDate.of(2023, 2, 3));
        visit.setDescription("ManagedVisitDelete");
        visit.setPet(clinicService.findPetById(1));
        clinicService.saveVisit(visit);

        clinicService.deleteVisit(visit);

        assertThat(clinicService.findVisitById(visit.getId())).isNull();
    }
}
