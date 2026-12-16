package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class SwapAdjacentBitsTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4095, Integer.MAX_VALUE})
    void swapsEveryAdjacentPairAgainstIndependentOracle(int value) {
        int expected = 0;
        for (int bit = 0; bit < Integer.SIZE; bit += 2) {
            expected |= ((value >>> bit) & 1) << (bit + 1);
            expected |= ((value >>> (bit + 1)) & 1) << bit;
        }
        assertThat(SwapAdjacentBits.swapAdjacentBits(value)).isEqualTo(expected);
    }

    @Test
    void exhaustivelyChecksSmallSignedInputs() {
        for (int value = 0; value <= 4095; value++) {
            int expected = 0;
            for (int bit = 0; bit < Integer.SIZE; bit += 2) {
                expected |= ((value >>> bit) & 1) << (bit + 1);
                expected |= ((value >>> (bit + 1)) & 1) << bit;
            }
            assertThat(SwapAdjacentBits.swapAdjacentBits(value)).isEqualTo(expected);
        }
    }

    @Test
    @Tag("suspected-bug")
    void swapsSignBitUsingLogicalShiftForNegativeInts() {
        for (int value : new int[] {-1, -2, Integer.MIN_VALUE, Integer.MAX_VALUE}) {
            int expected = 0;
            for (int bit = 0; bit < Integer.SIZE; bit += 2) {
                expected |= ((value >>> bit) & 1) << (bit + 1);
                expected |= ((value >>> (bit + 1)) & 1) << bit;
            }
            assertThat(SwapAdjacentBits.swapAdjacentBits(value)).isEqualTo(expected);
        }
    }
}
