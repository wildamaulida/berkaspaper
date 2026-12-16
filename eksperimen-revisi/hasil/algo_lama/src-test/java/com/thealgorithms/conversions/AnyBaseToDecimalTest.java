package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

final class AnyBaseToDecimalTest {
    @Test
    void shouldMatchJdkRadixParsingForSupportedDigits() {
        for (int radix : new int[] {2, 8, 10, 16, 36}) {
            String value = Integer.toString(12345, radix).toUpperCase();
            assertThat(AnyBaseToDecimal.convertToDecimal(value, radix))
                .isEqualTo(Integer.parseInt(value, radix));
        }
    }

    @Test
    void shouldRejectInvalidCharactersAndDigitsWithExactMessages() {
        assertThatThrownBy(() -> AnyBaseToDecimal.convertToDecimal("1a", 16))
            .isInstanceOf(NumberFormatException.class)
            .hasMessage("invalid character:a");
        assertThatThrownBy(() -> AnyBaseToDecimal.convertToDecimal("2", 2))
            .isInstanceOf(NumberFormatException.class)
            .hasMessage("For input string: 2");
    }

    @Tag("suspected-bug")
    @Test
    void shouldRejectRadicesOutsideTheJdkSupportedRange() {
        assertThatThrownBy(() -> AnyBaseToDecimal.convertToDecimal("0", 1))
            .isInstanceOf(NumberFormatException.class);
    }

    @Test
    void shouldCharacterizeMissingRadixValidation() {
        assertThat(AnyBaseToDecimal.convertToDecimal("0", 1)).isZero();
    }
}
