package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class DecimalToBinaryTest {
    @Test
    void convertsPositiveNumbersUsingBothImplementations() {
        assertThat(DecimalToBinary.convertUsingConventionalAlgorithm(13)).isEqualTo(1101);
        assertThat(DecimalToBinary.convertUsingBitwiseAlgorithm(13)).isEqualTo(1101);
        assertThat(DecimalToBinary.convertUsingConventionalAlgorithm(0)).isZero();
        assertThat(DecimalToBinary.convertUsingBitwiseAlgorithm(0)).isZero();
    }
}
