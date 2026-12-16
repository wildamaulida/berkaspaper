package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigInteger;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class BitwiseGCDTest {
    @ParameterizedTest
    @ValueSource(longs = {0, 1, 2, 3, 4095, -1, -4095, Long.MIN_VALUE, Long.MAX_VALUE})
    void gcdMatchesBigIntegerOracle(long value) {
        long partner = value == Long.MIN_VALUE ? Long.MAX_VALUE : -value;
        BigInteger expected = BigInteger.valueOf(value).abs().gcd(BigInteger.valueOf(partner).abs());
        if (expected.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) <= 0) {
            assertThat(BitwiseGCD.gcd(value, partner)).isEqualTo(expected.longValueExact());
        } else {
            assertThatThrownBy(() -> BitwiseGCD.gcd(value, partner)).isInstanceOf(ArithmeticException.class);
        }
        assertThat(BitwiseGCD.gcdBig(value, partner)).isEqualTo(expected);
    }

    @Test
    void smallIntPairsMatchJdkBigIntegerGcd() {
        for (int value = 0; value <= 4095; value++) {
            for (int partner : new int[] {0, 1, value, -value, 4095 - value, Integer.MIN_VALUE}) {
                BigInteger expected = BigInteger.valueOf(value).gcd(BigInteger.valueOf(partner).abs());
                assertThat(BitwiseGCD.gcd((long) value, (long) partner)).isEqualTo(expected.longValueExact());
            }
        }
    }

    @Test
    void varargsAndIntegerOverloadsCoverEmptyAndOverflowBoundaries() {
        assertThat(BitwiseGCD.gcd()).isZero();
        assertThat(BitwiseGCD.gcd((long[]) null)).isZero();
        assertThat(BitwiseGCD.gcd(48L, -18L, 30L)).isEqualTo(6L);
        assertThat(BitwiseGCD.gcd(21L, 35L, 1L, 14L)).isEqualTo(1L);
        assertThat(BitwiseGCD.gcd(2L, Long.MIN_VALUE)).isEqualTo(2L);
        assertThat(BitwiseGCD.gcd(Integer.MIN_VALUE, 0)).isEqualTo(Integer.MIN_VALUE);
        assertThatThrownBy(() -> BitwiseGCD.gcd(Long.MIN_VALUE, 0L))
            .isInstanceOf(ArithmeticException.class)
            .hasMessage("Absolute value of Long.MIN_VALUE does not fit into signed long. Use gcdBig() for full-range support.");
        assertThatThrownBy(() -> BitwiseGCD.gcd(Long.MIN_VALUE, Long.MIN_VALUE))
            .isInstanceOf(ArithmeticException.class);
        assertThat(BitwiseGCD.gcdBig(Long.MIN_VALUE, 0L)).isEqualTo(BigInteger.ONE.shiftLeft(63));
        assertThatThrownBy(() -> BitwiseGCD.gcdBig((BigInteger) null, BigInteger.ONE))
            .isInstanceOf(NullPointerException.class).hasMessage("Arguments must not be null");
        assertThatThrownBy(() -> BitwiseGCD.gcdBig(BigInteger.ONE, null))
            .isInstanceOf(NullPointerException.class).hasMessage("Arguments must not be null");
    }
}
