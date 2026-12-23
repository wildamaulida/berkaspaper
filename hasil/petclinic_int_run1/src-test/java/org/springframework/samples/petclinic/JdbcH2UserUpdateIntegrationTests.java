package org.springframework.samples.petclinic;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.samples.petclinic.model.User;
import org.springframework.samples.petclinic.service.UserService;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(properties = {
    "spring.profiles.active=h2,jdbc",
    "spring.datasource.url=jdbc:h2:mem:repo_jdbc_h2;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE"
})
class JdbcH2UserUpdateIntegrationTests extends AbstractJdbcUserUpdateIntegrationTests {

    @Autowired
    private UserService userService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void shouldPersistAllRolesWhenUpdatingExistingUser() {
        String username = "jdbc-multi-role";
        jdbcTemplate.update("DELETE FROM roles WHERE username = ?", username);
        jdbcTemplate.update("DELETE FROM users WHERE username = ?", username);

        User initial = new User();
        initial.setUsername(username);
        initial.setPassword("original");
        initial.setEnabled(true);
        initial.addRole("FIRST");
        userService.saveUser(initial);

        User update = new User();
        update.setUsername(initial.getUsername());
        update.setPassword("updated");
        update.setEnabled(true);
        update.addRole("SECOND");
        update.addRole("THIRD");
        userService.saveUser(update);

        assertThat(jdbcTemplate.queryForList(
            "SELECT role FROM roles WHERE username = ? ORDER BY role",
            String.class,
            username))
            .containsExactly("ROLE_SECOND", "ROLE_THIRD");
    }
}
