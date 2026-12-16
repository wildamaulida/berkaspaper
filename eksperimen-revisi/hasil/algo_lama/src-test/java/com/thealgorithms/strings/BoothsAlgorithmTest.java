package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class BoothsAlgorithmTest {
    @Test
    void findsLexicographicallyMinimalRotationAndEarliestTie() {
        assertThat(BoothsAlgorithm.minimalRotationIndex("baca")).isEqualTo(3);
        assertThat(BoothsAlgorithm.minimalRotationIndex("aaaa")).isZero();
        assertThat(BoothsAlgorithm.minimalRotationIndex("cba")).isEqualTo(2);
        assertThat(BoothsAlgorithm.minimalRotationIndex("")).isZero();
        assertThat(BoothsAlgorithm.minimalRotationIndex("😀a")).isEqualTo(2);
    }

    @Test
    void rejectsNullWithExactMessage() {
        assertThatThrownBy(() -> BoothsAlgorithm.minimalRotationIndex(null))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Input string must not be null");
    }
}
