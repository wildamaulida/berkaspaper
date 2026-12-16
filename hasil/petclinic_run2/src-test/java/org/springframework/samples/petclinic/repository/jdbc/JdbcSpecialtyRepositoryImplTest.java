package org.springframework.samples.petclinic.repository.jdbc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.orm.ObjectRetrievalFailureException;

import javax.sql.DataSource;
import java.util.Collection;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class JdbcSpecialtyRepositoryImplTest {

    private JdbcTemplate jdbcTemplate;
    private JdbcSpecialtyRepositoryImpl repository;

    @BeforeEach
    void setUp() {
        DataSource dataSource = JdbcTestDatabase.create("jdbc_specialty_repository_test");
        this.jdbcTemplate = new JdbcTemplate(dataSource);
        this.repository = new JdbcSpecialtyRepositoryImpl(dataSource);
    }

    @Test
    void shouldFindSpecialtiesByIdNamesAndAll() {
        // Act
        Specialty specialty = this.repository.findById(1);
        var matched = this.repository.findSpecialtiesByNameIn(Set.of("radiology", "dentistry"));
        Collection<Specialty> all = this.repository.findAll();
        var absent = this.repository.findSpecialtiesByNameIn(Set.of("missing"));

        // Assert
        assertEquals("radiology", specialty.getName());
        assertEquals(2, matched.size());
        assertEquals(3, all.size());
        assertEquals(0, absent.size());
        assertThrows(ObjectRetrievalFailureException.class, () -> this.repository.findById(-1));
    }

    @Test
    void shouldInsertAndUpdateSpecialty() {
        // Arrange
        Specialty specialty = new Specialty();
        specialty.setName("ophthalmology");

        // Act
        this.repository.save(specialty);
        specialty.setName("neurology");
        this.repository.save(specialty);

        // Assert
        assertEquals("neurology", this.jdbcTemplate.queryForObject(
            "SELECT name FROM specialties WHERE id = ?", String.class, specialty.getId()));
    }

    @Test
    void shouldDeleteSpecialtyAndItsVetLink() {
        // Arrange
        Specialty specialty = this.repository.findById(1);

        // Act
        this.repository.delete(specialty);

        // Assert
        assertEquals(0, this.jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM vet_specialties WHERE specialty_id = 1", Integer.class));
        assertEquals(0, this.jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM specialties WHERE id = 1", Integer.class));
    }
}
