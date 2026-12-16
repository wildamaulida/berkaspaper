package org.springframework.samples.petclinic.repository.jdbc;

import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.samples.petclinic.model.Visit;

import javax.sql.DataSource;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class JdbcVisitRowMapperTest {

    @Test
    void shouldMapVisitColumnsToVisitFields() {
        // Arrange
        DataSource dataSource = JdbcTestDatabase.create("jdbc_visit_row_mapper_test");
        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

        // Act
        Visit visit = jdbcTemplate.queryForObject(
            "SELECT id AS visit_id, visit_date, description FROM visits WHERE id = 1",
            new JdbcVisitRowMapper());

        // Assert
        assertEquals(1, visit.getId());
        assertEquals(LocalDate.of(2013, 1, 1), visit.getDate());
        assertEquals("rabies shot", visit.getDescription());
    }
}
