package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class GrayCodeConversionTest {
    @Test
    void convertsKnownValuesAndRoundTripsNonNegativeInputs() {
        assertThat(GrayCodeConversion.binaryToGray(7)).isEqualTo(4);
        assertThat(GrayCodeConversion.grayToBinary(4)).isEqualTo(7);
        assertThat(GrayCodeConversion.binaryToGray(0)).isZero();
        assertThat(GrayCodeConversion.grayToBinary(0)).isZero();
        for (int value = 0; value < 32; value++) {
            assertThat(GrayCodeConversion.grayToBinary(GrayCodeConversion.binaryToGray(value))).isEqualTo(value);
        }
    }
}
