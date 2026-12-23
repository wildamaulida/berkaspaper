package org.springframework.samples.petclinic;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.samples.petclinic.model.User;
import org.springframework.samples.petclinic.service.UserService;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(properties = {
    "spring.profiles.active=h2,jpa",
    "spring.datasource.url=jdbc:h2:mem:repo_jpa_h2;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE"
})
class JpaManagedRepositoryIntegrationTests extends AbstractManagedRepositoryIntegrationTests {

    @Autowired
    private UserService userService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    void shouldUpdateManagedUserThroughJpaRepository() {
        User user = new User();
        user.setUsername("jpa-update");
        user.setPassword("original");
        user.setEnabled(true);
        user.addRole("TEST");
        userService.saveUser(user);

        user.setPassword("updated");
        userService.saveUser(user);
        entityManager.flush();

        assertThat(jdbcTemplate.queryForObject(
            "SELECT password FROM users WHERE username = ?", String.class, user.getUsername()))
            .isEqualTo("updated");
        assertThat(jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM roles WHERE username = ?", Integer.class, user.getUsername()))
            .isEqualTo(1);
    }
}
