package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class AnagramsTest {
    @Test
    void allImplementationsNormalizePunctuationAndCase() {
        assertThat(Anagrams.areAnagramsBySorting("Dormitory!", "Dirty room")).isTrue();
        assertThat(Anagrams.areAnagramsByCountingChars("Listen", "Silent")).isTrue();
        assertThat(Anagrams.areAnagramsByCountingCharsSingleArray("aab", "aba")).isTrue();
        assertThat(Anagrams.areAnagramsUsingHashMap("Debit card", "Bad credit")).isTrue();
        assertThat(Anagrams.areAnagramsBySingleFreqArray("Conversation", "Voices rant on")).isTrue();
    }

    @Test
    void detectsDifferentCharacterFrequenciesAndEmptyNormalizedInputs() {
        assertThat(Anagrams.areAnagramsBySorting("ab", "a")).isFalse();
        assertThat(Anagrams.areAnagramsByCountingChars("aab", "abb")).isFalse();
        assertThat(Anagrams.areAnagramsByCountingCharsSingleArray("ab", "ac")).isFalse();
        assertThat(Anagrams.areAnagramsUsingHashMap("ab", "ac")).isFalse();
        assertThat(Anagrams.areAnagramsBySingleFreqArray("ab", "ac")).isFalse();
        assertThat(Anagrams.areAnagramsBySorting("!?", "")).isTrue();
    }
}
