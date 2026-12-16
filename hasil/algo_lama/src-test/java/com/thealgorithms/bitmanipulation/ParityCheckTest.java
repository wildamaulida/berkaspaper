package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class ParityCheckTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4095, 1 << 30, Integer.MAX_VALUE})
    void matchesJdkBitCountForNonNegativeNumbers(int value) {
        assertThat(ParityCheck.checkParity(value)).isEqualTo((Integer.bitCount(value) & 1) == 0);
    }

    @Test
    void exhaustivelyChecksNonNegativeSmallDomain() {
        for (int value = 0; value <= 4095; value++) {
            assertThat(ParityCheck.checkParity(value)).isEqualTo((Integer.bitCount(value) & 1) == 0);
        }
    }

    @Test
    @Tag("suspected-bug")
    void negativeParityShouldCountTheTwosComplementBits() {
        for (int value : new int[] {-1, -2, -3, Integer.MIN_VALUE}) {
            assertThat(ParityCheck.checkParity(value)).isEqualTo((Integer.bitCount(value) & 1) == 0);
        }
    }
}
