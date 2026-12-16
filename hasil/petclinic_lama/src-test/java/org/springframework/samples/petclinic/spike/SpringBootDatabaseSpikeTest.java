package org.springframework.samples.petclinic.spike;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(properties = {
    "spring.jpa.hibernate.ddl-auto=none",
    "spring.sql.init.mode=never"
})
class SpringBootDatabaseSpikeTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void shouldLoadApplicationAndInMemoryDatabase() {
        Integer dualRowCount = jdbcTemplate.queryForObject("select 1", Integer.class);

        assertThat(dualRowCount).isEqualTo(1);
    }
}
