package org.springframework.samples.petclinic.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

import java.util.Set;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.samples.petclinic.model.Role;
import org.springframework.samples.petclinic.model.User;
import org.springframework.samples.petclinic.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    @Test
    void shouldNormalizeRolesAndSaveUser() {
        User user = new User();
        Role role = new Role();
        role.setName("VET");
        user.setRoles(Set.of(role));

        userService.saveUser(user);

        assertThat(role.getName()).isEqualTo("ROLE_VET");
        assertThat(role.getUser()).isSameAs(user);
        verify(userRepository).save(user);
    }

    @Test
    void shouldRejectUserWithoutRoles() {
        User user = new User();

        assertThatThrownBy(() -> userService.saveUser(user))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("User must have at least a role set!");
        verifyNoInteractions(userRepository);
    }

    @Test
    void shouldRejectAnEmptyRoleCollection() {
        User user = new User();
        user.setRoles(Set.of());

        assertThatThrownBy(() -> userService.saveUser(user))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("User must have at least a role set!");
        verifyNoInteractions(userRepository);
    }

    @Test
    void shouldPreservePrefixedRoleAndExistingRoleOwner() {
        User user = new User();
        Role role = new Role();
        role.setName("ROLE_OWNER");
        User existingUser = new User();
        role.setUser(existingUser);
        user.setRoles(Set.of(role));

        userService.saveUser(user);

        assertThat(role.getName()).isEqualTo("ROLE_OWNER");
        assertThat(role.getUser()).isSameAs(existingUser);
        verify(userRepository).save(user);
    }
}
