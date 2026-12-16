package org.springframework.samples.petclinic.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class UserTest {

    @Test
    void shouldInitializeAndAppendRoles() {
        // Arrange
        User user = new User();

        // Act
        user.addRole("ROLE_OWNER");
        user.addRole("ROLE_ADMIN");

        // Assert
        assertEquals(2, user.getRoles().size());
        assertEquals(
            java.util.Set.of("ROLE_OWNER", "ROLE_ADMIN"),
            user.getRoles().stream().map(Role::getName).collect(java.util.stream.Collectors.toSet()));
    }
}
