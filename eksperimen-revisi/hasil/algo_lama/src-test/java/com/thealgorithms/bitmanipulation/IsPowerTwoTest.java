package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class IsPowerTwoTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4, 4095, -1, Integer.MIN_VALUE, Integer.MAX_VALUE})
    void matchesJdkBitCount(int value) {
        assertThat(IsPowerTwo.isPowerTwo(value)).isEqualTo(value > 0 && Integer.bitCount(value) == 1);
    }

    @Test
    void checksEverySmallSignedValue() {
        for (int value : BitManipulationTestSupport.smallIntDomain()) {
            assertThat(IsPowerTwo.isPowerTwo(value)).isEqualTo(value > 0 && Integer.bitCount(value) == 1);
        }
    }
}
