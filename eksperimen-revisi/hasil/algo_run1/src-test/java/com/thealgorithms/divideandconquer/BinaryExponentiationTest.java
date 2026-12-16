package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class BinaryExponentiationTest {

    private final BinaryExponentiation binaryExponentiation = new BinaryExponentiation();

    @ParameterizedTest
    @CsvSource({"2, 0, 1", "3, 4, 81", "5, 3, 125", "-2, 3, -8", "0, 5, 0"})
    void shouldCalculatePowerWhenExponentIsNonNegative(long base, long exponent, long expected) {
        long result = BinaryExponentiation.calculatePower(base, exponent);
        assertThat(result).isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource({"2, 0, 1", "3, 4, 81", "5, 3, 125", "-2, 4, 16", "0, 5, 0"})
    void shouldCalculatePowerIterativelyWhenExponentIsNonNegative(long base, long exponent, long expected) {
        assertThat(binaryExponentiation.power(base, exponent)).isEqualTo(expected);
    }

    @Test
    void shouldReturnOneForZeroToTheZeroPower() {
        assertThat(BinaryExponentiation.calculatePower(0, 0)).isEqualTo(1);
        assertThat(binaryExponentiation.power(0, 0)).isEqualTo(1);
    }
}
