package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class DecimalToOctalTest {

    @Test
    void convertsZeroAndPositiveValues() {
        assertThat(DecimalToOctal.convertToOctal(0)).isZero();
        assertThat(DecimalToOctal.convertToOctal(83)).isEqualTo(123);
    }

    @Test
    void rejectsNegativeDecimalValues() {
        assertThatThrownBy(() -> DecimalToOctal.convertToOctal(-1)).isInstanceOf(IllegalArgumentException.class);
    }
}
