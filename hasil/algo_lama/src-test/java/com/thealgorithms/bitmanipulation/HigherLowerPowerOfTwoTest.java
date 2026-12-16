package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class HigherLowerPowerOfTwoTest {
    @ParameterizedTest
    @ValueSource(ints = {-4095, -1, 0, 1, 2, 3, 7, 8, 15, 16, 4095, 1 << 30})
    void matchesPowerOfTwoFloorAndCeiling(int value) {
        int lower = value < 1 ? 0 : Integer.highestOneBit(value);
        int higher;
        if (value < 1) {
            higher = 1;
        } else {
            int floor = Integer.highestOneBit(value);
            higher = floor == value ? value : floor << 1;
        }
        assertThat(HigherLowerPowerOfTwo.nextLowerPowerOfTwo(value)).isEqualTo(lower);
        assertThat(HigherLowerPowerOfTwo.nextHigherPowerOfTwo(value)).isEqualTo(higher);
    }

    @Test
    void exhaustivelyChecksSmallDomainAgainstJdkHighestOneBit() {
        for (int value : BitManipulationTestSupport.smallIntDomain()) {
            int lower = value < 1 ? 0 : Integer.highestOneBit(value);
            int higher;
            if (value < 1) {
                higher = 1;
            } else {
                int floor = Integer.highestOneBit(value);
                higher = floor == value ? value : floor << 1;
            }
            assertThat(HigherLowerPowerOfTwo.nextLowerPowerOfTwo(value)).isEqualTo(lower);
            assertThat(HigherLowerPowerOfTwo.nextHigherPowerOfTwo(value)).isEqualTo(higher);
        }
    }

    @Test
    void documentsOverflowAtTheLargestPositiveInt() {
        assertThat(HigherLowerPowerOfTwo.nextHigherPowerOfTwo(Integer.MAX_VALUE)).isEqualTo(1 << 31);
    }
}
