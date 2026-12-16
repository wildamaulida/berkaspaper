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
class SpringDataVisitRepositoryImplTest {

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private SpringDataVisitRepository repository;

    @Test
    void shouldDeleteDetachedVisit() {
        // Arrange
        Owner owner = JpaTestData.owner(this.entityManager, "Ada", "Lovelace");
        PetType type = JpaTestData.petType(this.entityManager, "cat");
        Pet pet = JpaTestData.pet(this.entityManager, owner, type, "Milo");
        Visit visit = JpaTestData.visit(this.entityManager, pet, "checkup");
        this.entityManager.flush();
        Integer visitId = visit.getId();
        this.entityManager.clear();

        // Act
        this.repository.delete(visit);
        this.entityManager.flush();
        this.entityManager.clear();

        // Assert
        assertEquals(0L, count(visitId));
    }

    @Test
    void shouldDeleteManagedVisit() {
        // Arrange
        Owner owner = JpaTestData.owner(this.entityManager, "Ada", "Lovelace");
        PetType type = JpaTestData.petType(this.entityManager, "cat");
        Pet pet = JpaTestData.pet(this.entityManager, owner, type, "Milo");
        Visit visit = JpaTestData.visit(this.entityManager, pet, "checkup");
        this.entityManager.flush();
        Integer visitId = visit.getId();

        // Act
        this.repository.delete(visit);
        this.entityManager.flush();
        this.entityManager.clear();

        // Assert
        assertEquals(0L, count(visitId));
    }

    private long count(int id) {
        return ((Number) this.entityManager.createNativeQuery(
            "SELECT COUNT(*) FROM visits WHERE id = " + id).getSingleResult()).longValue();
    }
}
