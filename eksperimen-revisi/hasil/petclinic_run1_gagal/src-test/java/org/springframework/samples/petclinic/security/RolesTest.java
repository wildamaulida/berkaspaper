package org.springframework.samples.petclinic.security;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RolesTest {

    @Test
    void shouldExposeExpectedAuthorities() {
        // Arrange
        Roles roles = new Roles();

        // Act & Assert
        assertEquals("ROLE_OWNER_ADMIN", roles.OWNER_ADMIN);
        assertEquals("ROLE_VET_ADMIN", roles.VET_ADMIN);
        assertEquals("ROLE_ADMIN", roles.ADMIN);
    }
}
