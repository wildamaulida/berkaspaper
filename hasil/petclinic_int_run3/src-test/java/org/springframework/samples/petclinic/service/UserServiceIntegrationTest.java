package org.springframework.samples.petclinic.service;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.samples.petclinic.model.Role;
import org.springframework.samples.petclinic.model.User;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class UserServiceIntegrationTest {

    @Autowired
    private UserService userService;

    @Autowired
    private EntityManager entityManager;

    @Test
    void shouldRejectUserWithoutRoles() {
        User user = createUser("null-roles-user");

        assertThatExceptionOfType(IllegalArgumentException.class)
            .isThrownBy(() -> userService.saveUser(user))
            .withMessage("User must have at least a role set!");
    }

    @Test
    void shouldRejectUserWithEmptyRoles() {
        User user = createUser("empty-roles-user");
        user.setRoles(Set.of());

        assertThatExceptionOfType(IllegalArgumentException.class)
            .isThrownBy(() -> userService.saveUser(user))
            .withMessage("User must have at least a role set!");
    }

    @ParameterizedTest
    @CsvSource({"OWNER,ROLE_OWNER", "ROLE_ADMIN,ROLE_ADMIN"})
    void shouldNormalizeRoleNameAndPersistUser(String inputRole, String expectedRole) {
        User user = createUser("service-user-" + inputRole.toLowerCase());
        Role role = new Role();
        role.setName(inputRole);
        user.setRoles(Set.of(role));

        userService.saveUser(user);
        entityManager.flush();
        entityManager.clear();

        User persisted = entityManager.find(User.class, user.getUsername());
        assertThat(role.getName()).isEqualTo(expectedRole);
        assertThat(role.getUser()).isSameAs(user);
        assertThat(persisted.getRoles()).extracting(Role::getName).containsExactly(expectedRole);
        assertThat(persisted.getRoles()).allSatisfy(savedRole ->
            assertThat(savedRole.getUser().getUsername()).isEqualTo(user.getUsername()));
    }

    @Test
    void shouldPreserveAlreadyAssignedUserOnRole() {
        User user = createUser("existing-role-user");
        Role role = new Role();
        role.setName("ROLE_VET");
        role.setUser(user);
        user.setRoles(Set.of(role));

        userService.saveUser(user);

        assertThat(role.getUser()).isSameAs(user);
        assertThat(role.getName()).isEqualTo("ROLE_VET");
        assertThat(entityManager.find(User.class, user.getUsername()).getRoles())
            .extracting(Role::getName).containsExactly("ROLE_VET");
    }

    @Test
    void shouldAddRoleToUserAndPersistIt() {
        User user = createUser("add-role-user");
        user.addRole("ROLE_OWNER");

        userService.saveUser(user);
        entityManager.flush();
        entityManager.clear();

        User persisted = entityManager.find(User.class, user.getUsername());
        assertThat(persisted.getRoles()).extracting(Role::getName).containsExactly("ROLE_OWNER");
        assertThat(persisted.getRoles()).allSatisfy(role ->
            assertThat(role.getUser().getUsername()).isEqualTo(user.getUsername()));
    }

    private static User createUser(String username) {
        User user = new User();
        user.setUsername(username);
        user.setPassword("test-password");
        user.setEnabled(true);
        return user;
    }
}
