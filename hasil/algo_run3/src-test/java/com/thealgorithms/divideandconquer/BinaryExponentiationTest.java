package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class BinaryExponentiationTest {
    @Test
    void calculatesPowersRecursivelyAndIteratively() {
        BinaryExponentiation exponentiation = new BinaryExponentiation();

        assertThat(BinaryExponentiation.calculatePower(3, 5)).isEqualTo(243);
        assertThat(BinaryExponentiation.calculatePower(-2, 4)).isEqualTo(16);
        assertThat(BinaryExponentiation.calculatePower(7, 0)).isEqualTo(1);
        assertThat(exponentiation.power(3, 5)).isEqualTo(243);
        assertThat(exponentiation.power(-2, 4)).isEqualTo(16);
        assertThat(exponentiation.power(7, 0)).isEqualTo(1);
    }

    @Test
    @Tag("suspected-bug")
    void rejectsNegativeExponent() {
        assertThatThrownBy(() -> BinaryExponentiation.calculatePower(2, -1)).isInstanceOf(IllegalArgumentException.class);
    }
}
