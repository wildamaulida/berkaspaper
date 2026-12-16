package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class NextHigherSameBitCountTest {
    @Test
    void returnsTheNextHigherValueWithTheSameNumberOfSetBits() {
        assertThat(NextHigherSameBitCount.nextHigherSameBitCount(6)).isEqualTo(9);
        assertThat(NextHigherSameBitCount.nextHigherSameBitCount(12)).isEqualTo(17);
        assertThat(Integer.bitCount(NextHigherSameBitCount.nextHigherSameBitCount(23))).isEqualTo(Integer.bitCount(23));
        assertThat(NextHigherSameBitCount.nextHigherSameBitCount(1)).isEqualTo(2);
    }
}
