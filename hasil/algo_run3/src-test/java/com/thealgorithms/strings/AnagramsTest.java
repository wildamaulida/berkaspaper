package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

import java.util.function.BiFunction;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;

class AnagramsTest {
    private static final Stream<BiFunction<String, String, Boolean>> CHECKERS =
        Stream.of(
            Anagrams::areAnagramsBySorting,
            Anagrams::areAnagramsByCountingChars,
            Anagrams::areAnagramsByCountingCharsSingleArray,
            Anagrams::areAnagramsUsingHashMap,
            Anagrams::areAnagramsBySingleFreqArray
        );

    @Test
    void allImplementationsCompareNormalizedLetterFrequencies() {
        assertAll(
            CHECKERS.map(checker -> () -> {
                assertThat(checker.apply("Dormitory!", "Dirty room")).isTrue();
                assertThat(checker.apply("aab", "abb")).isFalse();
                assertThat(checker.apply("", "!!!")).isTrue();
            })
        );
    }
}
