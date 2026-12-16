package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class HigherLowerPowerOfTwoTest {
    @Test
    void findsTheSmallestPowerOfTwoNotBelowTheInput() {
        assertThat(HigherLowerPowerOfTwo.nextHigherPowerOfTwo(-3)).isEqualTo(1);
        assertThat(HigherLowerPowerOfTwo.nextHigherPowerOfTwo(1)).isEqualTo(1);
        assertThat(HigherLowerPowerOfTwo.nextHigherPowerOfTwo(5)).isEqualTo(8);
        assertThat(HigherLowerPowerOfTwo.nextHigherPowerOfTwo(8)).isEqualTo(8);
        assertThat(HigherLowerPowerOfTwo.nextHigherPowerOfTwo(1 << 30)).isEqualTo(1 << 30);
    }

    @Test
    void findsTheLargestPowerOfTwoNotAboveTheInput() {
        assertThat(HigherLowerPowerOfTwo.nextLowerPowerOfTwo(-1)).isZero();
        assertThat(HigherLowerPowerOfTwo.nextLowerPowerOfTwo(0)).isZero();
        assertThat(HigherLowerPowerOfTwo.nextLowerPowerOfTwo(1)).isEqualTo(1);
        assertThat(HigherLowerPowerOfTwo.nextLowerPowerOfTwo(15)).isEqualTo(8);
        assertThat(HigherLowerPowerOfTwo.nextLowerPowerOfTwo(Integer.MAX_VALUE)).isEqualTo(1 << 30);
    }
}
