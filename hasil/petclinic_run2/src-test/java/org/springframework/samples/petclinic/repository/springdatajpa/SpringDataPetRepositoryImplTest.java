package org.springframework.samples.petclinic.repository.springdatajpa;

import jakarta.persistence.EntityManager;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest(properties = "spring.sql.init.mode=never")
@ActiveProfiles("spring-data-jpa")
class SpringDataPetRepositoryImplTest {

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private SpringDataPetRepository repository;

    @Test
    @Tag("suspected-bug")
    void shouldDeletePetAndItsVisitsThroughRepository() {
        // Arrange
        Owner owner = new Owner();
        owner.setFirstName("Ada");
        owner.setLastName("Lovelace");
        owner.setAddress("1 Test Street");
        owner.setCity("Test City");
        owner.setTelephone("1234567890");
        this.entityManager.persist(owner);
        PetType type = new PetType();
        type.setName("cat");
        this.entityManager.persist(type);
        Pet pet = new Pet();
        pet.setName("Milo");
        pet.setBirthDate(LocalDate.of(2020, 1, 2));
        pet.setOwner(owner);
        pet.setType(type);
        this.entityManager.persist(pet);
        Visit visit = new Visit();
        visit.setDate(LocalDate.of(2021, 3, 4));
        visit.setDescription("checkup");
        visit.setPet(pet);
        this.entityManager.persist(visit);
        this.entityManager.flush();
        Integer petId = pet.getId();
        Integer visitId = visit.getId();

        // Act
        this.repository.delete(pet);
        this.entityManager.flush();
        this.entityManager.clear();

        // Assert
        assertEquals(0L, ((Number) this.entityManager.createNativeQuery(
            "SELECT COUNT(*) FROM pets WHERE id = " + petId).getSingleResult()).longValue());
        assertEquals(0L, ((Number) this.entityManager.createNativeQuery(
            "SELECT COUNT(*) FROM visits WHERE id = " + visitId).getSingleResult()).longValue());
    }

    @Test
    void shouldDeleteDetachedPetAndItsVisitsThroughRepository() {
        // Arrange
        Owner owner = new Owner();
        owner.setFirstName("Ada");
        owner.setLastName("Lovelace");
        owner.setAddress("1 Test Street");
        owner.setCity("Test City");
        owner.setTelephone("1234567890");
        this.entityManager.persist(owner);
        PetType type = new PetType();
        type.setName("cat");
        this.entityManager.persist(type);
        Pet pet = new Pet();
        pet.setName("Milo");
        pet.setBirthDate(LocalDate.of(2020, 1, 2));
        pet.setOwner(owner);
        pet.setType(type);
        this.entityManager.persist(pet);
        Visit visit = new Visit();
        visit.setDate(LocalDate.of(2021, 3, 4));
        visit.setDescription("checkup");
        visit.setPet(pet);
        this.entityManager.persist(visit);
        this.entityManager.flush();
        Integer petId = pet.getId();
        Integer visitId = visit.getId();
        this.entityManager.clear();

        // Act
        this.repository.delete(pet);
        this.entityManager.flush();
        this.entityManager.clear();

        // Assert
        assertEquals(0L, ((Number) this.entityManager.createNativeQuery(
            "SELECT COUNT(*) FROM pets WHERE id = " + petId).getSingleResult()).longValue());
        assertEquals(0L, ((Number) this.entityManager.createNativeQuery(
            "SELECT COUNT(*) FROM visits WHERE id = " + visitId).getSingleResult()).longValue());
    }
}
