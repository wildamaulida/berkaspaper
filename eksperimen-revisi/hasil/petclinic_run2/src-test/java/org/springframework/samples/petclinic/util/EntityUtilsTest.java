package org.springframework.samples.petclinic.util;

import org.junit.jupiter.api.Test;
import org.springframework.orm.ObjectRetrievalFailureException;
import org.springframework.samples.petclinic.model.BaseEntity;
import org.springframework.samples.petclinic.model.Owner;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EntityUtilsTest {

    @Test
    void shouldReturnEntityMatchingIdAndType() {
        Owner owner = new Owner();
        owner.setId(7);
        Owner otherOwner = new Owner();
        otherOwner.setId(8);

        Owner result = EntityUtils.getById(List.of(owner, otherOwner), Owner.class, 7);

        assertSame(owner, result);
    }

    @Test
    void shouldThrowWhenIdIsNotPresent() {
        Owner owner = new Owner();
        owner.setId(7);

        assertThrows(ObjectRetrievalFailureException.class,
            () -> EntityUtils.getById(List.of(owner), Owner.class, 9));
    }

    @Test
    void shouldThrowWhenCollectionIsEmpty() {
        assertThrows(ObjectRetrievalFailureException.class,
            () -> EntityUtils.getById(List.<BaseEntity>of(), BaseEntity.class, 1));
    }
}
