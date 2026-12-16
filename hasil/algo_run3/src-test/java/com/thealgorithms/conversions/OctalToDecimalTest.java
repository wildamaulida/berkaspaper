package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class OctalToDecimalTest {

    @Test
    void convertsOctalStringsAndLeadingZeros() {
        assertThat(OctalToDecimal.convertOctalToDecimal("17")).isEqualTo(15);
        assertThat(OctalToDecimal.convertOctalToDecimal("007")).isEqualTo(7);
        assertThat(OctalToDecimal.convertOctalToDecimal("0")).isZero();
    }

    @Test
    void rejectsEmptyAndNonOctalInput() {
        assertThatThrownBy(() -> OctalToDecimal.convertOctalToDecimal("")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OctalToDecimal.convertOctalToDecimal("18")).isInstanceOf(IllegalArgumentException.class);
    }
}
