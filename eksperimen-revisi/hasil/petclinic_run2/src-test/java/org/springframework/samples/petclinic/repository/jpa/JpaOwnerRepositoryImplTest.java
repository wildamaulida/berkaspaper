package org.springframework.samples.petclinic.repository.jpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest(properties = "spring.sql.init.mode=never")
@ActiveProfiles("jpa")
@Import(JpaRepositoryTestConfiguration.class)
class JpaOwnerRepositoryImplTest {

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private JpaOwnerRepositoryImpl repository;

    @Test
    void shouldSearchAndPageOwnersByLastName() {
        // Arrange
        JpaTestData.owner(this.entityManager, "Ada", "Davis");
        JpaTestData.owner(this.entityManager, "Grace", "Davidson");
        JpaTestData.owner(this.entityManager, "Linus", "Torvalds");
        this.entityManager.flush();

        // Act
        Page<Owner> page = this.repository.findByLastName("Dav", PageRequest.of(1, 1));
        var matches = this.repository.findByLastName("Dav");
        var all = this.repository.findAll();
        Page<Owner> allPage = this.repository.findAll(PageRequest.of(0, 2));
        var absent = this.repository.findByLastName("Missing", PageRequest.of(0, 10));

        // Assert
        assertEquals(1, page.getContent().size());
        assertEquals(2, page.getTotalElements());
        assertEquals(2, matches.size());
        assertEquals(3, all.size());
        assertEquals(3, allPage.getTotalElements());
        assertTrue(absent.isEmpty());
        assertThrows(NoResultException.class, () -> this.repository.findById(-1));
    }

    @Test
    void shouldPersistAndMergeOwner() {
        // Arrange
        Owner owner = new Owner();
        owner.setFirstName("Ada");
        owner.setLastName("Lovelace");
        owner.setAddress("1 Test Street");
        owner.setCity("London");
        owner.setTelephone("1234567890");

        // Act
        this.repository.save(owner);
        this.entityManager.flush();
        owner.setCity("Oxford");
        this.repository.save(owner);
        this.entityManager.flush();
        this.entityManager.clear();

        // Assert
        assertEquals("Oxford", this.entityManager.find(Owner.class, owner.getId()).getCity());
    }

    @Test
    void shouldFindOwnerByIdWithItsPets() {
        // Arrange
        Owner owner = JpaTestData.owner(this.entityManager, "Ada", "Lovelace");
        var type = JpaTestData.petType(this.entityManager, "cat");
        JpaTestData.pet(this.entityManager, owner, type, "Milo");
        this.entityManager.flush();

        // Act
        Owner found = this.repository.findById(owner.getId());

        // Assert
        assertEquals("Lovelace", found.getLastName());
        assertEquals("Milo", found.getPets().get(0).getName());
    }

    @Test
    void shouldDeleteManagedOwnerAndItsPets() {
        // Arrange
        Owner owner = JpaTestData.owner(this.entityManager, "Ada", "Lovelace");
        var petType = JpaTestData.petType(this.entityManager, "cat");
        JpaTestData.pet(this.entityManager, owner, petType, "Milo");
        this.entityManager.flush();

        // Act
        this.repository.delete(owner);
        this.entityManager.flush();

        // Assert
        assertNull(this.entityManager.find(Owner.class, owner.getId()));
        assertEquals(0, this.entityManager.createQuery("SELECT COUNT(p) FROM Pet p", Long.class).getSingleResult());
    }

    @Test
    void shouldDeleteDetachedOwner() {
        // Arrange
        Owner owner = JpaTestData.owner(this.entityManager, "Ada", "Lovelace");
        this.entityManager.flush();
        Integer ownerId = owner.getId();
        this.entityManager.clear();
        Owner detachedOwner = new Owner();
        detachedOwner.setId(ownerId);

        // Act
        this.repository.delete(detachedOwner);
        this.entityManager.flush();
        this.entityManager.clear();

        // Assert
        assertNull(this.entityManager.find(Owner.class, ownerId));
    }
}
