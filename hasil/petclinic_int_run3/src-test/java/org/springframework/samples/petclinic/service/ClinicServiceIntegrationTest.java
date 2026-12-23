package org.springframework.samples.petclinic.service;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.data.domain.PageRequest;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.model.Vet;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class ClinicServiceIntegrationTest {

    @Autowired
    private ClinicService clinicService;

    @Autowired
    private EntityManager entityManager;

    @Test
    void shouldFindClinicRecordsWithAndWithoutOwnerFilter() {
        assertThat(clinicService.findAllPets()).hasSize(13);
        assertThat(clinicService.findAllVisits()).hasSize(4);
        assertThat(clinicService.findAllOwners()).hasSize(10);
        assertThat(clinicService.findAllVets()).hasSize(6);
        assertThat(clinicService.findVets()).hasSize(6);
        assertThat(clinicService.findAllPetTypes()).hasSize(6);
        assertThat(clinicService.findPetTypes()).hasSize(6);
        assertThat(clinicService.findAllSpecialties()).hasSize(3);
        assertThat(clinicService.findOwners("Dav", PageRequest.of(0, 1)).getTotalElements()).isEqualTo(2);
        assertThat(clinicService.findOwners(null, PageRequest.of(0, 4)).getTotalElements()).isEqualTo(10);
        assertThat(clinicService.findOwnerByLastName("Frank")).singleElement()
            .extracting(Owner::getLastName).isEqualTo("Franklin");
    }

    @Test
    void shouldReturnNullForMissingClinicEntities() {
        assertThat(clinicService.findOwnerById(-1)).isNull();
        assertThat(clinicService.findPetById(-1)).isNull();
        assertThat(clinicService.findVetById(-1)).isNull();
        assertThat(clinicService.findVisitById(-1)).isNull();
        assertThat(clinicService.findPetTypeById(-1)).isNull();
        assertThat(clinicService.findSpecialtyById(-1)).isNull();
        assertThat(clinicService.findSpecialtiesByNameIn(Set.of("missing"))).isEmpty();
    }

    @Test
    void shouldSavePetUsingExistingPetType() {
        Owner owner = clinicService.findOwnerById(1);
        Pet pet = new Pet();
        pet.setName("Service-created pet");
        pet.setBirthDate(LocalDate.of(2017, 5, 6));
        pet.setOwner(owner);
        PetType unresolvedType = new PetType();
        unresolvedType.setId(1);
        pet.setType(unresolvedType);

        clinicService.savePet(pet);

        Pet saved = clinicService.findPetById(pet.getId());
        assertThat(saved.getName()).isEqualTo("Service-created pet");
        assertThat(saved.getType().getName()).isEqualTo("cat");
        assertThat(saved.getOwner().getLastName()).isEqualTo("Franklin");
    }

    @Test
    void shouldSaveAndDeleteOwner() {
        Owner owner = new Owner();
        owner.setFirstName("Ada");
        owner.setLastName("ServiceOwner");
        owner.setAddress("1 Test Street");
        owner.setCity("Test City");
        owner.setTelephone("1234567890");

        clinicService.saveOwner(owner);
        assertThat(clinicService.findOwnerById(owner.getId()).getLastName()).isEqualTo("ServiceOwner");

        clinicService.deleteOwner(owner);

        assertThat(clinicService.findOwnerById(owner.getId())).isNull();
    }

    @Test
    void shouldSaveAndDeleteVet() {
        Vet vet = new Vet();
        vet.setFirstName("Katherine");
        vet.setLastName("ServiceVet");

        clinicService.saveVet(vet);
        assertThat(clinicService.findVetById(vet.getId()).getLastName()).isEqualTo("ServiceVet");

        clinicService.deleteVet(vet);

        assertThat(clinicService.findVetById(vet.getId())).isNull();
    }

    @Test
    void shouldSaveAndDeletePetType() {
        PetType petType = new PetType();
        petType.setName("service-only type");

        clinicService.savePetType(petType);
        assertThat(clinicService.findPetTypeById(petType.getId()).getName()).isEqualTo("service-only type");

        clinicService.deletePetType(petType);

        assertThat(clinicService.findPetTypeById(petType.getId())).isNull();
    }

    @Test
    void shouldSaveAndDeleteSpecialtyAndSearchByName() {
        Specialty specialty = new Specialty();
        specialty.setName("service-only specialty");

        clinicService.saveSpecialty(specialty);
        assertThat(clinicService.findSpecialtyById(specialty.getId()).getName()).isEqualTo("service-only specialty");
        assertThat(clinicService.findSpecialtiesByNameIn(Set.of("surgery", "service-only specialty")))
            .extracting(Specialty::getName).containsExactlyInAnyOrder("surgery", "service-only specialty");

        clinicService.deleteSpecialty(specialty);

        assertThat(clinicService.findSpecialtyById(specialty.getId())).isNull();
    }

    @Test
    void shouldSaveAndDeleteVisitUsingEntityId() {
        Visit visit = new Visit();
        visit.setDate(LocalDate.of(2022, 6, 7));
        visit.setDescription("service-created visit");
        visit.setPet(clinicService.findPetById(7));

        clinicService.saveVisit(visit);
        assertThat(clinicService.findVisitById(visit.getId()).getDescription()).isEqualTo("service-created visit");

        Visit reference = new Visit();
        reference.setId(visit.getId());
        clinicService.deleteVisit(reference);
        entityManager.clear();

        assertThat(clinicService.findVisitById(visit.getId())).isNull();
    }

    @Test
    void shouldDeletePetUsingEntityId() {
        Pet reference = new Pet();
        reference.setId(1);

        clinicService.deletePet(reference);

        assertThat(clinicService.findPetById(1)).isNull();
    }
}
