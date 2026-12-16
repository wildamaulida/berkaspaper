package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class OneBitDifferenceTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4095, -1, Integer.MIN_VALUE, Integer.MAX_VALUE})
    void matchesJdkBitCount(int first) {
        int second = first ^ 0x80000001;
        assertThat(OneBitDifference.differByOneBit(first, second))
            .isEqualTo(Integer.bitCount(first ^ second) == 1);
    }

    @Test
    void exhaustivelyChecksSmallSignedInputsAndSeveralPartners() {
        for (int first : BitManipulationTestSupport.smallIntDomain()) {
            for (int second : new int[] {first, first ^ 1, first ^ 2, first ^ Integer.MIN_VALUE, ~first}) {
                assertThat(OneBitDifference.differByOneBit(first, second))
                    .isEqualTo(Integer.bitCount(first ^ second) == 1);
            }
        }
    }
}
