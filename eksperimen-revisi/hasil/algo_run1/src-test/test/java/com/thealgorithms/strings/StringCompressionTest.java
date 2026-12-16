package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class StringCompressionTest {
    @Test
    void encodesRunsAndLeavesSingletonsWithoutCounts() {
        assertThat(StringCompression.compress("aabcccccaaa")).isEqualTo("a2bc5a3");
        assertThat(StringCompression.compress("abc")).isEqualTo("abc");
        assertThat(StringCompression.compress("zz")).isEqualTo("z2");
        assertThat(StringCompression.compress("")).isEmpty();
        assertThat(StringCompression.compress("x")).isEqualTo("x");
    }

    @Test
    void appendsCountsOnlyForRepeatedCharacters() {
        assertThat(StringCompression.appendCount("x", 1, 'y')).isEqualTo("xy");
        assertThat(StringCompression.appendCount("", 3, 'a')).isEqualTo("a3");
    }
}
