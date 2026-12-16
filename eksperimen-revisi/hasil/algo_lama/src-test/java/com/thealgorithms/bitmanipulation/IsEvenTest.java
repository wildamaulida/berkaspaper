package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class IsEvenTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, -1, -2, 4095, Integer.MIN_VALUE, Integer.MAX_VALUE})
    void matchesJdkRemainderParity(int value) {
        assertThat(IsEven.isEven(value)).isEqualTo((value & 1) == 0);
    }

    @Test
    void checksEverySmallSignedValue() {
        for (int value : BitManipulationTestSupport.smallIntDomain()) {
            assertThat(IsEven.isEven(value)).isEqualTo((value & 1) == 0);
        }
    }
}
