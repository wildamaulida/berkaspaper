package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class Xs3ConversionTest {
    @Test
    void convertsDecimalDigitsToAndFromExcessThree() {
        assertThat(Xs3Conversion.binaryToXs3(1234)).isEqualTo(0x4567);
        assertThat(Xs3Conversion.xs3ToBinary(0x4567)).isEqualTo(1234);
        assertThat(Xs3Conversion.binaryToXs3(9)).isEqualTo(0xC);
        assertThat(Xs3Conversion.xs3ToBinary(0xC)).isEqualTo(9);
    }

    @Test
    void handlesZero() {
        assertThat(Xs3Conversion.binaryToXs3(0)).isZero();
        assertThat(Xs3Conversion.xs3ToBinary(0)).isZero();
    }
}
