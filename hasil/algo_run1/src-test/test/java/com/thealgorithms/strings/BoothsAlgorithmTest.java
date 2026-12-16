package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class BoothsAlgorithmTest {
    @Test
    void findsMinimalRotationAndStableEarliestIndexForTies() {
        assertThat(BoothsAlgorithm.minimalRotationIndex("baca")).isEqualTo(3);
        assertThat(BoothsAlgorithm.minimalRotationIndex("aaaa")).isZero();
        assertThat(BoothsAlgorithm.minimalRotationIndex("")).isZero();
        assertThat(BoothsAlgorithm.minimalRotationIndex("caba")).isEqualTo(1);
    }

    @Test
    void rejectsNullInput() {
        assertThatIllegalArgumentException().isThrownBy(() -> BoothsAlgorithm.minimalRotationIndex(null));
    }
}
