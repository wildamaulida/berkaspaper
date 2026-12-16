package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class AnyBaseToDecimalTest {

    @Test
    void convertsDigitsInBasesThroughSixteen() {
        assertThat(AnyBaseToDecimal.convertToDecimal("101101", 2)).isEqualTo(45);
        assertThat(AnyBaseToDecimal.convertToDecimal("7B", 16)).isEqualTo(123);
        assertThat(AnyBaseToDecimal.convertToDecimal("777", 8)).isEqualTo(511);
    }

    @Test
    void rejectsDigitsOutsideTheRadixAndInvalidCharacters() {
        assertThatThrownBy(() -> AnyBaseToDecimal.convertToDecimal("102", 2)).isInstanceOf(NumberFormatException.class);
        assertThatThrownBy(() -> AnyBaseToDecimal.convertToDecimal("a", 16)).isInstanceOf(NumberFormatException.class);
        assertThatThrownBy(() -> AnyBaseToDecimal.convertToDecimal("2", 1)).isInstanceOf(NumberFormatException.class);
    }
}
