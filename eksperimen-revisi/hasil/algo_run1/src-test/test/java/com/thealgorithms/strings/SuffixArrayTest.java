package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SuffixArrayTest {
    @Test
    void ordersSuffixesLexicographically() {
        assertThat(SuffixArray.buildSuffixArray("banana")).containsExactly(5, 3, 1, 0, 4, 2);
        assertThat(SuffixArray.buildSuffixArray("")).isEmpty();
        assertThat(SuffixArray.buildSuffixArray("a")).containsExactly(0);
        assertThat(SuffixArray.buildSuffixArray("aaaa")).containsExactly(3, 2, 1, 0);
    }
}
