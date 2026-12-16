package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class HigherLowerPowerOfTwoTest {
    @Test
    void findsTheHigherPowerIncludingExactPowersAndValuesBelowOne() {
        assertThat(HigherLowerPowerOfTwo.nextHigherPowerOfTwo(-4)).isEqualTo(1);
        assertThat(HigherLowerPowerOfTwo.nextHigherPowerOfTwo(1)).isEqualTo(1);
        assertThat(HigherLowerPowerOfTwo.nextHigherPowerOfTwo(5)).isEqualTo(8);
        assertThat(HigherLowerPowerOfTwo.nextHigherPowerOfTwo(16)).isEqualTo(16);
    }

    @Test
    void findsTheLowerPowerIncludingValuesBelowOne() {
        assertThat(HigherLowerPowerOfTwo.nextLowerPowerOfTwo(-1)).isZero();
        assertThat(HigherLowerPowerOfTwo.nextLowerPowerOfTwo(0)).isZero();
        assertThat(HigherLowerPowerOfTwo.nextLowerPowerOfTwo(1)).isEqualTo(1);
        assertThat(HigherLowerPowerOfTwo.nextLowerPowerOfTwo(15)).isEqualTo(8);
    }
}
