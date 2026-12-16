package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

final class BinaryToDecimalTest {
    @Test
    void shouldConvertBinaryNumbersAndStrings() {
        assertThat(BinaryToDecimal.binaryToDecimal(101101L)).isEqualTo(45L);
        assertThat(BinaryToDecimal.binaryStringToDecimal("101101")).isEqualTo(45L);
        assertThat(BinaryToDecimal.binaryStringToDecimal("-101")).isEqualTo(-5L);
        assertThat(BinaryToDecimal.binaryStringToDecimal("0")).isZero();
    }

    @Test
    void shouldRejectNonBinaryDigits() {
        assertThatThrownBy(() -> BinaryToDecimal.binaryToDecimal(102L))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Incorrect binary digit: 2");
        assertThatThrownBy(() -> BinaryToDecimal.binaryStringToDecimal("10x"))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Incorrect binary digit: x");
    }

    @Test
    void shouldRejectAnEmptyBinaryString() {
        assertThatThrownBy(() -> BinaryToDecimal.binaryStringToDecimal(""))
            .isInstanceOf(StringIndexOutOfBoundsException.class);
    }
}
