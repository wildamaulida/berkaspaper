package org.springframework.samples.petclinic.repository.jdbc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.orm.ObjectRetrievalFailureException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.samples.petclinic.model.Owner;

import javax.sql.DataSource;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class JdbcOwnerRepositoryImplTest {

    private JdbcTemplate jdbcTemplate;
    private JdbcOwnerRepositoryImpl repository;

    @BeforeEach
    void setUp() {
        DataSource dataSource = JdbcTestDatabase.create("jdbc_owner_repository_test");
        this.jdbcTemplate = new JdbcTemplate(dataSource);
        this.repository = new JdbcOwnerRepositoryImpl(dataSource);
    }

    @Test
    void shouldSearchOwnersByLastNameAndPageResults() {
        // Arrange
        var pageable = PageRequest.of(0, 1);

        // Act
        Page<Owner> page = this.repository.findByLastName("Dav", pageable);
        var noMatches = this.repository.findByLastName("Missing");

        // Assert
        assertEquals(1, page.getContent().size());
        assertEquals(2, page.getTotalElements());
        assertTrue(noMatches.isEmpty());
    }

    @Test
    void shouldFindAllOwnersWithTheirPetsAndVisits() {
        // Arrange
        int expectedOwnerCount = this.jdbcTemplate.queryForObject("SELECT COUNT(*) FROM owners", Integer.class);

        // Act
        var owners = this.repository.findAll();
        Owner ownerWithPets = owners.stream()
            .filter(candidate -> candidate.getId() == 6)
            .findFirst()
            .orElseThrow();

        // Assert
        assertEquals(expectedOwnerCount, owners.size());
        assertEquals("Coleman", ownerWithPets.getLastName());
        assertEquals(2, ownerWithPets.getPets().size());
        assertEquals(2, ownerWithPets.getPets().get(0).getVisits().size());
    }

    @Test
    void shouldFindAllOwnersWithPaginationMetadata() {
        // Arrange
        var pageable = PageRequest.of(0, 3);

        // Act
        Page<Owner> page = this.repository.findAll(pageable);

        // Assert
        assertEquals(3, page.getContent().size());
        assertEquals(10, page.getTotalElements());
        assertEquals(4, page.getTotalPages());
    }

    @Test
    void shouldLoadOwnerWithPetsAndVisits() {
        // Arrange and Act
        Owner owner = this.repository.findById(6);

        // Assert
        assertEquals("Coleman", owner.getLastName());
        assertEquals(2, owner.getPets().size());
        assertEquals(2, owner.getPets().get(0).getVisits().size());
        assertNotNull(owner.getPets().get(0).getType());
    }

    @Test
    void shouldSaveNewAndExistingOwner() {
        // Arrange
        Owner owner = new Owner();
        owner.setFirstName("Ada");
        owner.setLastName("Lovelace");
        owner.setAddress("1 Analytical Engine Way");
        owner.setCity("London");
        owner.setTelephone("1234567890");

        // Act
        this.repository.save(owner);
        owner.setCity("Oxford");
        this.repository.save(owner);

        // Assert
        assertEquals("Oxford", this.jdbcTemplate.queryForObject(
            "SELECT city FROM owners WHERE id = ?", String.class, owner.getId()));
    }

    @Test
    void shouldDeleteOwnerAndDependentPetsAndVisits() {
        // Arrange
        Owner owner = this.repository.findById(6);

        // Act
        this.repository.delete(owner);

        // Assert
        assertEquals(0, this.jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM owners WHERE id = ?", Integer.class, 6));
        assertEquals(0, this.jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM pets WHERE owner_id = ?", Integer.class, 6));
        assertEquals(0, this.jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM visits WHERE pet_id IN (7, 8)", Integer.class));
    }

    @Test
    void shouldThrowRetrievalFailureWhenOwnerDoesNotExist() {
        // Act and Assert
        assertThrows(ObjectRetrievalFailureException.class, () -> this.repository.findById(-1));
    }
}
