package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class GrayCodeConversionTest {
    @Test
    void convertsBinaryValuesToGrayCodeAndBack() {
        assertThat(GrayCodeConversion.binaryToGray(0)).isZero();
        assertThat(GrayCodeConversion.binaryToGray(7)).isEqualTo(4);
        assertThat(GrayCodeConversion.grayToBinary(4)).isEqualTo(7);
        assertThat(GrayCodeConversion.grayToBinary(0)).isZero();
    }

    @Test
    void roundTripsASequenceOfNonnegativeValues() {
        for (int binary = 0; binary <= 255; binary++) {
            assertThat(GrayCodeConversion.grayToBinary(GrayCodeConversion.binaryToGray(binary))).isEqualTo(binary);
        }
    }
}
