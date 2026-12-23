package org.springframework.samples.petclinic;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.samples.petclinic.model.User;
import org.springframework.samples.petclinic.service.UserService;

import static org.assertj.core.api.Assertions.assertThat;

@Tag("suspected-bug")
@SpringBootTest(properties = {
    "spring.profiles.active=h2,spring-data-jpa",
    "spring.datasource.url=jdbc:h2:mem:repo_springdata_user_suspected;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE"
})
class SpringDataUserUpdateSuspectedBugTests {

    @Autowired
    private UserService userService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void shouldUpdateUserWithoutDuplicatingItsExistingRole() {
        User user = new User();
        user.setUsername("role-update-user");
        user.setPassword("original");
        user.setEnabled(true);
        user.addRole("TEST");
        userService.saveUser(user);

        user.setPassword("updated");
        userService.saveUser(user);

        assertThat(jdbcTemplate.queryForObject(
            "SELECT password FROM users WHERE username = ?", String.class, user.getUsername()))
            .isEqualTo("updated");
        assertThat(jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM roles WHERE username = ?", Integer.class, user.getUsername()))
            .isEqualTo(1);
    }
}
