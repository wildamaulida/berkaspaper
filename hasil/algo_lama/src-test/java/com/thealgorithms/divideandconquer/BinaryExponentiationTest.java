package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

final class BinaryExponentiationTest {
    @ParameterizedTest
    @CsvSource({"0, 0, 1", "5, 0, 1", "0, 4, 0", "2, 10, 1024", "-3, 5, -243", "2, 63, -9223372036854775808"})
    void shouldCalculatePowersForBoundariesAndRepresentativeValues(long base, long exponent, long expected) {
        assertThat(BinaryExponentiation.calculatePower(base, exponent)).isEqualTo(expected);
        assertThat(new BinaryExponentiation().power(base, exponent)).isEqualTo(expected);
    }

    @Test
    void shouldMatchRepeatedMultiplicationForSmallExponents() {
        for (long base = -4; base <= 4; base++) {
            long expected = 1;
            for (int exponent = 0; exponent <= 12; exponent++) {
                assertThat(BinaryExponentiation.calculatePower(base, exponent)).isEqualTo(expected);
                assertThat(new BinaryExponentiation().power(base, exponent)).isEqualTo(expected);
                expected *= base;
            }
        }
    }
}
