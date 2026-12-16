package org.springframework.samples.petclinic.repository.jdbc;

import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class JdbcPetVisitExtractorTest {

    @Test
    void shouldGroupVisitRowsUnderPetsAndSupportPetsWithoutVisits() {
        // Arrange
        DataSource dataSource = JdbcTestDatabase.create("jdbc_pet_visit_extractor_test");
        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

        // Act
        List<JdbcPet> pets = jdbcTemplate.query(
            "SELECT pets.id AS pets_id, name, birth_date, type_id, owner_id, visits.id AS visit_id, " +
                "visit_date, description, visits.pet_id AS visits_pet_id " +
                "FROM pets LEFT JOIN visits ON pets.id = visits.pet_id " +
                "WHERE pets.id IN (1, 7) ORDER BY pets.id, visits.id",
            new JdbcPetVisitExtractor());

        // Assert
        assertEquals(2, pets.size());
        assertEquals(0, pets.get(0).getVisits().size());
        assertEquals(2, pets.get(1).getVisits().size());
        assertEquals(7, pets.get(1).getId());
    }
}
