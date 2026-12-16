package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class BinaryToHexadecimalTest {

    @Test
    void convertsBinaryDigitsAcrossHexDigitBoundaries() {
        assertThat(BinaryToHexadecimal.binToHex(0)).isEqualTo("0");
        assertThat(BinaryToHexadecimal.binToHex(10101111)).isEqualTo("AF");
        assertThat(BinaryToHexadecimal.binToHex(10000)).isEqualTo("10");
    }

    @Test
    void rejectsDigitsOtherThanZeroAndOne() {
        assertThatThrownBy(() -> BinaryToHexadecimal.binToHex(102)).isInstanceOf(IllegalArgumentException.class);
    }
}
