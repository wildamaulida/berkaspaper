package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class BitSwapTest {
    @Test
    void swapsDifferingBitsAndLeavesEqualBitsUnchanged() {
        assertThat(BitSwap.bitSwap(0b1010, 0, 1)).isEqualTo(0b1001);
        assertThat(BitSwap.bitSwap(0b1010, 1, 1)).isEqualTo(0b1010);
        assertThat(BitSwap.bitSwap(0b1010, 0, 2)).isEqualTo(0b1010);
        assertThat(BitSwap.bitSwap(Integer.MIN_VALUE, 31, 0)).isEqualTo(1);
    }

    @Test
    void validatesBothBitPositions() {
        assertThatIllegalArgumentException().isThrownBy(() -> BitSwap.bitSwap(0, -1, 0));
        assertThatIllegalArgumentException().isThrownBy(() -> BitSwap.bitSwap(0, 0, 32));
    }
}
