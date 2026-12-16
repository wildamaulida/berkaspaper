package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

final class TemperatureConverterTest {
    @Test
    void shouldMatchReferencePointsAcrossTemperatureScales() {
        assertThat(TemperatureConverter.celsiusToFahrenheit(0.0)).isEqualTo(32.0);
        assertThat(TemperatureConverter.celsiusToKelvin(0.0)).isEqualTo(273.15);
        assertThat(TemperatureConverter.fahrenheitToCelsius(32.0)).isZero();
        assertThat(TemperatureConverter.fahrenheitToKelvin(32.0)).isEqualTo(273.15);
        assertThat(TemperatureConverter.kelvinToCelsius(273.15)).isZero();
        assertThat(TemperatureConverter.kelvinToFahrenheit(273.15)).isEqualTo(32.0);
    }

    @Test
    void shouldRoundTripFiniteTemperatures() {
        for (double celsius : new double[] {-273.15, -40.0, 0.0, 37.5, 100.0}) {
            assertThat(TemperatureConverter.fahrenheitToCelsius(TemperatureConverter.celsiusToFahrenheit(celsius)))
                .isCloseTo(celsius, org.assertj.core.data.Offset.offset(1e-12));
            assertThat(TemperatureConverter.kelvinToCelsius(TemperatureConverter.celsiusToKelvin(celsius)))
                .isCloseTo(celsius, org.assertj.core.data.Offset.offset(1e-12));
        }
    }
}
