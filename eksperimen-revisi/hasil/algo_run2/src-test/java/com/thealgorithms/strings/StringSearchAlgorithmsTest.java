package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class StringSearchAlgorithmsTest {

    @Test
    void ahoCorasickFindsOverlappingPatternsAndSuffixMatches() {
        String[] patterns = {"his", "she", "he", "hers"};
        assertThat(AhoCorasick.search("ahishers", patterns))
            .containsExactlyInAnyOrderEntriesOf(Map.of("his", List.of(1), "she", List.of(3), "he", List.of(4), "hers", List.of(4)));
        assertThat(AhoCorasick.search("nothing", new String[] {"abc", "z"}))
            .containsExactlyInAnyOrderEntriesOf(Map.of("abc", List.of(), "z", List.of()));
        assertThat(AhoCorasick.search("anything", new String[0])).isEmpty();
    }

    @Test
    void ahoCorasickReportsEveryOverlappingOccurrence() {
        assertThat(AhoCorasick.search("aaaa", new String[] {"aa"})).containsEntry("aa", List.of(0, 1, 2));
    }

    @Test
    void horspoolSearchHandlesCaseSensitivityAndEmptyPatterns() {
        assertThat(HorspoolSearch.findFirst("needle", "hay needle stack")).isEqualTo(4);
        assertThat(HorspoolSearch.findFirst("abc", "ab")).isEqualTo(-1);
        assertThat(HorspoolSearch.findFirst("xyz", "abcdefgh")).isEqualTo(-1);
        assertThat(HorspoolSearch.findFirstInsensitive("aBc", "xxABCyy")).isEqualTo(2);
        assertThat(HorspoolSearch.findFirst("Abc", "abc")).isEqualTo(-1);
        assertThat(HorspoolSearch.findFirst("", "anything")).isEqualTo(-1);
        assertThat(HorspoolSearch.getLastComparisons()).isZero();
    }

    @Test
    void horspoolRecordsComparisonsForTheLastSearch() {
        assertThat(HorspoolSearch.findFirst("aba", "xxababa")).isEqualTo(2);
        assertThat(HorspoolSearch.getLastComparisons()).isPositive();
        assertThat(HorspoolSearch.findFirst("a", "")).isEqualTo(-1);
        assertThat(HorspoolSearch.getLastComparisons()).isZero();
    }

    @Test
    void kmpFindsOverlappingMatchesAndHandlesMissingOrEmptyNeedles() {
        assertThat(KMP.kmpMatcher("aaaaa", "aaa")).containsExactly(0, 1, 2);
        assertThat(KMP.kmpMatcher("ababababca", "ababaca")).isEmpty();
        assertThat(KMP.kmpMatcher("abc", "d")).isEmpty();
        assertThat(KMP.kmpMatcher("abc", "")).isEmpty();
        assertThat(KMP.kmpMatcher(null, "a")).isEmpty();
        assertThat(KMP.kmpMatcher("abc", null)).isEmpty();
    }

    @Test
    void rabinKarpFindsMatchesWithDefaultAndCustomModulus() {
        assertThat(RabinKarp.search("abracadabra", "abra")).containsExactly(0, 7);
        assertThat(RabinKarp.search("abcabc", "abc", 1)).containsExactly(0, 3);
        assertThat(RabinKarp.search("xyz", "abc", 1)).isEmpty();
        assertThat(RabinKarp.search("ab", "abc")).isEmpty();
        assertThat(RabinKarp.search("abc", "")).isEmpty();
        assertThat(RabinKarp.search(null, "a")).isEmpty();
        assertThat(RabinKarp.search("abc", null)).isEmpty();
    }

    @Test
    void finiteAutomataSearchFindsOverlappingMatchesAndFallbacks() {
        assertThat(StringMatchFiniteAutomata.searchPattern("ABABABA", "ABA")).containsExactly(0, 2, 4);
        assertThat(StringMatchFiniteAutomata.searchPattern("AABAACAADAABAABA", "AABA"))
            .containsExactly(0, 9, 12);
        assertThat(StringMatchFiniteAutomata.searchPattern("abcdef", "xyz")).isEmpty();
    }

    @Test
    void zFunctionAndSearchReturnPrefixLengthsAndFirstMatch() {
        assertThat(ZAlgorithm.zFunction("aabcaabxaaaz")).containsExactly(0, 1, 0, 0, 3, 1, 0, 0, 2, 2, 1, 0);
        assertThat(ZAlgorithm.zFunction("")).isEmpty();
        assertThat(ZAlgorithm.zFunction("a")).containsExactly(0);
        assertThat(ZAlgorithm.search("aaaaa", "aa")).isZero();
        assertThat(ZAlgorithm.search("abracadabra", "cad")).isEqualTo(4);
        assertThat(ZAlgorithm.search("abracadabra", "xyz")).isEqualTo(-1);
    }
}
