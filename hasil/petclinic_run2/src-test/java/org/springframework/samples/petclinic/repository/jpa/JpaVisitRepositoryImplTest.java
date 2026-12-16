package org.springframework.samples.petclinic.repository.jpa;

import jakarta.persistence.EntityManager;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

@DataJpaTest(properties = "spring.sql.init.mode=never")
@ActiveProfiles("jpa")
@Import(JpaRepositoryTestConfiguration.class)
class JpaVisitRepositoryImplTest {

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private JpaVisitRepositoryImpl repository;

    @Test
    void shouldFindVisitsByPetAndById() {
        // Arrange
        Owner owner = JpaTestData.owner(this.entityManager, "Ada", "Lovelace");
        PetType type = JpaTestData.petType(this.entityManager, "cat");
        Pet pet = JpaTestData.pet(this.entityManager, owner, type, "Milo");
        Visit visit = JpaTestData.visit(this.entityManager, pet, "checkup");
        this.entityManager.flush();

        // Act
        var visits = this.repository.findByPetId(pet.getId());
        Visit found = this.repository.findById(visit.getId());
        var all = this.repository.findAll();

        // Assert
        assertEquals(1, visits.size());
        assertEquals("checkup", found.getDescription());
        assertEquals(1, all.size());
        assertNull(this.repository.findById(-1));
    }

    @Test
    void shouldPersistMergeAndDeleteVisit() {
        // Arrange
        Owner owner = JpaTestData.owner(this.entityManager, "Ada", "Lovelace");
        PetType type = JpaTestData.petType(this.entityManager, "cat");
        Pet pet = JpaTestData.pet(this.entityManager, owner, type, "Milo");
        Visit visit = new Visit();
        visit.setDate(LocalDate.of(2022, 5, 6));
        visit.setDescription("first visit");
        visit.setPet(pet);

        // Act
        this.repository.save(visit);
        this.entityManager.flush();
        visit.setDescription("updated visit");
        this.repository.save(visit);
        this.entityManager.flush();
        Integer visitId = visit.getId();
        this.repository.delete(visit);
        this.entityManager.flush();

        // Assert
        assertEquals(0L, ((Number) this.entityManager.createNativeQuery(
            "SELECT COUNT(*) FROM visits WHERE id = " + visitId).getSingleResult()).longValue());
    }

    @Test
    @Tag("suspected-bug")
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
        assertEquals(0L, ((Number) this.entityManager.createNativeQuery(
            "SELECT COUNT(*) FROM visits WHERE id = " + visitId).getSingleResult()).longValue());
    }
}
