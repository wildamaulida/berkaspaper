package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class BinaryToDecimalTest {
    @Test
    void convertsLongAndStringRepresentations() {
        assertThat(BinaryToDecimal.binaryToDecimal(110101)).isEqualTo(53);
        assertThat(BinaryToDecimal.binaryToDecimal(0)).isZero();
        assertThat(BinaryToDecimal.binaryStringToDecimal("-1011")).isEqualTo(-11);
        assertThat(BinaryToDecimal.binaryStringToDecimal("0")).isZero();
    }

    @Test
    void rejectsNonBinaryDigits() {
        assertThatIllegalArgumentException().isThrownBy(() -> BinaryToDecimal.binaryToDecimal(102));
        assertThatIllegalArgumentException().isThrownBy(() -> BinaryToDecimal.binaryStringToDecimal("10x"));
    }
}
