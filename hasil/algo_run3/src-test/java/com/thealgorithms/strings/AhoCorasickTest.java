package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class AhoCorasickTest {

    @Test
    void findsOverlappingAndSuffixPatterns() {
        assertThat(AhoCorasick.search("ushers", new String[] {"he", "she", "hers"}))
            .containsExactlyInAnyOrderEntriesOf(Map.of("he", List.of(2), "she", List.of(1), "hers", List.of(2)));
    }

    @Test
    void returnsEmptyPositionsForUnmatchedPatterns() {
        assertThat(AhoCorasick.search("abracadabra", new String[] {"xyz", "abra"}))
            .containsExactlyInAnyOrderEntriesOf(Map.of("xyz", List.of(), "abra", List.of(0, 7)));
    }
}
