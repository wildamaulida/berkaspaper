package org.springframework.samples.petclinic.repository.jpa;

import jakarta.persistence.EntityManager;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.model.Vet;
import org.springframework.test.context.ActiveProfiles;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

@DataJpaTest(properties = "spring.sql.init.mode=never")
@ActiveProfiles("jpa")
@Import(JpaRepositoryTestConfiguration.class)
class JpaSpecialtyRepositoryImplTest {

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private JpaSpecialtyRepositoryImpl repository;

    @Test
    void shouldFindSpecialtiesByIdNamesAndAll() {
        // Arrange
        Specialty surgery = JpaTestData.specialty(this.entityManager, "surgery");
        JpaTestData.specialty(this.entityManager, "dentistry");
        this.entityManager.flush();

        // Act
        Specialty byId = this.repository.findById(surgery.getId());
        var matched = this.repository.findSpecialtiesByNameIn(Set.of("surgery", "dentistry"));
        var absent = this.repository.findSpecialtiesByNameIn(Set.of("missing"));
        var all = this.repository.findAll();

        // Assert
        assertEquals("surgery", byId.getName());
        assertEquals(2, matched.size());
        assertEquals(0, absent.size());
        assertEquals(2, all.size());
        assertNull(this.repository.findById(-1));
    }

    @Test
    void shouldPersistAndMergeSpecialty() {
        // Arrange
        Specialty specialty = new Specialty();
        specialty.setName("surgery");

        // Act
        this.repository.save(specialty);
        this.entityManager.flush();
        specialty.setName("dentistry");
        this.repository.save(specialty);
        this.entityManager.flush();

        // Assert
        assertEquals("dentistry", this.entityManager.find(Specialty.class, specialty.getId()).getName());
    }

    @Test
    @Tag("suspected-bug")
    void shouldDeleteSpecialtyAndVetAssociation() {
        // Arrange
        Specialty specialty = JpaTestData.specialty(this.entityManager, "surgery");
        Vet vet = JpaTestData.vet(this.entityManager, "Grace", "Hopper", specialty);
        this.entityManager.flush();
        Integer specialtyId = specialty.getId();
        Integer vetId = vet.getId();

        // Act
        this.repository.delete(specialty);
        this.entityManager.flush();

        // Assert
        assertNull(this.entityManager.find(Specialty.class, specialtyId));
        assertEquals(0, this.entityManager.createNativeQuery(
            "SELECT COUNT(*) FROM vet_specialties WHERE vet_id = " + vetId).getSingleResult());
    }

    @Test
    void shouldDeleteDetachedSpecialtyWithoutAssociations() {
        // Arrange
        Specialty specialty = JpaTestData.specialty(this.entityManager, "surgery");
        this.entityManager.flush();
        Integer specialtyId = specialty.getId();
        this.entityManager.clear();
        Specialty detachedSpecialty = new Specialty();
        detachedSpecialty.setId(specialtyId);

        // Act
        this.repository.delete(detachedSpecialty);
        this.entityManager.flush();
        this.entityManager.clear();

        // Assert
        assertNull(this.entityManager.find(Specialty.class, specialtyId));
    }

    @Test
    void shouldDeleteManagedSpecialtyWithoutAssociations() {
        // Arrange
        Specialty specialty = JpaTestData.specialty(this.entityManager, "surgery");
        this.entityManager.flush();
        Integer specialtyId = specialty.getId();

        // Act
        this.repository.delete(specialty);
        this.entityManager.flush();
        this.entityManager.clear();

        // Assert
        assertNull(this.entityManager.find(Specialty.class, specialtyId));
    }
}
