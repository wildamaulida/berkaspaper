package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class ClearLeftmostSetBitTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 7, 8, 4095, Integer.MAX_VALUE})
    void clearsHighestSetBitUsingJdkBitPosition(int value) {
        int expected = value == 0 ? 0 : value & ~(1 << (Integer.SIZE - 1 - Integer.numberOfLeadingZeros(value)));
        assertThat(ClearLeftmostSetBit.clearLeftmostSetBit(value)).isEqualTo(expected);
    }

    @Test
    void matchesOracleThroughoutNonNegativeSmallDomain() {
        for (int value = 0; value <= 4095; value++) {
            int expected = value == 0 ? 0 : value & ~(1 << (Integer.SIZE - 1 - Integer.numberOfLeadingZeros(value)));
            assertThat(ClearLeftmostSetBit.clearLeftmostSetBit(value)).isEqualTo(expected);
        }
    }

    @Test
    void negativeInputsClearTheirLeftmostSignBit() {
        for (int value : new int[] {-1, -2, -16, Integer.MIN_VALUE}) {
            int expected = value & Integer.MAX_VALUE;
            assertThat(ClearLeftmostSetBit.clearLeftmostSetBit(value)).isEqualTo(expected);
        }
    }
}
