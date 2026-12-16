package org.springframework.samples.petclinic.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ModelBehaviorTest {

    @Test
    void shouldTreatEntityWithoutIdAsNewAndEntityWithIdAsPersisted() {
        // Arrange
        BaseEntity entity = new BaseEntity();

        // Act and Assert
        assertTrue(entity.isNew());
        entity.setId(8);
        assertFalse(entity.isNew());
    }

    @Test
    void shouldUseNameAsNamedEntityStringForSubclasses() {
        // Arrange
        PetType petType = new PetType();
        petType.setName("bird");
        Specialty specialty = new Specialty();
        specialty.setName("radiology");

        // Act and Assert
        assertEquals("bird", petType.toString());
        assertEquals("radiology", specialty.toString());
    }

    @Test
    void shouldSortOwnerPetsAndKeepOwnerRelationship() {
        // Arrange
        Owner owner = new Owner();
        Pet second = pet(2, "Zebra");
        Pet first = pet(1, "alpha");

        // Act
        owner.addPet(second);
        owner.addPet(first);

        // Assert
        assertEquals(List.of(first, second), owner.getPets());
        assertSame(owner, first.getOwner());
        assertSame(owner, second.getOwner());
        assertThrows(UnsupportedOperationException.class, () -> owner.getPets().add(pet(3, "new")));
    }

    @Test
    void shouldIncludeOwnerDetailsInStringRepresentation() {
        // Arrange
        Owner owner = new Owner();
        owner.setFirstName("Ada");
        owner.setLastName("Lovelace");
        owner.setAddress("12 Analytical Engine Way");
        owner.setCity("London");
        owner.setTelephone("1234567890");

        // Act
        String text = owner.toString();

        // Assert
        assertTrue(text.contains("firstName = 'Ada'"));
        assertTrue(text.contains("lastName = 'Lovelace'"));
        assertTrue(text.contains("address = '12 Analytical Engine Way'"));
        assertTrue(text.contains("city = 'London'"));
        assertTrue(text.contains("telephone = '1234567890'"));
    }

    @Test
    void shouldFindPetByNameCaseInsensitivelyAndOptionallyIgnoreNewPets() {
        // Arrange
        Owner owner = new Owner();
        Pet persisted = pet(7, "Milo");
        owner.addPet(persisted);
        Owner ownerWithNewPet = new Owner();
        Pet newPet = pet(null, "Newcomer");
        ownerWithNewPet.addPet(newPet);

        // Act and Assert
        assertSame(persisted, owner.getPet("mIlO"));
        assertSame(persisted, owner.getPet("MILO", true));
        assertNull(owner.getPet("unknown"));
        assertSame(persisted, owner.getPet(7));
        assertNull(owner.getPet(404));
        assertNull(ownerWithNewPet.getPet("Newcomer", true));
        assertSame(newPet, ownerWithNewPet.getPet("NEWCOMER"));
    }

    @Test
    void shouldSortPetVisitsNewestFirstAndMaintainPetRelationship() {
        // Arrange
        Pet pet = pet(4, "Milo");
        Visit older = visit(LocalDate.of(2020, 1, 1), "older");
        Visit newer = visit(LocalDate.of(2024, 5, 1), "newer");
        Visit middle = visit(LocalDate.of(2022, 6, 1), "middle");

        // Act
        pet.addVisit(older);
        pet.addVisit(newer);
        pet.addVisit(middle);

        // Assert
        assertEquals(List.of(newer, middle, older), pet.getVisits());
        assertSame(pet, older.getPet());
        assertThrows(UnsupportedOperationException.class, () -> pet.getVisits().clear());
    }

    @Test
    void shouldStorePetBirthDateAndType() {
        // Arrange
        Pet pet = pet(5, "Milo");
        LocalDate birthDate = LocalDate.of(2021, 3, 4);
        PetType type = new PetType();
        type.setName("cat");

        // Act
        pet.setBirthDate(birthDate);
        pet.setType(type);

        // Assert
        assertEquals(birthDate, pet.getBirthDate());
        assertSame(type, pet.getType());
    }

    @Test
    void shouldSortVetSpecialtiesAndClearThem() {
        // Arrange
        Vet vet = new Vet();
        Specialty surgery = specialty("surgery");
        Specialty dentistry = specialty("dentistry");
        vet.addSpecialty(surgery);
        vet.addSpecialty(dentistry);

        // Act and Assert
        assertEquals(2, vet.getNrOfSpecialties());
        assertEquals(List.of(dentistry, surgery), vet.getSpecialties());
        assertThrows(UnsupportedOperationException.class, () -> vet.getSpecialties().clear());
        vet.clearSpecialties();
        assertEquals(0, vet.getNrOfSpecialties());
    }

    @Test
    void shouldCopyPetVisitAndSpecialtyCollectionsOnAssignment() {
        // Arrange
        Owner owner = new Owner();
        Pet pet = pet(5, "Milo");
        List<Pet> pets = new ArrayList<>(List.of(pet));
        Pet petWithVisits = pet(6, "Pip");
        Visit visit = visit(LocalDate.of(2024, 1, 1), "checkup");
        List<Visit> visits = new ArrayList<>(List.of(visit));
        Vet vet = new Vet();
        Specialty specialty = specialty("surgery");
        List<Specialty> specialties = new ArrayList<>(List.of(specialty));

        // Act
        owner.setPets(pets);
        petWithVisits.setVisits(visits);
        vet.setSpecialties(specialties);
        pets.clear();
        visits.clear();
        specialties.clear();

        // Assert
        assertEquals(List.of(pet), owner.getPets());
        assertEquals(List.of(visit), petWithVisits.getVisits());
        assertEquals(List.of(specialty), vet.getSpecialties());
    }

    @Test
    void shouldInitializeUserRolesOnFirstRoleAddition() {
        // Arrange
        User user = new User();

        // Act
        user.addRole("VET_ADMIN");
        user.addRole("OWNER");

        // Assert
        assertEquals(Set.of("VET_ADMIN", "OWNER"),
            user.getRoles().stream().map(Role::getName).collect(Collectors.toSet()));
    }

    private Pet pet(Integer id, String name) {
        Pet pet = new Pet();
        pet.setId(id);
        pet.setName(name);
        return pet;
    }

    private Visit visit(LocalDate date, String description) {
        Visit visit = new Visit();
        visit.setDate(date);
        visit.setDescription(description);
        return visit;
    }

    private Specialty specialty(String name) {
        Specialty specialty = new Specialty();
        specialty.setName(name);
        return specialty;
    }
}
