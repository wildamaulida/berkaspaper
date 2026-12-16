package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ReverseBitsTest {
    @Test
    void reversesAllThirtyTwoBits() {
        assertThat(ReverseBits.reverseBits(43_261_596)).isEqualTo(964_176_192);
        assertThat(ReverseBits.reverseBits(0)).isZero();
        assertThat(ReverseBits.reverseBits(Integer.MIN_VALUE)).isEqualTo(1);
        assertThat(ReverseBits.reverseBits(-1)).isEqualTo(-1);
    }
}
