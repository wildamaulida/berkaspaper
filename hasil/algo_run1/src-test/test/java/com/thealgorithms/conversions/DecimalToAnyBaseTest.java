package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class DecimalToAnyBaseTest {
    @Test
    void convertsZeroAndPositiveValuesAcrossRadices() {
        assertThat(DecimalToAnyBase.convertToAnyBase(0, 2)).isEqualTo("0");
        assertThat(DecimalToAnyBase.convertToAnyBase(255, 16)).isEqualTo("FF");
        assertThat(DecimalToAnyBase.convertToAnyBase(35, 36)).isEqualTo("Z");
    }

    @Test
    void rejectsUnsupportedBases() {
        assertThatIllegalArgumentException().isThrownBy(() -> DecimalToAnyBase.convertToAnyBase(1, 1));
        assertThatIllegalArgumentException().isThrownBy(() -> DecimalToAnyBase.convertToAnyBase(1, 37));
    }

    @Test
    @Tag("suspected-bug")
    void preservesExpectedNegativeNumberRepresentation() {
        assertThat(DecimalToAnyBase.convertToAnyBase(-255, 16)).isEqualTo("-FF");
    }
}
