package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class BcdConversionTest {
    @Test
    void convertsBetweenDecimalAndBcd() {
        assertThat(BcdConversion.bcdToDecimal(0x1234)).isEqualTo(1234);
        assertThat(BcdConversion.decimalToBcd(1234)).isEqualTo(0x1234);
    }

    @Test
    void convertsZeroAndLeadingZeroDigits() {
        assertThat(BcdConversion.bcdToDecimal(0x0007)).isEqualTo(7);
        assertThat(BcdConversion.decimalToBcd(0)).isZero();
    }

    @Test
    void rejectsInvalidBcdDigitsAndOutOfRangeDecimalValues() {
        assertThatThrownBy(() -> BcdConversion.bcdToDecimal(0x1A))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> BcdConversion.decimalToBcd(-1))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> BcdConversion.decimalToBcd(10_000))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @Tag("suspected-bug")
    void rejectsNegativeBcdValues() {
        assertThatThrownBy(() -> BcdConversion.bcdToDecimal(-1)).isInstanceOf(IllegalArgumentException.class);
    }
}
