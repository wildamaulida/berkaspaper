package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class BinaryToOctalTest {

    @Test
    void convertsBinaryGroupsToOctal() {
        assertThat(BinaryToOctal.convertBinaryToOctal(0)).isEqualTo("0");
        assertThat(BinaryToOctal.convertBinaryToOctal(110101)).isEqualTo("65");
        assertThat(BinaryToOctal.convertBinaryToOctal(1)).isEqualTo("1");
    }

    @Test
    void rejectsNonBinaryDigits() {
        assertThatThrownBy(() -> BinaryToOctal.convertBinaryToOctal(102)).isInstanceOf(IllegalArgumentException.class);
    }
}
