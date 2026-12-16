package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class ParityCheckTest {
    @Test
    void checksParityForNonNegativeNumbers() {
        assertThat(ParityCheck.checkParity(5)).isTrue();
        assertThat(ParityCheck.checkParity(7)).isFalse();
        assertThat(ParityCheck.checkParity(0)).isTrue();
    }

    @Test
    @Tag("suspected-bug")
    void includesSetBitsInNegativeValues() {
        assertThat(ParityCheck.checkParity(-2))
            .as("negative values use their 32-bit two's-complement representation")
            .isFalse();
    }
}
