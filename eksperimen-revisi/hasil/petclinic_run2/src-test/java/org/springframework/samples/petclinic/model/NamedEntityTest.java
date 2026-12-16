package org.springframework.samples.petclinic.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NamedEntityTest {

    @Test
    void shouldUseEntityNameAsStringRepresentation() {
        // Arrange
        NamedEntity entity = new NamedEntity();
        entity.setName("Surgery");

        // Act and Assert
        assertEquals("Surgery", entity.toString());
    }
}
