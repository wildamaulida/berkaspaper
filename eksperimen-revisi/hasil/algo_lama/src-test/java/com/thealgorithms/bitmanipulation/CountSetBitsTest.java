package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class CountSetBitsTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 7, 8, 15, 16, 31, 32, 255, 1024, 4095})
    void shouldMatchDifferentialOracle(int value) {
        int expected = 0;
        for (int number = 1; number <= value; number++) {
            expected += Integer.bitCount(number);
        }

        assertThat(CountSetBits.countSetBits(value)).isEqualTo(expected);
    }

    @Test
    void shouldMatchJdkBitCountThroughoutSmallDomain() {
        int cumulative = 0;
        for (int value : IntStream.rangeClosed(0, 4095).toArray()) {
            if (value > 0) {
                cumulative += Integer.bitCount(value);
            }
            assertThat(CountSetBits.countSetBits(value)).isEqualTo(cumulative);
            assertThat(CountSetBits.countSetBitsNaive(value)).isEqualTo(cumulative);
        }
    }

    @Test
    void shouldRejectNegativeInput() {
        assertThatThrownBy(() -> CountSetBits.countSetBits(-1))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Input must be non-negative");
        assertThatThrownBy(() -> CountSetBits.countSetBitsNaive(-1))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Input must be non-negative");
    }

    @Test
    void arithmeticAtLargeInputsMatchesA64BitOracleModuloIntWidth() {
        int value = 1_000_000_000;
        assertThat(CountSetBits.countSetBits(value)).isEqualTo((int) countSetBitsAsLong(value));
    }

    @Test
    @Tag("suspected-bug")
    void shouldTerminateForTheLargestSupportedNonNegativeInt() {
        assertTimeoutPreemptively(Duration.ofMillis(500), () -> CountSetBits.countSetBits(1 << 30));
    }

    private static long countSetBitsAsLong(int value) {
        if (value == 0) {
            return 0;
        }
        int highestBit = Integer.SIZE - 1 - Integer.numberOfLeadingZeros(value);
        long highestPower = 1L << highestBit;
        long completeRangeBits = highestBit * highestPower / 2;
        long highBitOccurrences = value - highestPower + 1;
        return completeRangeBits + highBitOccurrences + countSetBitsAsLong((int) (value - highestPower));
    }
}
