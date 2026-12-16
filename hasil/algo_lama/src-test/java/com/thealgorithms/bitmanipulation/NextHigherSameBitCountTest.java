package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class NextHigherSameBitCountTest {
    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 5, 7, 15, 31, 255, 4095})
    void findsNextIntegerWithEqualJdkBitCount(int value) {
        assertThat(NextHigherSameBitCount.nextHigherSameBitCount(value)).isEqualTo(nextBySearch(value));
    }

    @Test
    void checksEveryPositiveSmallValueAgainstSearchOracle() {
        for (int value = 1; value <= 4095; value++) {
            assertThat(NextHigherSameBitCount.nextHigherSameBitCount(value)).isEqualTo(nextBySearch(value));
        }
    }

    @Test
    void zeroHasNoIsolatedSetBitAndCurrentlyThrowsOnDivision() {
        assertThatThrownBy(() -> NextHigherSameBitCount.nextHigherSameBitCount(0))
            .isInstanceOf(ArithmeticException.class);
    }

    @Test
    @Tag("suspected-bug")
    void fullWidthInputShouldNotReturnANumberWithDifferentBitCount() {
        int result = NextHigherSameBitCount.nextHigherSameBitCount(Integer.MAX_VALUE);
        assertThat(result).isPositive();
        assertThat(Integer.bitCount(result)).isEqualTo(Integer.bitCount(Integer.MAX_VALUE));
    }

    private static int nextBySearch(int value) {
        int bitCount = Integer.bitCount(value);
        for (int candidate = value + 1; candidate > 0; candidate++) {
            if (Integer.bitCount(candidate) == bitCount) {
                return candidate;
            }
        }
        throw new AssertionError("No greater positive int with the same bit count");
    }
}
