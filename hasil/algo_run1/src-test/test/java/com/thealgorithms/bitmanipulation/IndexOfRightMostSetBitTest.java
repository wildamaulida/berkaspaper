package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class IndexOfRightMostSetBitTest {
    @Test
    void findsZeroBasedRightmostSetPositionForZeroPositiveAndNegativeValues() {
        assertThat(IndexOfRightMostSetBit.indexOfRightMostSetBit(0)).isEqualTo(-1);
        assertThat(IndexOfRightMostSetBit.indexOfRightMostSetBit(1)).isZero();
        assertThat(IndexOfRightMostSetBit.indexOfRightMostSetBit(40)).isEqualTo(3);
        assertThat(IndexOfRightMostSetBit.indexOfRightMostSetBit(-12)).isEqualTo(2);
        assertThat(IndexOfRightMostSetBit.indexOfRightMostSetBit(Integer.MIN_VALUE)).isEqualTo(31);
    }
}
