package org.springframework.samples.petclinic.repository.jdbc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.model.Vet;
import org.springframework.orm.ObjectRetrievalFailureException;

import javax.sql.DataSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class JdbcVetRepositoryImplTest {

    private JdbcTemplate jdbcTemplate;
    private JdbcVetRepositoryImpl repository;

    @BeforeEach
    void setUp() {
        DataSource dataSource = JdbcTestDatabase.create("jdbc_vet_repository_test");
        this.jdbcTemplate = new JdbcTemplate(dataSource);
        this.repository = new JdbcVetRepositoryImpl(dataSource, this.jdbcTemplate);
    }

    @Test
    void shouldFindVetsAndTheirSpecialties() {
        // Act
        var vets = this.repository.findAll();
        Vet vet = this.repository.findById(3);
        Vet listedVet = vets.stream()
            .filter(candidate -> candidate.getId() == 3)
            .findFirst()
            .orElseThrow();

        // Assert
        assertEquals(6, vets.size());
        assertEquals(2, listedVet.getSpecialties().size());
        assertEquals("Douglas", vet.getLastName());
        assertEquals(2, vet.getSpecialties().size());
        assertThrows(ObjectRetrievalFailureException.class, () -> this.repository.findById(-1));
    }

    @Test
    void shouldSaveVetAndReplaceSpecialties() {
        // Arrange
        Vet vet = new Vet();
        vet.setFirstName("Grace");
        vet.setLastName("Hopper");
        Specialty specialty = new Specialty();
        specialty.setId(1);
        vet.addSpecialty(specialty);

        // Act
        this.repository.save(vet);
        vet.setLastName("Murray");
        vet.clearSpecialties();
        Specialty newSpecialty = new Specialty();
        newSpecialty.setId(2);
        vet.addSpecialty(newSpecialty);
        this.repository.save(vet);

        // Assert
        assertEquals("Murray", this.jdbcTemplate.queryForObject(
            "SELECT last_name FROM vets WHERE id = ?", String.class, vet.getId()));
        assertEquals(1, this.jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM vet_specialties WHERE vet_id = ? AND specialty_id = 2",
            Integer.class, vet.getId()));
        assertEquals(0, this.jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM vet_specialties WHERE vet_id = ? AND specialty_id = 1",
            Integer.class, vet.getId()));
    }

    @Test
    void shouldDeleteVetAndAssociationRows() {
        // Arrange
        Vet vet = this.repository.findById(3);

        // Act
        this.repository.delete(vet);

        // Assert
        assertEquals(0, this.jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM vet_specialties WHERE vet_id = 3", Integer.class));
        assertEquals(0, this.jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM vets WHERE id = 3", Integer.class));
    }
}
