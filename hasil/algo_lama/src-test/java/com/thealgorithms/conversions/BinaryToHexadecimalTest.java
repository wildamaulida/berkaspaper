package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

final class BinaryToHexadecimalTest {
    @Test
    void shouldConvertBinaryDigitsToHexadecimal() {
        assertThat(BinaryToHexadecimal.binToHex(0)).isEqualTo("0");
        assertThat(BinaryToHexadecimal.binToHex(101010)).isEqualTo("2A");
        assertThat(BinaryToHexadecimal.binToHex(11111111)).isEqualTo("FF");
        assertThat(BinaryToHexadecimal.binToHex(100000000)).isEqualTo("100");
    }

    @Test
    void shouldRejectInvalidBinaryDigitsWithExactMessage() {
        assertThatThrownBy(() -> BinaryToHexadecimal.binToHex(102))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Incorrect binary digit: 2");
    }
}
