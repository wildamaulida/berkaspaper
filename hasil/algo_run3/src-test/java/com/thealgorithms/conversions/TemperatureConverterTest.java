package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class TemperatureConverterTest {

    @Test
    void convertsBetweenCelsiusFahrenheitAndKelvin() {
        assertThat(TemperatureConverter.celsiusToFahrenheit(0)).isEqualTo(32.0);
        assertThat(TemperatureConverter.celsiusToKelvin(0)).isEqualTo(273.15);
        assertThat(TemperatureConverter.fahrenheitToCelsius(32)).isEqualTo(0.0);
        assertThat(TemperatureConverter.kelvinToFahrenheit(273.15)).isEqualTo(32.0);
        assertThat(TemperatureConverter.fahrenheitToKelvin(-40))
            .isCloseTo(233.15, org.assertj.core.data.Offset.offset(1e-12));
        assertThat(TemperatureConverter.kelvinToCelsius(0)).isEqualTo(-273.15);
    }
}
