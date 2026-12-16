package org.springframework.samples.petclinic.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BaseEntityTest {

    @Test
    void shouldIdentifyNewAndPersistedEntities() {
        // Arrange
        BaseEntity entity = new BaseEntity();

        // Act and Assert
        assertTrue(entity.isNew());
        entity.setId(1);
        assertFalse(entity.isNew());
    }
}
