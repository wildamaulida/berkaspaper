package org.springframework.samples.petclinic.repository.springdatajpa;

import jakarta.persistence.EntityManager;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.model.Vet;
import org.springframework.samples.petclinic.repository.jpa.JpaTestData;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest(properties = "spring.sql.init.mode=never")
@ActiveProfiles("spring-data-jpa")
class SpringDataSpecialtyRepositoryImplTest {

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private SpringDataSpecialtyRepository repository;

    @Test
    void shouldDeleteManagedSpecialtyWithoutAssociation() {
        // Arrange
        Specialty specialty = JpaTestData.specialty(this.entityManager, "surgery");
        this.entityManager.flush();
        Integer specialtyId = specialty.getId();

        // Act
        this.repository.delete(specialty);
        this.entityManager.flush();
        this.entityManager.clear();

        // Assert
        assertEquals(0L, count("specialties", specialtyId));
    }

    @Test
    void shouldDeleteDetachedSpecialtyWithoutAssociation() {
        // Arrange
        Specialty specialty = JpaTestData.specialty(this.entityManager, "surgery");
        this.entityManager.flush();
        Integer specialtyId = specialty.getId();
        this.entityManager.clear();

        // Act
        this.repository.delete(specialty);
        this.entityManager.flush();
        this.entityManager.clear();

        // Assert
        assertEquals(0L, count("specialties", specialtyId));
    }

    @Test
    @Tag("suspected-bug")
    void shouldDeleteSpecialtyLinkedToVet() {
        // Arrange
        Specialty specialty = JpaTestData.specialty(this.entityManager, "surgery");
        Vet vet = JpaTestData.vet(this.entityManager, "Grace", "Hopper", specialty);
        this.entityManager.flush();
        Integer specialtyId = specialty.getId();
        Integer vetId = vet.getId();

        // Act
        this.repository.delete(specialty);
        this.entityManager.flush();
        this.entityManager.clear();

        // Assert
        assertEquals(0L, count("specialties", specialtyId));
        assertEquals(0L, ((Number) this.entityManager.createNativeQuery(
            "SELECT COUNT(*) FROM vet_specialties WHERE vet_id = " + vetId).getSingleResult()).longValue());
    }

    private long count(String table, int id) {
        return ((Number) this.entityManager.createNativeQuery(
            "SELECT COUNT(*) FROM " + table + " WHERE id = " + id).getSingleResult()).longValue();
    }
}
