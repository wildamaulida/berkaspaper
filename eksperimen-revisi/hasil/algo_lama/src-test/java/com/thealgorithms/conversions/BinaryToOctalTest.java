package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

final class BinaryToOctalTest {
    @Test
    void shouldConvertBinaryToOctalIncludingZeroAndUnevenGroups() {
        assertThat(BinaryToOctal.convertBinaryToOctal(0)).isEqualTo("0");
        assertThat(BinaryToOctal.convertBinaryToOctal(101010)).isEqualTo("52");
        assertThat(BinaryToOctal.convertBinaryToOctal(1)).isEqualTo("1");
    }

    @Test
    void shouldRejectNegativeAndNonBinaryInputsWithExactMessage() {
        assertThatThrownBy(() -> BinaryToOctal.convertBinaryToOctal(102))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Input is not a valid binary number.");
        assertThatThrownBy(() -> BinaryToOctal.convertBinaryToOctal(-1))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Input is not a valid binary number.");
    }
}
