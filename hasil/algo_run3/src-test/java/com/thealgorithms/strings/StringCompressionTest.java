package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class StringCompressionTest {

    @Test
    void encodesConsecutiveRunsAndLeavesSingletonsUncounted() {
        assertThat(StringCompression.compress("aabcccccaaa")).isEqualTo("a2bc5a3");
        assertThat(StringCompression.compress("abc")).isEqualTo("abc");
        assertThat(StringCompression.compress("x")).isEqualTo("x");
        assertThat(StringCompression.compress("")).isEmpty();
    }

    @Test
    void appendsCountOnlyForRepeatedCharacter() {
        assertThat(StringCompression.appendCount("", 1, 'a')).isEqualTo("a");
        assertThat(StringCompression.appendCount("x", 3, 'b')).isEqualTo("xb3");
    }
}
