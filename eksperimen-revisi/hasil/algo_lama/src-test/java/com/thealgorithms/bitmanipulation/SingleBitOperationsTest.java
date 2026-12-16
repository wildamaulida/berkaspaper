package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class SingleBitOperationsTest {
    @ParameterizedTest
    @ValueSource(ints = {-33, -32, -1, 0, 1, 31, 32, 33, 63, Integer.MIN_VALUE, Integer.MAX_VALUE})
    void matchesJdkShiftSemanticsAtBoundaryPositions(int bit) {
        for (int value : new int[] {0, 1, -1, 4095, Integer.MIN_VALUE, Integer.MAX_VALUE}) {
            int mask = 1 << bit;
            assertThat(SingleBitOperations.flipBit(value, bit)).isEqualTo(value ^ mask);
            assertThat(SingleBitOperations.setBit(value, bit)).isEqualTo(value | mask);
            assertThat(SingleBitOperations.clearBit(value, bit)).isEqualTo(value & ~mask);
            assertThat(SingleBitOperations.getBit(value, bit)).isEqualTo((value >> bit) & 1);
        }
    }

    @Test
    void exhaustivelyChecksSmallValuesAcrossAllBitPositions() {
        for (int value = 0; value <= 4095; value++) {
            for (int bit = 0; bit < Integer.SIZE; bit++) {
                int mask = 1 << bit;
                assertThat(SingleBitOperations.flipBit(value, bit)).isEqualTo(value ^ mask);
                assertThat(SingleBitOperations.setBit(value, bit)).isEqualTo(value | mask);
                assertThat(SingleBitOperations.clearBit(value, bit)).isEqualTo(value & ~mask);
                assertThat(SingleBitOperations.getBit(value, bit)).isEqualTo((value >>> bit) & 1);
            }
        }
    }
}
