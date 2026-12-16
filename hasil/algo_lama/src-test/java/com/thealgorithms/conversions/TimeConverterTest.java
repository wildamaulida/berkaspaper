package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

final class TimeConverterTest {
    @Test
    void shouldConvertUnitsInBothDirectionsAndIgnoreUnitCase() {
        assertThat(TimeConverter.convertTime(1.0, "hours", "minutes")).isEqualTo(60.0);
        assertThat(TimeConverter.convertTime(90.0, "minutes", "hours")).isEqualTo(1.5);
        assertThat(TimeConverter.convertTime(1.0, "YEARS", "days")).isEqualTo(365.25);
        assertThat(TimeConverter.convertTime(1.0, "months", "days")).isEqualTo(30.438);
        assertThat(TimeConverter.convertTime(0.0, "seconds", "weeks")).isZero();
    }

    @Test
    void shouldRejectNegativeValuesNullUnitsAndUnknownUnits() {
        assertThatThrownBy(() -> TimeConverter.convertTime(-1.0, "seconds", "minutes"))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("timeValue must be a non-negative number.");
        assertThatThrownBy(() -> TimeConverter.convertTime(1.0, null, "minutes"))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Unit cannot be null.");
        assertThatThrownBy(() -> TimeConverter.convertTime(1.0, "fortnights", "minutes"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageStartingWith("Invalid unit 'fortnights'. Supported units are: ");
    }
}
