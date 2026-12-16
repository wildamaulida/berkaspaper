package org.springframework.samples.petclinic.repository.jpa;

import jakarta.persistence.EntityManager;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.model.Vet;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

@DataJpaTest(properties = "spring.sql.init.mode=never")
@ActiveProfiles("jpa")
@Import(JpaRepositoryTestConfiguration.class)
class JpaVetRepositoryImplTest {

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private JpaVetRepositoryImpl repository;

    @Test
    void shouldFindVetByIdAndFindAll() {
        // Arrange
        Specialty specialty = JpaTestData.specialty(this.entityManager, "surgery");
        Vet vet = JpaTestData.vet(this.entityManager, "Grace", "Hopper", specialty);
        this.entityManager.flush();

        // Act
        Vet found = this.repository.findById(vet.getId());
        var all = this.repository.findAll();

        // Assert
        assertEquals("Hopper", found.getLastName());
        assertEquals(1, found.getSpecialties().size());
        assertEquals(1, all.size());
        assertNull(this.repository.findById(-1));
    }

    @Test
    void shouldPersistMergeAndDeleteVet() {
        // Arrange
        Vet vet = new Vet();
        vet.setFirstName("Grace");
        vet.setLastName("Hopper");

        // Act
        this.repository.save(vet);
        this.entityManager.flush();
        vet.setLastName("Murray");
        this.repository.save(vet);
        this.entityManager.flush();
        Integer vetId = vet.getId();
        this.repository.delete(vet);
        this.entityManager.flush();

        // Assert
        assertNull(this.entityManager.find(Vet.class, vetId));
    }

    @Test
    void shouldDeleteDetachedVet() {
        // Arrange
        Vet vet = new Vet();
        vet.setFirstName("Grace");
        vet.setLastName("Hopper");
        this.entityManager.persist(vet);
        this.entityManager.flush();
        Integer vetId = vet.getId();
        this.entityManager.clear();
        Vet detachedVet = new Vet();
        detachedVet.setId(vetId);

        // Act
        this.repository.delete(detachedVet);
        this.entityManager.flush();
        this.entityManager.clear();

        // Assert
        assertNull(this.entityManager.find(Vet.class, vetId));
    }
}
