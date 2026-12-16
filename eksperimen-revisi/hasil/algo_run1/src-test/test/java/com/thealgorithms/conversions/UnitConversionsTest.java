package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

class UnitConversionsTest {
    @Test
    void convertsConfiguredTemperatureScalesAndListsUnits() {
        assertThat(UnitConversions.TEMPERATURE.convert("Celsius", "Fahrenheit", 100))
            .isCloseTo(212, org.assertj.core.data.Offset.offset(1e-10));
        assertThat(UnitConversions.TEMPERATURE.convert("Kelvin", "Fahrenheit", 273.15))
            .isCloseTo(32, org.assertj.core.data.Offset.offset(1e-10));
        assertThat(UnitConversions.TEMPERATURE.convert("Delisle", "Celsius", 0)).isEqualTo(100);
        assertThat(UnitConversions.TEMPERATURE.availableUnits()).contains("Celsius", "Kelvin", "Rankine", "Delisle");
    }

    @Test
    void rejectsSameAndUnsupportedUnits() {
        assertThatIllegalArgumentException().isThrownBy(() -> UnitConversions.TEMPERATURE.convert("Celsius", "Celsius", 1));
        assertThatExceptionOfType(NoSuchElementException.class)
            .isThrownBy(() -> UnitConversions.TEMPERATURE.convert("Celsius", "widgets", 1));
    }
}
