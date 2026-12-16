package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class RotationTest {
    @Test
    void rotatesStringsAndArraysByMovingPrefixToEnd() {
        assertThat(Rotation.rotation("abcdef", 2)).isEqualTo("cdefab");
        assertThat(Rotation.rotation("abcdef", 0)).isEqualTo("abcdef");
        assertThat(Rotation.rotation("abcdef", 6)).isEqualTo("abcdef");

        char[] values = "abcdef".toCharArray();
        Rotation.rotation(values, 2);
        assertThat(values).containsExactly('c', 'd', 'e', 'f', 'a', 'b');
    }

    @Test
    void reverseHandlesSingleAndEmptyRanges() {
        char[] values = "abc".toCharArray();
        Rotation.reverse(values, 0, 2);
        assertThat(values).containsExactly('c', 'b', 'a');
        Rotation.reverse(values, 1, 1);
        assertThat(values).containsExactly('c', 'b', 'a');
    }
}
