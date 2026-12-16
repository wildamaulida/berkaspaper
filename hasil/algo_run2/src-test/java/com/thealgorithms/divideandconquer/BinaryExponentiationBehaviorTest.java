package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class BinaryExponentiationBehaviorTest {

    @ParameterizedTest
    @CsvSource({"0, 0, 1", "7, 1, 7", "3, 5, 243", "-2, 4, 16", "10, 3, 1000"})
    void calculatesNonNegativePowers(long base, long exponent, long expected) {
        assertThat(BinaryExponentiation.calculatePower(base, exponent)).isEqualTo(expected);
        assertThat(new BinaryExponentiation().power(base, exponent)).isEqualTo(expected);
    }

    @Test
    void returnsOneForZeroExponentAndPreservesLongOverflow() {
        assertThat(BinaryExponentiation.calculatePower(Long.MIN_VALUE, 0)).isEqualTo(1);
        assertThat(new BinaryExponentiation().power(Long.MIN_VALUE, 0)).isEqualTo(1);
        assertThat(BinaryExponentiation.calculatePower(2, 63)).isEqualTo(Long.MIN_VALUE);
        assertThat(new BinaryExponentiation().power(2, 63)).isEqualTo(Long.MIN_VALUE);
    }
}
