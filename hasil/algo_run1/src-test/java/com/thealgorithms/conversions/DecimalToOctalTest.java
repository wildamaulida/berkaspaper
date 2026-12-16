package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class DecimalToOctalTest {
    @Test
    void convertsZeroAndPositiveDecimals() {
        assertThat(DecimalToOctal.convertToOctal(0)).isZero();
        assertThat(DecimalToOctal.convertToOctal(83)).isEqualTo(123);
    }

    @Test
    void rejectsNegativeDecimalValues() {
        assertThatIllegalArgumentException().isThrownBy(() -> DecimalToOctal.convertToOctal(-1));
    }
}
