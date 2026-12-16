package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class BoothsAlgorithmTest {

    @Test
    void returnsIndexOfLexicographicallyMinimalRotation() {
        assertThat(BoothsAlgorithm.minimalRotationIndex("bba")).isEqualTo(2);
        assertThat(BoothsAlgorithm.minimalRotationIndex("caba")).isEqualTo(1);
        assertThat(BoothsAlgorithm.minimalRotationIndex("aaaa")).isZero();
        assertThat(BoothsAlgorithm.minimalRotationIndex("")).isZero();
    }

    @Test
    void rejectsNullInput() {
        assertThatThrownBy(() -> BoothsAlgorithm.minimalRotationIndex(null)).isInstanceOf(IllegalArgumentException.class);
    }
}
