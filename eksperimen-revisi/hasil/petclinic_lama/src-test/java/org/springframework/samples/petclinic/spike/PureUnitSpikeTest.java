package org.springframework.samples.petclinic.spike;

import org.junit.jupiter.api.Test;
import org.springframework.samples.petclinic.model.PetType;

import static org.assertj.core.api.Assertions.assertThat;

class PureUnitSpikeTest {

    @Test
    void shouldIdentifyNewEntityWithoutId() {
        PetType petType = new PetType();

        assertThat(petType.isNew()).isTrue();
    }
}
