package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class UnitConversionsTest {

    @Test
    void preconfiguredTemperatureConversionsSupportInverseAndComposition() {
        assertThat(UnitConversions.TEMPERATURE.convert("Kelvin", "Celsius", 273.15)).isEqualTo(0.0);
        assertThat(UnitConversions.TEMPERATURE.convert("Fahrenheit", "Celsius", 212))
            .isCloseTo(100.0, org.assertj.core.data.Offset.offset(1e-12));
        assertThat(UnitConversions.TEMPERATURE.convert("Celsius", "Kelvin", 0)).isEqualTo(273.15);
        assertThat(UnitConversions.TEMPERATURE.convert("Réaumur", "Fahrenheit", 80))
            .isCloseTo(212.0, org.assertj.core.data.Offset.offset(1e-12));
    }
}
