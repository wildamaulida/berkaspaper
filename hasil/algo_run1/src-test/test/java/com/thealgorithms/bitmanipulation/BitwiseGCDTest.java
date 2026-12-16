package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigInteger;
import org.junit.jupiter.api.Test;

class BitwiseGCDTest {
    @Test
    void computesScalarArrayAndBigIntegerGcds() {
        assertThat(BitwiseGCD.gcd(48L, 18L)).isEqualTo(6);
        assertThat(BitwiseGCD.gcd(-48L, 18L)).isEqualTo(6);
        assertThat(BitwiseGCD.gcd(0L, -18L)).isEqualTo(18);
        assertThat(BitwiseGCD.gcd(48, 18)).isEqualTo(6);
        assertThat(BitwiseGCD.gcd(12L, 18L, 24L)).isEqualTo(6);
        assertThat(BitwiseGCD.gcd(7L, 11L, 13L)).isEqualTo(1);
        assertThat(BitwiseGCD.gcd((long[]) null)).isZero();
        assertThat(BitwiseGCD.gcd()).isZero();
        assertThat(BitwiseGCD.gcdBig(-48L, 18L)).isEqualTo(BigInteger.valueOf(6));
        assertThat(BitwiseGCD.gcdBig(BigInteger.valueOf(-48), BigInteger.valueOf(18))).isEqualTo(BigInteger.valueOf(6));
        assertThat(BitwiseGCD.gcdBig(BigInteger.valueOf(Long.MIN_VALUE), BigInteger.ZERO))
            .isEqualTo(BigInteger.ONE.shiftLeft(63));
    }

    @Test
    void reportsUnrepresentableAndNullGcdInputs() {
        assertThatThrownBy(() -> BitwiseGCD.gcd(Long.MIN_VALUE, 0L)).isInstanceOf(ArithmeticException.class);
        assertThatThrownBy(() -> BitwiseGCD.gcd(Long.MIN_VALUE, Long.MIN_VALUE))
            .isInstanceOf(ArithmeticException.class);
        assertThatNullPointerException().isThrownBy(() -> BitwiseGCD.gcdBig(null, BigInteger.ONE));
        assertThatNullPointerException().isThrownBy(() -> BitwiseGCD.gcdBig(BigInteger.ONE, null));
    }
}
