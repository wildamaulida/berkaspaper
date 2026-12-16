package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SwapAdjacentBitsTest {
    @Test
    void swapsEveryAdjacentPairAcrossTheWord() {
        assertThat(SwapAdjacentBits.swapAdjacentBits(2)).isEqualTo(1);
        assertThat(SwapAdjacentBits.swapAdjacentBits(43)).isEqualTo(23);
        assertThat(SwapAdjacentBits.swapAdjacentBits(0)).isZero();
        assertThat(SwapAdjacentBits.swapAdjacentBits(-1)).isEqualTo(-1);
        assertThat(SwapAdjacentBits.swapAdjacentBits(1)).isEqualTo(2);
    }
}
