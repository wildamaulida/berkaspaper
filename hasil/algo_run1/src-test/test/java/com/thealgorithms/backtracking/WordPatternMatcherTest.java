package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class WordPatternMatcherTest {
    @Test
    void matchesRepeatedSymbolsToRepeatedDistinctSubstrings() {
        assertThat(WordPatternMatcher.matchWordPattern("abab", "redblueredblue")).isTrue();
        assertThat(WordPatternMatcher.matchWordPattern("aaaa", "catcatcatcat")).isTrue();
        assertThat(WordPatternMatcher.matchWordPattern("", "")).isTrue();
    }

    @Test
    void rejectsConflictingMappingsAndUnequalLengths() {
        assertThat(WordPatternMatcher.matchWordPattern("aabb", "redbluebluered")).isFalse();
        assertThat(WordPatternMatcher.matchWordPattern("aa", "redblue")).isFalse();
        assertThat(WordPatternMatcher.matchWordPattern("abc", "ab")).isFalse();
        assertThat(WordPatternMatcher.matchWordPattern("a", "")).isFalse();
    }
}
