package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class LengthOfLastWordTest {
    private final LengthOfLastWord algorithm = new LengthOfLastWord();

    @Test
    void countsLastNonSpaceRunIncludingZeroOneAndTwoCharacters() {
        assertThat(algorithm.lengthOfLastWord("")).isZero();
        assertThat(algorithm.lengthOfLastWord("   ")).isZero();
        assertThat(algorithm.lengthOfLastWord("x")).isEqualTo(1);
        assertThat(algorithm.lengthOfLastWord("go")).isEqualTo(2);
        assertThat(algorithm.lengthOfLastWord("  fly me   to   the moon  ")).isEqualTo(4);
        assertThat(algorithm.lengthOfLastWord("😀 ")).isEqualTo(2);
    }

    @Test
    void nullThrowsTheDocumentedNullPointerException() {
        assertThatThrownBy(() -> algorithm.lengthOfLastWord(null)).isInstanceOf(NullPointerException.class);
    }
}
