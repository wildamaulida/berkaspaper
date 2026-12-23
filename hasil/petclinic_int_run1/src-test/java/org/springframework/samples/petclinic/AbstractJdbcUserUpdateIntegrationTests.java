package org.springframework.samples.petclinic;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.samples.petclinic.model.Role;
import org.springframework.samples.petclinic.model.User;
import org.springframework.samples.petclinic.repository.UserRepository;
import org.springframework.samples.petclinic.service.UserService;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

abstract class AbstractJdbcUserUpdateIntegrationTests {

    @Autowired
    private UserService userService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private UserRepository userRepository;

    @Test
    void shouldUpdateExistingUserAndReplaceItsRoles() {
        jdbcTemplate.update("DELETE FROM roles WHERE username = ?", "jdbc-update");
        jdbcTemplate.update("DELETE FROM users WHERE username = ?", "jdbc-update");

        User user = new User();
        user.setUsername("jdbc-update");
        user.setPassword("original");
        user.setEnabled(true);
        user.addRole("TEST");
        userService.saveUser(user);

        User update = new User();
        update.setUsername(user.getUsername());
        update.setPassword("updated");
        update.setEnabled(true);
        update.addRole("OTHER");
        userService.saveUser(update);

        assertThat(jdbcTemplate.queryForObject(
            "SELECT password FROM users WHERE username = ?", String.class, user.getUsername()))
            .isEqualTo("updated");
        assertThat(jdbcTemplate.queryForList(
            "SELECT role FROM roles WHERE username = ?", String.class, user.getUsername()))
            .containsExactly("ROLE_OTHER");
    }

    @Test
    void shouldSkipNullRoleNamesWhenSavingThroughJdbcRepository() {
        User user = new User();
        user.setUsername("jdbc-null-role");
        user.setPassword("test-password");
        user.setEnabled(true);
        user.setRoles(Set.of(new Role()));

        userRepository.save(user);

        assertThat(jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM users WHERE username = ?", Integer.class, user.getUsername()))
            .isEqualTo(1);
        assertThat(jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM roles WHERE username = ?", Integer.class, user.getUsername()))
            .isZero();
    }
}
