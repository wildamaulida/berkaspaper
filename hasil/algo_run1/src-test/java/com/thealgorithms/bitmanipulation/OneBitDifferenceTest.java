package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class OneBitDifferenceTest {
    @Test
    void detectsExactlyOneChangedBitIncludingTheSignBit() {
        assertThat(OneBitDifference.differByOneBit(1, 3)).isTrue();
        assertThat(OneBitDifference.differByOneBit(7, 3)).isTrue();
        assertThat(OneBitDifference.differByOneBit(5, 5)).isFalse();
        assertThat(OneBitDifference.differByOneBit(0, 3)).isFalse();
        assertThat(OneBitDifference.differByOneBit(0, Integer.MIN_VALUE)).isTrue();
    }
}
