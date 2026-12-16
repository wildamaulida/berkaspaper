package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class DecimalToAnyBaseTest {

    @Test
    void convertsZeroAndDigitsAtRadixBoundaries() {
        assertThat(DecimalToAnyBase.convertToAnyBase(0, 2)).isEqualTo("0");
        assertThat(DecimalToAnyBase.convertToAnyBase(255, 16)).isEqualTo("FF");
        assertThat(DecimalToAnyBase.convertToAnyBase(35, 36)).isEqualTo("Z");
        assertThat(DecimalToAnyBase.convertToAnyBase(10, 2)).isEqualTo("1010");
    }

    @Test
    void rejectsBasesOutsideTheSupportedRange() {
        assertThatThrownBy(() -> DecimalToAnyBase.convertToAnyBase(1, 1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> DecimalToAnyBase.convertToAnyBase(1, 37)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @Tag("suspected-bug")
    void preservesTheSignWhenConvertingNegativeValues() {
        assertThat(DecimalToAnyBase.convertToAnyBase(-2, 2)).isEqualTo("-10");
    }
}
