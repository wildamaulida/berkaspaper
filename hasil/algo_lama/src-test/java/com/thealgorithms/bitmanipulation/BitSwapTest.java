package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class BitSwapTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 31, 32, 4095, -1, Integer.MIN_VALUE, Integer.MAX_VALUE})
    void swapsEveryValidBitPosition(int value) {
        for (int first = 0; first < Integer.SIZE; first++) {
            for (int second = 0; second < Integer.SIZE; second++) {
                boolean bitA = ((value >>> first) & 1) != 0;
                boolean bitB = ((value >>> second) & 1) != 0;
                int expected = bitA == bitB ? value : value ^ (1 << first) ^ (1 << second);
                assertThat(BitSwap.bitSwap(value, first, second)).isEqualTo(expected);
            }
        }
    }

    @Test
    void coversEverySmallValueAcrossBoundaryPositions() {
        for (int value = 0; value <= 4095; value++) {
            for (int[] positions : new int[][] {{0, 0}, {0, 31}, {1, 2}, {15, 16}, {30, 31}}) {
                int first = positions[0];
                int second = positions[1];
                boolean bitA = ((value >>> first) & 1) != 0;
                boolean bitB = ((value >>> second) & 1) != 0;
                int expected = bitA == bitB ? value : value ^ (1 << first) ^ (1 << second);
                assertThat(BitSwap.bitSwap(value, first, second)).isEqualTo(expected);
            }
        }
    }

    @Test
    void rejectsNegativeAndOutOfRangeBitPositions() {
        for (int invalid : new int[] {-1, 32, Integer.MIN_VALUE, Integer.MAX_VALUE}) {
            assertThatThrownBy(() -> BitSwap.bitSwap(0, invalid, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Bit positions must be between 0 and 31");
            assertThatThrownBy(() -> BitSwap.bitSwap(0, 0, invalid))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Bit positions must be between 0 and 31");
        }
    }
}
