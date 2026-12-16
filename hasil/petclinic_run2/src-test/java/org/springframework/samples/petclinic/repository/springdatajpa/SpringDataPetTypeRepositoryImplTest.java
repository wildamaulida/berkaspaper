package org.springframework.samples.petclinic.repository.springdatajpa;

import jakarta.persistence.EntityManager;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.samples.petclinic.repository.jpa.JpaTestData;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest(properties = "spring.sql.init.mode=never")
@ActiveProfiles("spring-data-jpa")
class SpringDataPetTypeRepositoryImplTest {

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private SpringDataPetTypeRepository repository;

    @Test
    void shouldDeletePetTypeWithDependentPetsAndVisits() {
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
        assertEquals(0L, count("types", typeId));
        assertEquals(0L, count("pets", petId));
        assertEquals(0L, count("visits", visitId));
    }

    @Test
    void shouldDeleteDetachedPetTypeWithoutPets() {
        // Arrange
        PetType type = JpaTestData.petType(this.entityManager, "cat");
        this.entityManager.flush();
        Integer typeId = type.getId();
        this.entityManager.clear();

        // Act
        this.repository.delete(type);
        this.entityManager.flush();
        this.entityManager.clear();

        // Assert
        assertEquals(0L, count("types", typeId));
    }

    private long count(String table, int id) {
        return ((Number) this.entityManager.createNativeQuery(
            "SELECT COUNT(*) FROM " + table + " WHERE id = " + id).getSingleResult()).longValue();
    }
}
