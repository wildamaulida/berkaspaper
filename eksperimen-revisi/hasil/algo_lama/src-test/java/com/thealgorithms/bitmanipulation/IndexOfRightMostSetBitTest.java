package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class IndexOfRightMostSetBitTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 8, 16, 4095, -1, -2, Integer.MIN_VALUE, Integer.MAX_VALUE})
    void matchesJdkTrailingZeroCount(int value) {
        int expected = value == 0 ? -1 : Integer.numberOfTrailingZeros(value);
        assertThat(IndexOfRightMostSetBit.indexOfRightMostSetBit(value)).isEqualTo(expected);
    }

    @Test
    void exhaustivelyChecksSmallSignedDomain() {
        for (int value : BitManipulationTestSupport.smallIntDomain()) {
            int expected = value == 0 ? -1 : Integer.numberOfTrailingZeros(value);
            assertThat(IndexOfRightMostSetBit.indexOfRightMostSetBit(value)).isEqualTo(expected);
        }
    }
}
