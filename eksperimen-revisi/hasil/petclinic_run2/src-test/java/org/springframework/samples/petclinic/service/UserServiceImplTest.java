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
    private UserServiceImpl service;

    @BeforeEach
    void setUp() {
        this.userRepository = mock(UserRepository.class);
        this.service = new UserServiceImpl();
        ReflectionTestUtils.setField(this.service, "userRepository", this.userRepository);
    }

    @Test
    void shouldNormalizeRolesAndConnectUnassignedRolesToUser() {
        // Arrange
        User user = new User();
        user.addRole("OWNER");
        user.addRole("ROLE_ADMIN");
        Role alreadyAssignedRole = user.getRoles().stream()
            .filter(role -> role.getName().equals("ROLE_ADMIN"))
            .findFirst()
            .orElseThrow();
        User otherUser = new User();
        alreadyAssignedRole.setUser(otherUser);

        // Act
        this.service.saveUser(user);

        // Assert
        assertEquals(2, user.getRoles().size());
        assertEquals(1, user.getRoles().stream().filter(role -> role.getName().equals("ROLE_OWNER")).count());
        assertEquals(1, user.getRoles().stream().filter(role -> role.getName().equals("ROLE_ADMIN")).count());
        Role normalizedRole = user.getRoles().stream()
            .filter(role -> role.getName().equals("ROLE_OWNER"))
            .findFirst()
            .orElseThrow();
        assertSame(user, normalizedRole.getUser());
        assertSame(otherUser, alreadyAssignedRole.getUser());
        verify(this.userRepository).save(user);
    }

    @Test
    void shouldRejectUsersWithoutRolesBeforeSaving() {
        // Arrange
        User noRoles = new User();
        User emptyRoles = new User();
        emptyRoles.setRoles(new java.util.HashSet<>());

        // Act and Assert
        assertEquals("User must have at least a role set!",
            assertThrows(IllegalArgumentException.class, () -> this.service.saveUser(noRoles)).getMessage());
        assertEquals("User must have at least a role set!",
            assertThrows(IllegalArgumentException.class, () -> this.service.saveUser(emptyRoles)).getMessage());
        verify(this.userRepository, never()).save(noRoles);
        verify(this.userRepository, never()).save(emptyRoles);
    }
}
