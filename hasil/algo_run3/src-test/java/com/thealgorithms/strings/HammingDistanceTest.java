package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class HammingDistanceTest {

    @Test
    void countsPositionsWithDifferentCharacters() {
        assertThat(HammingDistance.calculateHammingDistance("karolin", "kathrin")).isEqualTo(3);
        assertThat(HammingDistance.calculateHammingDistance("", "")).isZero();
    }

    @Test
    void rejectsNullOrUnequalLengthInputs() {
        assertThatThrownBy(() -> HammingDistance.calculateHammingDistance(null, "a")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> HammingDistance.calculateHammingDistance("a", "ab")).isInstanceOf(IllegalArgumentException.class);
    }
}
