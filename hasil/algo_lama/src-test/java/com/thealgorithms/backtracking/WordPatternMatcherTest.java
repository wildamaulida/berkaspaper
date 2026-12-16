package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

class WordPatternMatcherTest {
    @Test
    @Timeout(2)
    void matchesBijectionsAndRejectsInconsistentOrReusedMappings() {
        assertThat(WordPatternMatcher.matchWordPattern("abab", "redblueredblue")).isTrue();
        assertThat(WordPatternMatcher.matchWordPattern("aaaa", "xyzxyzxyzxyz")).isTrue();
        assertThat(WordPatternMatcher.matchWordPattern("aabb", "JavaPythonPythonJava")).isFalse();
        assertThat(WordPatternMatcher.matchWordPattern("ab", "aa")).isFalse();
        assertThat(WordPatternMatcher.matchWordPattern("ab", "redblue")).isTrue();
    }

    @Test
    @Timeout(2)
    void handlesEmptyInputsAndPrefixBacktracking() {
        assertThat(WordPatternMatcher.matchWordPattern("", "")).isTrue();
        assertThat(WordPatternMatcher.matchWordPattern("", "text")).isFalse();
        assertThat(WordPatternMatcher.matchWordPattern("ab", "redblue")).isTrue();
        assertThat(WordPatternMatcher.matchWordPattern("aba", "redbluered")).isTrue();
    }
}
