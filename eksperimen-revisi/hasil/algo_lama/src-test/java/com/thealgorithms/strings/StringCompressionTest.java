package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class StringCompressionTest {
    @Test
    void compressesConsecutiveRunsAndHandlesLengthZeroOneAndTwo() {
        assertThat(StringCompression.compress("")).isEmpty();
        assertThat(StringCompression.compress("a")).isEqualTo("a");
        assertThat(StringCompression.compress("ab")).isEqualTo("ab");
        assertThat(StringCompression.compress("aa")).isEqualTo("a2");
        assertThat(StringCompression.compress("aaabbc")).isEqualTo("a3b2c");
        assertThat(StringCompression.compress("ééa")).isEqualTo("é2a");
    }

    @Test
    void appendCountUsesConciseSingleRunEncoding() {
        assertThat(StringCompression.appendCount("", 1, 'x')).isEqualTo("x");
        assertThat(StringCompression.appendCount("p", 2, 'x')).isEqualTo("px2");
    }
}
