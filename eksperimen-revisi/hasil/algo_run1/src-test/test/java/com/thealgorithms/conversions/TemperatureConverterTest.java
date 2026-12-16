package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class TemperatureConverterTest {
    @Test
    void convertsBetweenCelsiusFahrenheitAndKelvin() {
        assertThat(TemperatureConverter.celsiusToFahrenheit(0)).isEqualTo(32);
        assertThat(TemperatureConverter.celsiusToKelvin(0)).isEqualTo(273.15);
        assertThat(TemperatureConverter.fahrenheitToCelsius(32)).isZero();
        assertThat(TemperatureConverter.fahrenheitToKelvin(32)).isEqualTo(273.15);
        assertThat(TemperatureConverter.kelvinToCelsius(273.15)).isZero();
        assertThat(TemperatureConverter.kelvinToFahrenheit(273.15)).isEqualTo(32);
    }
}
