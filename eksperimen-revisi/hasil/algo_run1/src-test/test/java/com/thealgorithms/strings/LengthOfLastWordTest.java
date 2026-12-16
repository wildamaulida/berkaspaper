package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;

import org.junit.jupiter.api.Test;

class LengthOfLastWordTest {
    @Test
    void ignoresTrailingSpacesAndHandlesMissingWord() {
        LengthOfLastWord subject = new LengthOfLastWord();
        assertThat(subject.lengthOfLastWord("hello world  ")).isEqualTo(5);
        assertThat(subject.lengthOfLastWord("   ")).isZero();
        assertThat(subject.lengthOfLastWord("")).isZero();
        assertThat(subject.lengthOfLastWord("one")).isEqualTo(3);
    }

    @Test
    void rejectsNull() {
        assertThatNullPointerException().isThrownBy(() -> new LengthOfLastWord().lengthOfLastWord(null));
    }
}
