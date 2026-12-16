package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class BitSwapTest {
    @Test
    void swapsDifferingBitsAndLeavesEqualBitsAlone() {
        assertThat(BitSwap.bitSwap(0b1000, 0, 3)).isEqualTo(1);
        assertThat(BitSwap.bitSwap(0b1001, 0, 3)).isEqualTo(0b1001);
        assertThat(BitSwap.bitSwap(0b1010, 0, 3)).isEqualTo(0b0011);
        assertThat(BitSwap.bitSwap(0b1010, 1, 1)).isEqualTo(0b1010);
    }

    @Test
    void supportsTheHighestBit() {
        assertThat(BitSwap.bitSwap(Integer.MIN_VALUE, 31, 0)).isEqualTo(1);
    }

    @Test
    void rejectsBitPositionsOutsideTheIntWidth() {
        assertThatThrownBy(() -> BitSwap.bitSwap(0, -1, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> BitSwap.bitSwap(0, 0, 32)).isInstanceOf(IllegalArgumentException.class);
    }
}
