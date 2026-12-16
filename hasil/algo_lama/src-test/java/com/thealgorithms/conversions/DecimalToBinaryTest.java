package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

final class DecimalToBinaryTest {
    @Test
    void shouldMatchBothAlgorithmsToJdkBinaryFormatting() {
        for (int value : new int[] {0, 1, 2, 13, 127, 255}) {
            int expected = Integer.parseInt(Integer.toString(value, 2));
            assertThat(DecimalToBinary.convertUsingConventionalAlgorithm(value)).isEqualTo(expected);
            assertThat(DecimalToBinary.convertUsingBitwiseAlgorithm(value)).isEqualTo(expected);
        }
    }

    @Test
    void shouldReturnZeroForNegativeValues() {
        assertThat(DecimalToBinary.convertUsingConventionalAlgorithm(-1)).isZero();
        assertThat(DecimalToBinary.convertUsingBitwiseAlgorithm(-1)).isZero();
    }
}
