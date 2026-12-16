package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class RotationTest {
    @Test
    void rotatesStringsAndArraysForLengthsZeroOneAndTwo() {
        assertThat(Rotation.rotation("abcdef", 2)).isEqualTo("cdefab");
        assertThat(Rotation.rotation("ab", 0)).isEqualTo("ab");
        assertThat(Rotation.rotation("ab", 1)).isEqualTo("ba");
        assertThat(Rotation.rotation("", 0)).isEmpty();
        char[] chars = "abcdef".toCharArray();
        Rotation.rotation(chars, 2);
        assertThat(chars).containsExactly('c', 'd', 'e', 'f', 'a', 'b');
        char[] pair = {'a', 'b'};
        Rotation.rotation(pair, 1);
        assertThat(pair).containsExactly('b', 'a');
    }

    @Test
    void reverseRangeAndInvalidStringIndicesUseJdkExceptions() {
        char[] chars = "abc".toCharArray();
        Rotation.reverse(chars, 0, 2);
        assertThat(chars).containsExactly('c', 'b', 'a');
        assertThatThrownBy(() -> Rotation.rotation("ab", 3)).isInstanceOf(StringIndexOutOfBoundsException.class);
        assertThatThrownBy(() -> Rotation.rotation((String) null, 0)).isInstanceOf(NullPointerException.class);
    }

    @Test
    void mainRunsWithoutWritingToStandardStreams() {
        MainStreamAssertions.assertNoOutput(() -> Rotation.main(new String[0]));
    }
}
