package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class BcdConversionTest {
    @Test
    void convertsBothDirectionsAndHandlesZeroAndMaximum() {
        assertThat(BcdConversion.bcdToDecimal(0x1234)).isEqualTo(1234);
        assertThat(BcdConversion.decimalToBcd(1234)).isEqualTo(0x1234);
        assertThat(BcdConversion.bcdToDecimal(0)).isZero();
        assertThat(BcdConversion.decimalToBcd(0)).isZero();
        assertThat(BcdConversion.decimalToBcd(9999)).isEqualTo(0x9999);
    }

    @Test
    void rejectsInvalidDigitsAndOutOfRangeDecimalValues() {
        assertThatIllegalArgumentException().isThrownBy(() -> BcdConversion.bcdToDecimal(0x1A));
        assertThatIllegalArgumentException().isThrownBy(() -> BcdConversion.decimalToBcd(-1));
        assertThatIllegalArgumentException().isThrownBy(() -> BcdConversion.decimalToBcd(10000));
    }
}
