package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.function.BiFunction;
import org.junit.jupiter.api.Test;

class AnagramsTest {
    private static final List<BiFunction<String, String, Boolean>> CHECKS = List.of(
        Anagrams::areAnagramsBySorting,
        Anagrams::areAnagramsByCountingChars,
        Anagrams::areAnagramsByCountingCharsSingleArray,
        Anagrams::areAnagramsUsingHashMap,
        Anagrams::areAnagramsBySingleFreqArray);

    @Test
    void everyImplementationHandlesCanonicalAndNormalizedAnagrams() {
        for (BiFunction<String, String, Boolean> check : CHECKS) {
            assertThat(check.apply("Dormitory!", "dirty room")).isTrue();
            assertThat(check.apply("listen", "silent")).isTrue();
            assertThat(check.apply("aab", "abb")).isFalse();
            assertThat(check.apply("ab", "abc")).isFalse();
            assertThat(check.apply("", "!!!")).isTrue();
        }
    }

    @Test
    void countingImplementationsAgreeWithSortingForAsciiCorpus() {
        String[] inputs = {"abc", "bca", "aabb", "abab", "xy", ""};
        for (String left : inputs) {
            for (String right : inputs) {
                boolean expected = Anagrams.areAnagramsBySorting(left, right);
                for (BiFunction<String, String, Boolean> check : CHECKS) {
                    assertThat(check.apply(left, right)).isEqualTo(expected);
                }
            }
        }
    }
}
