package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class FirstDifferentBitTest {
    @Test
    void returnsTheZeroBasedIndexOfTheLeastSignificantDifference() {
        assertThat(FirstDifferentBit.firstDifferentBit(10, 12)).isEqualTo(1);
        assertThat(FirstDifferentBit.firstDifferentBit(0, 8)).isEqualTo(3);
        assertThat(FirstDifferentBit.firstDifferentBit(0, Integer.MIN_VALUE)).isEqualTo(31);
    }
}
