package org.springframework.samples.petclinic.repository.jdbc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.samples.petclinic.model.User;

import static org.junit.jupiter.api.Assertions.assertEquals;

class JdbcUserRepositoryImplTest {

    private JdbcTemplate jdbcTemplate;
    private JdbcUserRepositoryImpl repository;

    @BeforeEach
    void setUp() {
        var dataSource = JdbcTestDatabase.create("jdbc_user_repository_test");
        this.jdbcTemplate = new JdbcTemplate(dataSource);
        this.repository = new JdbcUserRepositoryImpl(dataSource);
    }

    @Test
    void shouldInsertUserAndItsRole() {
        // Arrange
        User user = new User();
        user.setUsername("spike-user");
        user.setPassword("encoded-password");
        user.setEnabled(true);
        user.addRole("ROLE_OWNER_ADMIN");

        // Act
        this.repository.save(user);

        // Assert
        assertEquals(1, this.jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM users WHERE username = ?", Integer.class, "spike-user"));
        assertEquals(1, this.jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM roles WHERE username = ? AND role = ?", Integer.class,
            "spike-user", "ROLE_OWNER_ADMIN"));
    }

    @Test
    void shouldUpdateExistingUserAndReplaceItsRoles() {
        // Arrange
        User user = new User();
        user.setUsername("admin");
        user.setPassword("new-encoded-password");
        user.setEnabled(false);
        user.addRole("ROLE_NEW_ADMIN");

        // Act
        this.repository.save(user);

        // Assert
        assertEquals("new-encoded-password", this.jdbcTemplate.queryForObject(
            "SELECT password FROM users WHERE username = ?", String.class, "admin"));
        assertEquals(false, this.jdbcTemplate.queryForObject(
            "SELECT enabled FROM users WHERE username = ?", Boolean.class, "admin"));
        assertEquals(1, this.jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM roles WHERE username = ? AND role = ?", Integer.class,
            "admin", "ROLE_NEW_ADMIN"));
        assertEquals(0, this.jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM roles WHERE username = ? AND role = ?", Integer.class,
            "admin", "ROLE_OWNER_ADMIN"));
    }
}
