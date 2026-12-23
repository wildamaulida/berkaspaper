package org.springframework.samples.petclinic.model;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.samples.petclinic.service.ClinicService;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class ModelRelationshipIntegrationTest {

    @Autowired
    private ClinicService clinicService;

    @Autowired
    private EntityManager entityManager;

    @Test
    void shouldManageOwnerPetRelationshipAndNewPetLookup() {
        Owner owner = createOwner();
        clinicService.saveOwner(owner);

        assertThat(owner.getPets()).isEmpty();
        assertThat(owner.getPet("unknown")).isNull();

        Pet pet = createPet("Nori", owner);
        owner.addPet(pet);

        assertThat(pet.getOwner()).isSameAs(owner);
        assertThat(owner.getPet("nori")).isSameAs(pet);
        assertThat(owner.getPet("nori", true)).isNull();

        clinicService.savePet(pet);
        entityManager.flush();
        entityManager.clear();

        Owner persistedOwner = clinicService.findOwnerById(owner.getId());
        Pet persistedPet = persistedOwner.getPet(pet.getId());
        assertThat(persistedPet.getName()).isEqualTo("Nori");
        assertThat(persistedOwner.getPet("NORI", true)).isSameAs(persistedPet);
        assertThat(persistedOwner.getPets()).containsExactly(persistedPet);
    }

    @Test
    @Tag("suspected-bug")
    void shouldReturnNullWhenPetIdDoesNotMatchAnyPet() {
        Owner owner = createOwner();
        Pet pet = createPet("Nori", owner);
        owner.addPet(pet);

        assertThat(owner.getPet(Integer.valueOf(-1))).isNull();
    }

    @Test
    void shouldSortOwnerPetsAndVeterinarianSpecialties() {
        Owner owner = createOwner();
        Pet zulu = createPet("Zulu", owner);
        Pet alpha = createPet("alpha", owner);
        owner.setPets(List.of(zulu, alpha));

        assertThat(owner.getPets()).containsExactly(alpha, zulu);
        assertThat(owner.toString()).contains("ModelFlow", "1234567890");

        Vet vet = new Vet();
        Specialty surgery = clinicService.findSpecialtyById(2);
        Specialty radiology = clinicService.findSpecialtyById(1);
        vet.setSpecialties(List.of(surgery));
        vet.addSpecialty(radiology);

        assertThat(vet.getSpecialties()).extracting(Specialty::getName)
            .containsExactly("radiology", "surgery");
        assertThat(vet.getNrOfSpecialties()).isEqualTo(2);
    }

    @Test
    void shouldKeepVisitsLinkedAndOrderedByMostRecentDate() {
        Pet pet = clinicService.findPetById(7);

        assertThat(new Pet().getVisits()).isEmpty();
        Pet visitsFromList = new Pet();
        visitsFromList.setVisits(List.of(
            createVisit("list visit", LocalDate.of(2020, 1, 1)),
            createVisit("newer list visit", LocalDate.of(2021, 1, 1))));
        assertThat(visitsFromList.getVisits()).extracting(Visit::getDescription)
            .containsExactly("newer list visit", "list visit");
        Visit recent = createVisit("recent visit", LocalDate.of(2022, 4, 1));
        Visit earlier = createVisit("earlier visit", LocalDate.of(2021, 3, 1));
        pet.addVisit(earlier);
        pet.addVisit(recent);

        assertThat(recent.getPet()).isSameAs(pet);
        assertThat(pet.getVisits()).extracting(Visit::getDescription)
            .containsSubsequence("recent visit", "earlier visit");
        assertThatExceptionOfType(UnsupportedOperationException.class)
            .isThrownBy(() -> pet.getVisits().add(new Visit()));

        clinicService.saveVisit(earlier);
        clinicService.saveVisit(recent);
        entityManager.flush();
        entityManager.clear();

        assertThat(clinicService.findPetById(7).getVisits()).extracting(Visit::getDescription)
            .hasSize(4)
            .containsSubsequence("recent visit", "earlier visit")
            .contains("rabies shot", "spayed");
    }

    @Test
    void shouldSortAndClearVeterinarianSpecialties() {
        Vet vet = new Vet();
        Specialty surgery = clinicService.findSpecialtyById(2);
        Specialty radiology = clinicService.findSpecialtyById(1);
        vet.addSpecialty(surgery);
        vet.addSpecialty(radiology);

        assertThat(vet.getNrOfSpecialties()).isEqualTo(2);
        assertThat(vet.getSpecialties()).extracting(Specialty::getName)
            .containsExactly("radiology", "surgery");

        vet.clearSpecialties();

        assertThat(vet.getNrOfSpecialties()).isZero();
        assertThat(vet.getSpecialties()).isEmpty();
    }

    private Owner createOwner() {
        Owner owner = new Owner();
        owner.setFirstName("Nora");
        owner.setLastName("ModelFlow");
        owner.setAddress("1 Model Street");
        owner.setCity("Test City");
        owner.setTelephone("1234567890");
        return owner;
    }

    private Pet createPet(String name, Owner owner) {
        Pet pet = new Pet();
        pet.setName(name);
        pet.setBirthDate(LocalDate.of(2017, 5, 6));
        pet.setOwner(owner);
        pet.setType(clinicService.findPetTypeById(1));
        return pet;
    }

    private static Visit createVisit(String description, LocalDate date) {
        Visit visit = new Visit();
        visit.setDescription(description);
        visit.setDate(date);
        return visit;
    }
}
