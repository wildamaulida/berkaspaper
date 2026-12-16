package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class TimeConverterTest {

    @Test
    void convertsUnitsWithDocumentedMonthAndYearLengths() {
        assertThat(TimeConverter.convertTime(90, "minutes", "HOURS")).isEqualTo(1.5);
        assertThat(TimeConverter.convertTime(1, "months", "seconds")).isEqualTo(2_629_800.0);
        assertThat(TimeConverter.convertTime(1, "years", "days")).isEqualTo(365.25);
        assertThat(TimeConverter.convertTime(0, "weeks", "seconds")).isZero();
    }

    @Test
    void rejectsNegativeValuesAndUnsupportedUnits() {
        assertThatThrownBy(() -> TimeConverter.convertTime(-1, "seconds", "minutes")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> TimeConverter.convertTime(1, "fortnights", "days")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> TimeConverter.convertTime(1, null, "days")).isInstanceOf(IllegalArgumentException.class);
    }
}
