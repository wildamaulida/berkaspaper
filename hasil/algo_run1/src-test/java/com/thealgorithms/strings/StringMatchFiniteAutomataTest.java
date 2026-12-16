package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Set;
import org.junit.jupiter.api.Test;

class StringMatchFiniteAutomataTest {
    @Test
    void returnsSortedIndicesForOverlapsAndPrefixFallbacks() {
        assertThat(StringMatchFiniteAutomata.searchPattern("ababa", "aba")).isEqualTo(Set.of(0, 2));
        assertThat(StringMatchFiniteAutomata.searchPattern("aaab", "aab")).isEqualTo(Set.of(1));
        assertThat(StringMatchFiniteAutomata.searchPattern("abc", "xyz")).isEmpty();
    }
}
