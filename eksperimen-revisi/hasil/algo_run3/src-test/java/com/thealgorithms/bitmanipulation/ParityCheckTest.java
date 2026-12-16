package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class ParityCheckTest {
    @Test
    void reportsWhetherNonnegativeValuesHaveEvenSetBitCounts() {
        assertThat(ParityCheck.checkParity(0)).isTrue();
        assertThat(ParityCheck.checkParity(5)).isTrue();
        assertThat(ParityCheck.checkParity(7)).isFalse();
    }

    @Test
    @Tag("suspected-bug")
    void computesParityForNegativeIntBitPatterns() {
        assertThat(ParityCheck.checkParity(-2)).isFalse();
    }
}
