package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class GrayCodeConversionTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 7, 15, 255, 4095})
    void convertsBothDirectionsAgainstJdkBitOracle(int value) {
        int gray = value ^ (value >>> 1);
        assertThat(GrayCodeConversion.binaryToGray(value)).isEqualTo(gray);
        int expectedBinary = gray;
        for (int shift = 1; shift < Integer.SIZE; shift <<= 1) {
            expectedBinary ^= expectedBinary >>> shift;
        }
        assertThat(GrayCodeConversion.grayToBinary(gray)).isEqualTo(expectedBinary);
    }

    @Test
    void exhaustivelyRoundTripsSmallNonNegativeValues() {
        for (int value = 0; value <= 4095; value++) {
            int gray = value ^ (value >>> 1);
            assertThat(GrayCodeConversion.binaryToGray(value)).isEqualTo(gray);
            assertThat(GrayCodeConversion.grayToBinary(gray)).isEqualTo(value);
        }
    }

    @Test
    @Tag("suspected-bug")
    void signedGrayValuesShouldDecodeAcrossTheFullIntWidth() {
        for (int gray : new int[] {Integer.MIN_VALUE, -1, -2, Integer.MAX_VALUE}) {
            int expected = gray;
            for (int shift = 1; shift < Integer.SIZE; shift <<= 1) {
                expected ^= expected >>> shift;
            }
            assertThat(GrayCodeConversion.grayToBinary(gray)).isEqualTo(expected);
        }
    }
}
