package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class CountLeadingZerosTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4095, -1, -2, Integer.MIN_VALUE, Integer.MAX_VALUE})
    void matchesIntegerLeadingZeroCount(int value) {
        assertThat(CountLeadingZeros.countLeadingZeros(value)).isEqualTo(Integer.numberOfLeadingZeros(value));
    }

    @Test
    void exhaustivelyMatchesJdkInSmallSignedDomain() {
        for (int value : BitManipulationTestSupport.smallIntDomain()) {
            assertThat(CountLeadingZeros.countLeadingZeros(value)).isEqualTo(Integer.numberOfLeadingZeros(value));
        }
    }
}
