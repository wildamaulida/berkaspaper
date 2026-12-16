package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

final class UnitConversionsTest {
    @Test
    void shouldConvertPreconfiguredTemperatureUnitsDirectlyAndTransitively() {
        assertThat(UnitConversions.TEMPERATURE.convert("Celsius", "Fahrenheit", 100.0))
            .isCloseTo(212.0, org.assertj.core.data.Offset.offset(1e-10));
        assertThat(UnitConversions.TEMPERATURE.convert("Kelvin", "Celsius", 273.15)).isCloseTo(0.0, org.assertj.core.data.Offset.offset(1e-12));
        assertThat(UnitConversions.TEMPERATURE.convert("Fahrenheit", "Kelvin", 32.0)).isCloseTo(273.15, org.assertj.core.data.Offset.offset(1e-12));
        assertThat(UnitConversions.TEMPERATURE.availableUnits())
            .contains("Celsius", "Fahrenheit", "Kelvin", "Delisle", "Rankine");
    }
}
