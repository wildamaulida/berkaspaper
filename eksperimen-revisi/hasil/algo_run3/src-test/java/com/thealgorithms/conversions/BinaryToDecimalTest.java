package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class BinaryToDecimalTest {

    @Test
    void convertsNumericAndSignedStringRepresentations() {
        assertThat(BinaryToDecimal.binaryToDecimal(110101)).isEqualTo(53);
        assertThat(BinaryToDecimal.binaryStringToDecimal("100000")).isEqualTo(32);
        assertThat(BinaryToDecimal.binaryStringToDecimal("-101")).isEqualTo(-5);
        assertThat(BinaryToDecimal.binaryToDecimal(0)).isZero();
    }

    @Test
    void rejectsNonBinaryDigits() {
        assertThatThrownBy(() -> BinaryToDecimal.binaryToDecimal(102)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> BinaryToDecimal.binaryStringToDecimal("10a1")).isInstanceOf(IllegalArgumentException.class);
    }
}
