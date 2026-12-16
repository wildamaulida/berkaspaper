package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class AhoCorasickTest {
    @Test
    void findsOverlappingPatternsAndSuffixMatches() {
        assertThat(AhoCorasick.search("ushers", new String[] {"he", "she", "hers", "his"}))
            .containsEntry("he", List.of(2))
            .containsEntry("she", List.of(1))
            .containsEntry("hers", List.of(2))
            .containsEntry("his", List.of());
    }

    @Test
    void recordsRepeatedMatchesAndNoMatches() {
        assertThat(AhoCorasick.search("aaaa", new String[] {"aa", "b"}))
            .containsEntry("aa", List.of(0, 1, 2))
            .containsEntry("b", List.of());
        assertThat(AhoCorasick.search("", new String[0])).isEqualTo(Map.of());
    }
}
