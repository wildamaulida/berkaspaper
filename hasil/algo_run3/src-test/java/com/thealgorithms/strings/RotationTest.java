package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class RotationTest {

    @Test
    void rotatesStringsAndArraysLeft() {
        assertThat(Rotation.rotation("abcdef", 2)).isEqualTo("cdefab");
        char[] chars = "abcdef".toCharArray();
        Rotation.rotation(chars, 2);
        assertThat(chars).containsExactly('c', 'd', 'e', 'f', 'a', 'b');
    }

    @Test
    void reversesInclusiveRangeAndHandlesZeroRotation() {
        char[] chars = "abcd".toCharArray();
        Rotation.reverse(chars, 1, 2);
        assertThat(chars).containsExactly('a', 'c', 'b', 'd');
        assertThat(Rotation.rotation("abc", 0)).isEqualTo("abc");
    }
}
