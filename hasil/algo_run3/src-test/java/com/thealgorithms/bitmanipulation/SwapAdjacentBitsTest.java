package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class SwapAdjacentBitsTest {
    @Test
    void swapsAdjacentBitsAcrossTheInt() {
        assertThat(SwapAdjacentBits.swapAdjacentBits(2)).isEqualTo(1);
        assertThat(SwapAdjacentBits.swapAdjacentBits(43)).isEqualTo(23);
        assertThat(SwapAdjacentBits.swapAdjacentBits(0)).isZero();
        assertThat(SwapAdjacentBits.swapAdjacentBits(0x55555555)).isEqualTo(0xAAAAAAAA);
    }

    @Test
    @Tag("suspected-bug")
    void movesTheSignBitIntoTheAdjacentLowerPositionWithoutSignExtension() {
        assertThat(SwapAdjacentBits.swapAdjacentBits(Integer.MIN_VALUE)).isEqualTo(1 << 30);
    }
}
