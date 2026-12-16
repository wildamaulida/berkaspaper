package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class NextHigherSameBitCountTest {
    @Test
    void findsTheNextLargerValuesWithEqualSetBitCounts() {
        assertThat(NextHigherSameBitCount.nextHigherSameBitCount(6)).isEqualTo(9);
        assertThat(NextHigherSameBitCount.nextHigherSameBitCount(1)).isEqualTo(2);
        assertThat(Integer.bitCount(NextHigherSameBitCount.nextHigherSameBitCount(0b10110))).isEqualTo(3);
        assertThat(NextHigherSameBitCount.nextHigherSameBitCount(0b10110)).isGreaterThan(0b10110);
    }
}
