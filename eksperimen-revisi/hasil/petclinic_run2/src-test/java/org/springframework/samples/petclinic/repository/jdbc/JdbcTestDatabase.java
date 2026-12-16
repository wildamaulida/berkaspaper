package org.springframework.samples.petclinic.repository.jdbc;

import javax.sql.DataSource;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;

final class JdbcTestDatabase {

    private JdbcTestDatabase() {
    }

    static DataSource create(String databaseName) {
        DriverManagerDataSource dataSource = new DriverManagerDataSource(
            "jdbc:h2:mem:" + databaseName + ";DB_CLOSE_DELAY=-1", "sa", "");
        new JdbcTemplate(dataSource).execute("DROP ALL OBJECTS");
        new ResourceDatabasePopulator(
            new ClassPathResource("db/h2/schema.sql"),
            new ClassPathResource("db/h2/data.sql"))
            .execute(dataSource);
        return dataSource;
    }
}
