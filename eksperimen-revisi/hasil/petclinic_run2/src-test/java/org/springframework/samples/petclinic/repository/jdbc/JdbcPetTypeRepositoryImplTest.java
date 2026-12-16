package org.springframework.samples.petclinic.repository.jdbc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.orm.ObjectRetrievalFailureException;

import javax.sql.DataSource;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class JdbcPetTypeRepositoryImplTest {

    private JdbcTemplate jdbcTemplate;
    private JdbcPetTypeRepositoryImpl repository;

    @BeforeEach
    void setUp() {
        DataSource dataSource = JdbcTestDatabase.create("jdbc_pet_type_repository_test");
        this.jdbcTemplate = new JdbcTemplate(dataSource);
        this.repository = new JdbcPetTypeRepositoryImpl(dataSource);
    }

    @Test
    void shouldFindPetTypesByIdNameAndAll() {
        // Act
        PetType byId = this.repository.findById(1);
        PetType byName = this.repository.findByName("cat");
        List<PetType> all = List.copyOf(this.repository.findAll());

        // Assert
        assertEquals("cat", byId.getName());
        assertEquals(byId.getId(), byName.getId());
        assertEquals(6, all.size());
        assertThrows(ObjectRetrievalFailureException.class, () -> this.repository.findById(-1));
        assertThrows(ObjectRetrievalFailureException.class, () -> this.repository.findByName("missing"));
    }

    @Test
    void shouldInsertAndUpdatePetType() {
        // Arrange
        PetType type = new PetType();
        type.setName("ferret");

        // Act
        this.repository.save(type);
        type.setName("rabbit");
        this.repository.save(type);

        // Assert
        assertEquals("rabbit", this.jdbcTemplate.queryForObject(
            "SELECT name FROM types WHERE id = ?", String.class, type.getId()));
    }

    @Test
    void shouldDeleteTypeAndItsPetsAndVisits() {
        // Arrange
        PetType type = this.repository.findById(1);

        // Act
        this.repository.delete(type);

        // Assert
        assertEquals(0, this.jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM types WHERE id = 1", Integer.class));
        assertEquals(0, this.jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM pets WHERE type_id = 1", Integer.class));
        assertEquals(0, this.jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM visits WHERE pet_id IN (7, 8)", Integer.class));
    }
}
