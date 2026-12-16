package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class Xs3ConversionTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 9, 10, 123, 1234, 4095})
    void decimalAndPackedExcessThreeConversionsRoundTrip(int value) {
        int packed = toPackedXs3(value);
        assertThat(Xs3Conversion.binaryToXs3(value)).isEqualTo(packed);
        assertThat(Xs3Conversion.xs3ToBinary(packed)).isEqualTo(value);
    }

    @Test
    void exhaustivelyChecksSmallDecimalAndValidPackedInputs() {
        for (int value = 0; value <= 4095; value++) {
            int packed = toPackedXs3(value);
            assertThat(Xs3Conversion.binaryToXs3(value)).isEqualTo(packed);
            assertThat(Xs3Conversion.xs3ToBinary(packed)).isEqualTo(value);
        }
    }

    @Test
    void documentsCurrentHandlingOfNegativeInputs() {
        assertThat(Xs3Conversion.binaryToXs3(-1)).isZero();
        assertThat(Xs3Conversion.xs3ToBinary(-1)).isZero();
    }

    private static int toPackedXs3(int decimal) {
        int result = 0;
        int shift = 0;
        while (decimal > 0) {
            result |= ((decimal % 10) + 3) << (shift++ * 4);
            decimal /= 10;
        }
        return result;
    }
}
