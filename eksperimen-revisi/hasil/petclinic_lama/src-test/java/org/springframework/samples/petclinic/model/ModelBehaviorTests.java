package org.springframework.samples.petclinic.model;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ModelBehaviorTests {

    @Test
    void baseEntityIsNewUntilIdIsAssigned() {
        PetType petType = new PetType();

        assertThat(petType.isNew()).isTrue();
        petType.setId(7);
        assertThat(petType.isNew()).isFalse();
    }

    @Test
    void ownerReturnsPetsSortedCaseInsensitivelyAndReadOnly() {
        Owner owner = new Owner();
        Pet zelda = pet("zelda");
        Pet alpha = pet("Alpha");
        owner.addPet(zelda);
        owner.addPet(alpha);

        assertThat(owner.getPets()).extracting(Pet::getName).containsExactly("Alpha", "zelda");
        assertThatThrownBy(() -> owner.getPets().add(pet("new")))
            .isInstanceOf(UnsupportedOperationException.class);
        assertThat(zelda.getOwner()).isSameAs(owner);
    }

    @Test
    void ownerFindsPetByNameAndCanIgnoreNewPets() {
        Owner owner = new Owner();
        Pet newPet = pet("Buddy");
        Pet savedPet = pet("Milo");
        savedPet.setId(3);
        owner.addPet(newPet);
        owner.addPet(savedPet);

        assertThat(owner.getPet("BUDDY")).isSameAs(newPet);
        assertThat(owner.getPet("buddy", true)).isNull();
        assertThat(owner.getPet("MILO", true)).isSameAs(savedPet);
    }

    @Test
    void ownerFindsPetByIdAndReturnsNullWhenMissing() {
        Owner owner = new Owner();
        Pet pet = pet("Milo");
        pet.setId(11);
        owner.addPet(pet);

        assertThat(owner.getPet(11)).isSameAs(pet);
        assertThat(owner.getPet(99)).isNull();
    }

    @Test
    void petSortsVisitsNewestFirstAndMaintainsBackReference() {
        Pet pet = pet("Milo");
        Visit oldVisit = visit(LocalDate.of(2024, 1, 1));
        Visit newVisit = visit(LocalDate.of(2025, 1, 1));
        pet.addVisit(oldVisit);
        pet.addVisit(newVisit);

        assertThat(pet.getVisits()).containsExactly(newVisit, oldVisit);
        assertThat(newVisit.getPet()).isSameAs(pet);
        assertThatThrownBy(() -> pet.getVisits().clear())
            .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void vetSortsSpecialtiesAndCanClearThem() {
        Vet vet = new Vet();
        Specialty surgery = specialty("surgery");
        Specialty dentistry = specialty("Dentistry");
        vet.addSpecialty(surgery);
        vet.addSpecialty(dentistry);

        assertThat(vet.getSpecialties()).extracting(Specialty::getName)
            .containsExactly("Dentistry", "surgery");
        assertThat(vet.getNrOfSpecialties()).isEqualTo(2);
        vet.clearSpecialties();
        assertThat(vet.getNrOfSpecialties()).isZero();
    }

    @Test
    void userAddsRolesToUninitializedAndExistingCollections() {
        User user = new User();

        user.addRole("OWNER_ADMIN");
        user.addRole("VET_ADMIN");

        assertThat(user.getRoles()).extracting(Role::getName)
            .containsExactlyInAnyOrder("OWNER_ADMIN", "VET_ADMIN");
    }

    @Test
    void visitDefaultsToTodayAndAllowsExplicitDate() {
        Visit visit = new Visit();

        assertThat(visit.getDate()).isEqualTo(LocalDate.now());
        visit.setDate(LocalDate.of(2020, 2, 3));
        visit.setDescription("annual check");
        assertThat(visit.getDate()).isEqualTo(LocalDate.of(2020, 2, 3));
        assertThat(visit.getDescription()).isEqualTo("annual check");
    }

    @Test
    void namedEntityUsesNameAsStringRepresentation() {
        PetType petType = new PetType();
        petType.setName("Dog");

        assertThat(petType).hasToString("Dog");
    }

    private static Pet pet(String name) {
        Pet pet = new Pet();
        pet.setName(name);
        return pet;
    }

    private static Visit visit(LocalDate date) {
        Visit visit = new Visit();
        visit.setDate(date);
        return visit;
    }

    private static Specialty specialty(String name) {
        Specialty specialty = new Specialty();
        specialty.setName(name);
        return specialty;
    }
}
