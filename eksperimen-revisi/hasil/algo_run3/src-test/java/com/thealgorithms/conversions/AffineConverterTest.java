package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class AffineConverterTest {

    @Test
    void convertsInvertsAndComposesAffineFunctions() {
        AffineConverter celsiusToFahrenheit = new AffineConverter(9.0 / 5.0, 32.0);
        assertThat(celsiusToFahrenheit.convert(100)).isEqualTo(212.0);
        assertThat(celsiusToFahrenheit.invert().convert(212)).isEqualTo(100.0);
        assertThat(new AffineConverter(2, 3).compose(new AffineConverter(4, 5)).convert(2)).isEqualTo(29.0);
    }

    @Test
    void rejectsNanParameters() {
        assertThatThrownBy(() -> new AffineConverter(Double.NaN, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new AffineConverter(1, Double.NaN)).isInstanceOf(IllegalArgumentException.class);
    }
}
