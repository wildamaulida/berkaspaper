package org.springframework.samples.petclinic.repository.jpa;

import jakarta.persistence.EntityManager;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

@DataJpaTest(properties = "spring.sql.init.mode=never")
@ActiveProfiles("jpa")
@Import(JpaRepositoryTestConfiguration.class)
class JpaPetRepositoryImplTest {

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private JpaPetRepositoryImpl repository;

    @Test
    void shouldFindPetTypesInNameOrderAndFindPetsById() {
        // Arrange
        Owner owner = JpaTestData.owner(this.entityManager, "Ada", "Lovelace");
        PetType dog = JpaTestData.petType(this.entityManager, "dog");
        PetType cat = JpaTestData.petType(this.entityManager, "cat");
        Pet pet = JpaTestData.pet(this.entityManager, owner, dog, "Milo");
        this.entityManager.flush();

        // Act
        var types = this.repository.findPetTypes();
        Pet found = this.repository.findById(pet.getId());

        // Assert
        assertEquals("cat", types.get(0).getName());
        assertEquals(pet.getId(), found.getId());
        assertNull(this.repository.findById(-1));
    }

    @Test
    void shouldPersistAndMergePet() {
        // Arrange
        Owner owner = JpaTestData.owner(this.entityManager, "Ada", "Lovelace");
        PetType type = JpaTestData.petType(this.entityManager, "cat");
        Pet pet = new Pet();
        pet.setName("Milo");
        pet.setBirthDate(java.time.LocalDate.of(2020, 1, 2));
        pet.setType(type);
        pet.setOwner(owner);

        // Act
        this.repository.save(pet);
        this.entityManager.flush();
        pet.setName("Tango");
        this.repository.save(pet);
        this.entityManager.flush();

        // Assert
        assertEquals("Tango", this.entityManager.find(Pet.class, pet.getId()).getName());
        assertEquals(1, this.repository.findAll().size());
    }

    @Test
    void shouldDeletePetAndItsVisits() {
        // Arrange
        Owner owner = JpaTestData.owner(this.entityManager, "Ada", "Lovelace");
        PetType type = JpaTestData.petType(this.entityManager, "cat");
        Pet pet = JpaTestData.pet(this.entityManager, owner, type, "Milo");
        Visit visit = JpaTestData.visit(this.entityManager, pet, "checkup");
        this.entityManager.flush();
        Integer petId = pet.getId();
        Integer visitId = visit.getId();

        // Act
        this.repository.delete(pet);
        this.entityManager.flush();
        this.entityManager.clear();

        // Assert
        assertNull(this.entityManager.find(Pet.class, petId));
        assertNull(this.entityManager.find(Visit.class, visitId));
    }

    @Test
    void shouldDeleteDetachedPet() {
        // Arrange
        Owner owner = JpaTestData.owner(this.entityManager, "Ada", "Lovelace");
        PetType type = JpaTestData.petType(this.entityManager, "cat");
        Pet pet = JpaTestData.pet(this.entityManager, owner, type, "Milo");
        this.entityManager.flush();
        Integer petId = pet.getId();
        this.entityManager.clear();
        Pet detachedPet = new Pet();
        detachedPet.setId(petId);

        // Act
        this.repository.delete(detachedPet);
        this.entityManager.flush();
        this.entityManager.clear();

        // Assert
        assertNull(this.entityManager.find(Pet.class, petId));
    }
}
