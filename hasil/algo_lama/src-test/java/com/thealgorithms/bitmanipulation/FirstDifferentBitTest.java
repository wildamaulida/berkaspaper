package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class FirstDifferentBitTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 7, 31, 32, 4095, -1, Integer.MIN_VALUE, Integer.MAX_VALUE})
    void matchesJdkTrailingZeroCount(int first) {
        int second = Integer.rotateLeft(first, 9) ^ 0x5A5A;
        assertThat(FirstDifferentBit.firstDifferentBit(first, second))
            .isEqualTo(Integer.numberOfTrailingZeros(first ^ second));
    }

    @Test
    void checksSmallDomainAgainstJdkOracleForSeveralPartners() {
        for (int first = 0; first <= 4095; first++) {
            for (int second : new int[] {0, 1, first, first ^ 1, first ^ 0x80000000, 4095 - first}) {
                assertThat(FirstDifferentBit.firstDifferentBit(first, second))
                    .isEqualTo(Integer.numberOfTrailingZeros(first ^ second));
            }
        }
    }
}
