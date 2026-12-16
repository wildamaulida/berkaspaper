package org.springframework.samples.petclinic.repository.jpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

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
import static org.junit.jupiter.api.Assertions.assertThrows;

@DataJpaTest(properties = "spring.sql.init.mode=never")
@ActiveProfiles("jpa")
@Import(JpaRepositoryTestConfiguration.class)
class JpaPetTypeRepositoryImplTest {

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private JpaPetTypeRepositoryImpl repository;

    @Test
    void shouldFindPetTypeByIdNameAndAll() {
        // Arrange
        PetType type = JpaTestData.petType(this.entityManager, "cat");
        this.entityManager.flush();

        // Act
        PetType byId = this.repository.findById(type.getId());
        PetType byName = this.repository.findByName("cat");
        var all = this.repository.findAll();

        // Assert
        assertEquals(type.getId(), byId.getId());
        assertEquals(type.getId(), byName.getId());
        assertEquals(1, all.size());
        assertNull(this.repository.findById(-1));
        assertThrows(NoResultException.class, () -> this.repository.findByName("missing"));
    }

    @Test
    void shouldPersistAndMergePetType() {
        // Arrange
        PetType type = new PetType();
        type.setName("cat");

        // Act
        this.repository.save(type);
        this.entityManager.flush();
        type.setName("dog");
        this.repository.save(type);
        this.entityManager.flush();

        // Assert
        assertEquals("dog", this.entityManager.find(PetType.class, type.getId()).getName());
    }

    @Test
    void shouldDeletePetTypeWithItsPetsAndVisits() {
        // Arrange
        Owner owner = JpaTestData.owner(this.entityManager, "Ada", "Lovelace");
        PetType type = JpaTestData.petType(this.entityManager, "cat");
        Pet pet = JpaTestData.pet(this.entityManager, owner, type, "Milo");
        Visit visit = JpaTestData.visit(this.entityManager, pet, "checkup");
        this.entityManager.flush();
        Integer typeId = type.getId();
        Integer petId = pet.getId();
        Integer visitId = visit.getId();

        // Act
        this.repository.delete(type);
        this.entityManager.flush();
        this.entityManager.clear();

        // Assert
        assertNull(this.entityManager.find(PetType.class, typeId));
        assertNull(this.entityManager.find(Pet.class, petId));
        assertNull(this.entityManager.find(Visit.class, visitId));
    }

    @Test
    void shouldDeleteDetachedPetType() {
        // Arrange
        PetType type = JpaTestData.petType(this.entityManager, "cat");
        this.entityManager.flush();
        Integer typeId = type.getId();
        this.entityManager.clear();
        PetType detachedType = new PetType();
        detachedType.setId(typeId);

        // Act
        this.repository.delete(detachedType);
        this.entityManager.flush();
        this.entityManager.clear();

        // Assert
        assertNull(this.entityManager.find(PetType.class, typeId));
    }
}
