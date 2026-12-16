package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigInteger;
import org.junit.jupiter.api.Test;

class BitwiseGCDTest {
    @Test
    void computesBinaryGcdForPositiveAndNegativeInputs() {
        assertThat(BitwiseGCD.gcd(48L, 18L)).isEqualTo(6L);
        assertThat(BitwiseGCD.gcd(-48L, 18L)).isEqualTo(6L);
        assertThat(BitwiseGCD.gcd(0L, -18L)).isEqualTo(18L);
        assertThat(BitwiseGCD.gcd(-7L, 0L)).isEqualTo(7L);
    }

    @Test
    void computesGcdForArraysAndShortCircuitsAtOne() {
        assertThat(BitwiseGCD.gcd()).isZero();
        assertThat(BitwiseGCD.gcd((long[]) null)).isZero();
        assertThat(BitwiseGCD.gcd(0L, 12L, 18L)).isEqualTo(6L);
        assertThat(BitwiseGCD.gcd(25L, 15L, 2L, 9L)).isEqualTo(1L);
    }

    @Test
    void providesExactBigIntegerResultsAndConvenienceOverloads() {
        BigInteger expected = BigInteger.ONE.shiftLeft(63);
        assertThat(BitwiseGCD.gcdBig(Long.MIN_VALUE, 0L)).isEqualTo(expected);
        assertThat(BitwiseGCD.gcdBig(BigInteger.valueOf(-54), BigInteger.valueOf(24))).isEqualTo(BigInteger.valueOf(6));
        assertThat(BitwiseGCD.gcd(42, 30)).isEqualTo(6);
        assertThat(BitwiseGCD.gcd(Long.MIN_VALUE, 6L)).isEqualTo(2L);
    }

    @Test
    void rejectsUnrepresentableLongGcdAndNullBigIntegerArguments() {
        assertThatThrownBy(() -> BitwiseGCD.gcd(Long.MIN_VALUE, 0L)).isInstanceOf(ArithmeticException.class);
        assertThatThrownBy(() -> BitwiseGCD.gcdBig(null, BigInteger.ONE)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> BitwiseGCD.gcdBig(BigInteger.ONE, null)).isInstanceOf(NullPointerException.class);
    }
}
