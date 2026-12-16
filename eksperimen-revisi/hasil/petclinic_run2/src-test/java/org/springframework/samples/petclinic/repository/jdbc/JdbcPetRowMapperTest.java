package org.springframework.samples.petclinic.repository.jdbc;

import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class JdbcPetRowMapperTest {

    @Test
    void shouldMapJdbcColumnsToPetFields() {
        // Arrange
        DataSource dataSource = JdbcTestDatabase.create("jdbc_pet_row_mapper_test");
        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

        // Act
        JdbcPet pet = jdbcTemplate.queryForObject(
            "SELECT id AS pets_id, name, birth_date, type_id, owner_id FROM pets WHERE id = 1",
            new JdbcPetRowMapper());

        // Assert
        assertEquals(1, pet.getId());
        assertEquals("Leo", pet.getName());
        assertEquals(LocalDate.of(2010, 9, 7), pet.getBirthDate());
        assertEquals(1, pet.getTypeId());
        assertEquals(1, pet.getOwnerId());
    }
}
