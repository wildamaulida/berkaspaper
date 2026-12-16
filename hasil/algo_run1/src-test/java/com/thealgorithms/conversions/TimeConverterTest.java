package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class TimeConverterTest {
    @Test
    void convertsUnitsCaseInsensitivelyAndRoundsToThreePlaces() {
        assertThat(TimeConverter.convertTime(2, "hours", "minutes")).isEqualTo(120);
        assertThat(TimeConverter.convertTime(1, "days", "hours")).isEqualTo(24);
        assertThat(TimeConverter.convertTime(1, "seconds", "minutes")).isEqualTo(0.017);
        assertThat(TimeConverter.convertTime(0, "WEEKS", "seconds")).isZero();
    }

    @Test
    void rejectsNegativeValuesNullUnitsAndUnknownUnits() {
        assertThatIllegalArgumentException().isThrownBy(() -> TimeConverter.convertTime(-1, "seconds", "minutes"));
        assertThatIllegalArgumentException().isThrownBy(() -> TimeConverter.convertTime(1, null, "minutes"));
        assertThatIllegalArgumentException().isThrownBy(() -> TimeConverter.convertTime(1, "fortnight", "minutes"));
    }
}
