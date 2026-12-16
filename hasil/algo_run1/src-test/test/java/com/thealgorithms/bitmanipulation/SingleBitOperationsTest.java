package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SingleBitOperationsTest {
    @Test
    void flipsSetsClearsAndReadsZeroBasedBits() {
        assertThat(SingleBitOperations.flipBit(3, 1)).isEqualTo(1);
        assertThat(SingleBitOperations.flipBit(1, 1)).isEqualTo(3);
        assertThat(SingleBitOperations.setBit(4, 0)).isEqualTo(5);
        assertThat(SingleBitOperations.setBit(5, 0)).isEqualTo(5);
        assertThat(SingleBitOperations.clearBit(7, 1)).isEqualTo(5);
        assertThat(SingleBitOperations.clearBit(5, 1)).isEqualTo(5);
        assertThat(SingleBitOperations.getBit(6, 0)).isZero();
        assertThat(SingleBitOperations.getBit(Integer.MIN_VALUE, 31)).isEqualTo(1);
    }
}
