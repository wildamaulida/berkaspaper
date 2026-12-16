package org.springframework.samples.petclinic.util;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.orm.ObjectRetrievalFailureException;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EntityUtilsTest {

    @Test
    void shouldReturnEntityMatchingId() {
        // Arrange
        Owner owner = new Owner();
        owner.setId(7);
        Owner anotherOwner = new Owner();
        anotherOwner.setId(8);

        // Act
        Owner actual = EntityUtils.getById(List.of(owner, anotherOwner), Owner.class, 8);

        // Assert
        assertSame(anotherOwner, actual);
    }

    @Test
    void shouldThrowWhenIdIsNotFound() {
        // Arrange
        Owner owner = new Owner();
        owner.setId(7);

        // Act
        ObjectRetrievalFailureException exception = assertThrows(ObjectRetrievalFailureException.class,
            () -> EntityUtils.getById(List.of(owner), Owner.class, 99));

        // Assert
        assertEquals(Owner.class, exception.getPersistentClass());
        assertEquals(99, exception.getIdentifier());
    }

    @Test
    @SuppressWarnings({ "rawtypes", "unchecked" })
    void shouldIgnoreEntityOfDifferentRuntimeType() {
        // Arrange
        Owner owner = new Owner();
        owner.setId(7);
        List entities = List.of(owner);

        // Act
        ObjectRetrievalFailureException exception = assertThrows(ObjectRetrievalFailureException.class,
            () -> EntityUtils.getById(entities, Pet.class, 7));

        // Assert
        assertEquals(Pet.class, exception.getPersistentClass());
        assertEquals(7, exception.getIdentifier());
    }
}
