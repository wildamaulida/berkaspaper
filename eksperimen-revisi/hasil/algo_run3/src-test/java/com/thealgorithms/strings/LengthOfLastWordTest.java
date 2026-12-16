package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LengthOfLastWordTest {

    @Test
    void measuresLastWordAfterTrailingSpaces() {
        LengthOfLastWord algorithm = new LengthOfLastWord();
        assertThat(algorithm.lengthOfLastWord("Hello World  ")).isEqualTo(5);
        assertThat(algorithm.lengthOfLastWord("   ")).isZero();
        assertThat(algorithm.lengthOfLastWord("")).isZero();
    }
}
