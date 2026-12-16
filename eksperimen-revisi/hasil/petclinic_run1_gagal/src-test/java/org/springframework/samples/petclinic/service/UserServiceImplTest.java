package org.springframework.samples.petclinic.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.samples.petclinic.model.Role;
import org.springframework.samples.petclinic.model.User;
import org.springframework.samples.petclinic.repository.UserRepository;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

class UserServiceImplTest {

    private UserRepository userRepository;

    private UserServiceImpl userService;

    @BeforeEach
    void setUp() {
        userRepository = mock(UserRepository.class);
        userService = new UserServiceImpl();
        ReflectionTestUtils.setField(userService, "userRepository", userRepository);
    }

    @Test
    void shouldAddRolePrefixAndSaveUser() {
        // Arrange
        User user = new User();
        user.addRole("OWNER_ADMIN");

        // Act
        userService.saveUser(user);

        // Assert
        assertEquals("ROLE_OWNER_ADMIN", user.getRoles().iterator().next().getName());
        verify(userRepository).save(user);
    }

    @Test
    void shouldRejectUserWithoutRoles() {
        // Arrange
        User user = new User();

        // Act and Assert
        assertThrows(IllegalArgumentException.class, () -> userService.saveUser(user));
        verify(userRepository, never()).save(user);
    }

    @Test
    void shouldRejectUserWithAnEmptyRoleSet() {
        // Arrange
        User user = new User();
        user.setRoles(java.util.Set.of());

        // Act and Assert
        assertThrows(IllegalArgumentException.class, () -> userService.saveUser(user));
        verify(userRepository, never()).save(user);
    }

    @Test
    void shouldSetRoleBackReferenceWhenAddingMissingPrefix() {
        // Arrange
        User user = new User();
        Role role = new Role();
        role.setName("OWNER");
        user.setRoles(java.util.Set.of(role));

        // Act
        userService.saveUser(user);

        // Assert
        assertEquals("ROLE_OWNER", role.getName());
        assertSame(user, role.getUser());
        verify(userRepository).save(user);
    }

    @Test
    void shouldPreserveExistingRolePrefixAndBackReference() {
        // Arrange
        User user = new User();
        User existingUser = new User();
        Role role = new Role();
        role.setName("ROLE_VET_ADMIN");
        role.setUser(existingUser);
        user.setRoles(java.util.Set.of(role));

        // Act
        userService.saveUser(user);

        // Assert
        assertEquals("ROLE_VET_ADMIN", role.getName());
        assertSame(existingUser, role.getUser());
        verify(userRepository).save(user);
    }
}
