package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import org.junit.jupiter.api.Test;

class AnyBaseToDecimalTest {
    @Test
    void convertsSupportedRadices() {
        assertThat(AnyBaseToDecimal.convertToDecimal("101101", 2)).isEqualTo(45);
        assertThat(AnyBaseToDecimal.convertToDecimal("2F", 16)).isEqualTo(47);
        assertThat(AnyBaseToDecimal.convertToDecimal("0", 10)).isZero();
    }

    @Test
    void rejectsInvalidDigitsAndCharacters() {
        assertThatExceptionOfType(NumberFormatException.class).isThrownBy(() -> AnyBaseToDecimal.convertToDecimal("2", 2));
        assertThatExceptionOfType(NumberFormatException.class).isThrownBy(() -> AnyBaseToDecimal.convertToDecimal("a", 16));
    }
}
