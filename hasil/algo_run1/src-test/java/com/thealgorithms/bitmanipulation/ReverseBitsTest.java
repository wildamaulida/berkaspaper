package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ReverseBitsTest {
    @Test
    void reversesAllThirtyTwoBits() {
        assertThat(ReverseBits.reverseBits(43261596)).isEqualTo(964176192);
        assertThat(ReverseBits.reverseBits(0)).isZero();
        assertThat(ReverseBits.reverseBits(1)).isEqualTo(Integer.MIN_VALUE);
        assertThat(ReverseBits.reverseBits(-1)).isEqualTo(-1);
    }
}
