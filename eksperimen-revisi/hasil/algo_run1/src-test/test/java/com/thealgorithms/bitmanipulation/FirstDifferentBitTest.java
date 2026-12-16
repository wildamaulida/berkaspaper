package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class FirstDifferentBitTest {
    @Test
    void locatesTheLeastSignificantDifferenceAndHandlesEqualInputs() {
        assertThat(FirstDifferentBit.firstDifferentBit(10, 12)).isEqualTo(1);
        assertThat(FirstDifferentBit.firstDifferentBit(0, 1)).isZero();
        assertThat(FirstDifferentBit.firstDifferentBit(5, 5)).isEqualTo(32);
        assertThat(FirstDifferentBit.firstDifferentBit(-1, 0)).isZero();
    }
}
