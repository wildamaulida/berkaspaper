package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class HammingDistanceTest {
    @Test
    void countsDifferentPositionsIncludingEmptyStrings() {
        assertThat(HammingDistance.calculateHammingDistance("karolin", "kathrin")).isEqualTo(3);
        assertThat(HammingDistance.calculateHammingDistance("", "")).isZero();
    }

    @Test
    void rejectsNullAndUnequalLengths() {
        assertThatIllegalArgumentException().isThrownBy(() -> HammingDistance.calculateHammingDistance(null, "a"));
        assertThatIllegalArgumentException().isThrownBy(() -> HammingDistance.calculateHammingDistance("a", "ab"));
    }
}
