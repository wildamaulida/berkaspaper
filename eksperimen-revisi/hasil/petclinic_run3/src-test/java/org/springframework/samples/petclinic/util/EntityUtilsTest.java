package org.springframework.samples.petclinic.util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.orm.ObjectRetrievalFailureException;
import org.springframework.samples.petclinic.model.Owner;

class EntityUtilsTest {

    @Test
    void shouldReturnEntityWithMatchingId() {
        Owner owner = new Owner();
        owner.setId(7);

        Owner result = EntityUtils.getById(List.of(owner), Owner.class, 7);

        assertThat(result).isSameAs(owner);
    }

    @Test
    void shouldContinueSearchingAfterAnEntityWithDifferentId() {
        Owner unrelatedOwner = new Owner();
        unrelatedOwner.setId(8);
        Owner matchingOwner = new Owner();
        matchingOwner.setId(7);

        Owner result = EntityUtils.getById(List.of(unrelatedOwner, matchingOwner), Owner.class, 7);

        assertThat(result).isSameAs(matchingOwner);
    }

    @Test
    void shouldThrowWhenEntityIsMissing() {
        assertThatThrownBy(() -> EntityUtils.getById(List.of(), Owner.class, 7))
            .isInstanceOf(ObjectRetrievalFailureException.class);
    }
}
