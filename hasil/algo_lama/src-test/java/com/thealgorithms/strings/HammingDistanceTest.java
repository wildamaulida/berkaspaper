package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class HammingDistanceTest {
    @Test
    void countsDifferentCodeUnitsIncludingEmptyAndSurrogatePairs() {
        assertThat(HammingDistance.calculateHammingDistance("", "")).isZero();
        assertThat(HammingDistance.calculateHammingDistance("a", "a")).isZero();
        assertThat(HammingDistance.calculateHammingDistance("a", "b")).isEqualTo(1);
        assertThat(HammingDistance.calculateHammingDistance("karolin", "kathrin")).isEqualTo(3);
        assertThat(HammingDistance.calculateHammingDistance("😀", "😃")).isEqualTo(1);
    }

    @Test
    void rejectsNullOrUnequalLengthsExactly() {
        assertThatThrownBy(() -> HammingDistance.calculateHammingDistance(null, "a"))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Strings must not be null");
        assertThatThrownBy(() -> HammingDistance.calculateHammingDistance("a", null))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Strings must not be null");
        assertThatThrownBy(() -> HammingDistance.calculateHammingDistance("a", ""))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("String lengths must be equal");
    }
}
