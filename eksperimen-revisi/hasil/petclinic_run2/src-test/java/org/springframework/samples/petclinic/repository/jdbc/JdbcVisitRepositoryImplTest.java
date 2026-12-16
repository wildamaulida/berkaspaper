package org.springframework.samples.petclinic.repository.jdbc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.orm.ObjectRetrievalFailureException;

import javax.sql.DataSource;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class JdbcVisitRepositoryImplTest {

    private JdbcTemplate jdbcTemplate;
    private JdbcVisitRepositoryImpl repository;

    @BeforeEach
    void setUp() {
        DataSource dataSource = JdbcTestDatabase.create("jdbc_visit_repository_test");
        this.jdbcTemplate = new JdbcTemplate(dataSource);
        this.repository = new JdbcVisitRepositoryImpl(dataSource);
    }

    @Test
    void shouldFindVisitsByPetAndByIdWithRelationships() {
        // Act
        var visits = this.repository.findByPetId(7);
        Visit visit = this.repository.findById(1);
        var all = this.repository.findAll();

        // Assert
        assertEquals(2, visits.size());
        assertEquals(7, visits.get(0).getPet().getId());
        assertEquals("Samantha", visit.getPet().getName());
        assertEquals("cat", visit.getPet().getType().getName());
        assertEquals("Coleman", visit.getPet().getOwner().getLastName());
        assertEquals(4, all.size());
        assertThrows(ObjectRetrievalFailureException.class, () -> this.repository.findById(-1));
    }

    @Test
    void shouldInsertAndUpdateVisit() {
        // Arrange
        Visit visit = new Visit();
        visit.setDate(LocalDate.of(2022, 4, 3));
        visit.setDescription("annual check");
        Pet pet = new Pet();
        pet.setId(1);
        pet.setType(new PetType());
        pet.getType().setId(1);
        pet.setOwner(new Owner());
        pet.getOwner().setId(1);
        visit.setPet(pet);

        // Act
        this.repository.save(visit);
        visit.setDescription("follow-up");
        this.repository.save(visit);
        Visit loadedVisit = this.repository.findById(visit.getId());

        // Assert
        assertEquals("follow-up", this.jdbcTemplate.queryForObject(
            "SELECT description FROM visits WHERE id = ?", String.class, visit.getId()));
        assertEquals(LocalDate.of(2022, 4, 3), loadedVisit.getDate());
        assertEquals("follow-up", loadedVisit.getDescription());
    }

    @Test
    void shouldDeleteVisit() {
        // Arrange
        Visit visit = this.repository.findById(1);

        // Act
        this.repository.delete(visit);

        // Assert
        assertEquals(0, this.jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM visits WHERE id = 1", Integer.class));
        assertNotNull(visit.getPet());
    }
}
