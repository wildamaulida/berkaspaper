package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class WordPatternMatcherTest {
    @Test
    void matchesRepeatedAndDistinctPatternSymbolsBijectively() {
        assertThat(WordPatternMatcher.matchWordPattern("abab", "redblueredblue")).isTrue();
        assertThat(WordPatternMatcher.matchWordPattern("aaaa", "xyzxyzxyzxyz")).isTrue();
        assertThat(WordPatternMatcher.matchWordPattern("ab", "aa")).isFalse();
        assertThat(WordPatternMatcher.matchWordPattern("aabb", "redbluebluered")).isFalse();
    }

    @Test
    void handlesEmptyAndLengthMismatchCases() {
        assertThat(WordPatternMatcher.matchWordPattern("", "")).isTrue();
        assertThat(WordPatternMatcher.matchWordPattern("", "text")).isFalse();
        assertThat(WordPatternMatcher.matchWordPattern("a", "")).isFalse();
    }
}
