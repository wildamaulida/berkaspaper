package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class AhoCorasickTest {
    @Test
    void findsOverlappingAndSuffixPatternsThroughPublicTrieAndFacade() {
        String[] patterns = {"he", "she", "his", "hers"};

        assertThat(AhoCorasick.search("ahishers", patterns))
            .containsExactlyInAnyOrderEntriesOf(Map.of("he", List.of(4), "she", List.of(3), "his", List.of(1), "hers", List.of(4)));
        assertThat(new AhoCorasick.Trie(new String[] {"a", "aa"}).searchIn("aaa"))
            .containsExactly(List.of(0, 1, 2), List.of(0, 1));
    }

    @Test
    void keepsMissingPatternsAndRepeatedOccurrencesEmptyOrOrdered() {
        assertThat(AhoCorasick.search("aaaa", new String[] {"aa", "z"}))
            .containsExactlyInAnyOrderEntriesOf(Map.of("aa", List.of(0, 1, 2), "z", List.of()));
        assertThat(AhoCorasick.search("", new String[0])).isEmpty();
    }
}
