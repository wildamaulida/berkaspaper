package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class StringCombinationsTest {

    @Test
    void phoneKeypadCombinationsIncludeExpectedLettersAndHandleEmptyInputs() {
        assertThat(LetterCombinationsOfPhoneNumber.getCombinations(new int[] {2, 3}))
            .containsExactly("ad", "ae", "af", "bd", "be", "bf", "cd", "ce", "cf");
        assertThat(LetterCombinationsOfPhoneNumber.getCombinations(new int[0])).containsExactly("");
        assertThat(LetterCombinationsOfPhoneNumber.getCombinations(null)).containsExactly("");
        assertThat(LetterCombinationsOfPhoneNumber.getCombinations(new int[] {0})).containsExactly(" ");
        assertThat(LetterCombinationsOfPhoneNumber.getCombinations(new int[] {1})).containsExactly("");
    }

    @Test
    void phoneKeypadRejectsNumbersOutsideTheKeypadRange() {
        assertThatIllegalArgumentException().isThrownBy(() -> LetterCombinationsOfPhoneNumber.getCombinations(new int[] {-1}));
        assertThatIllegalArgumentException().isThrownBy(() -> LetterCombinationsOfPhoneNumber.getCombinations(new int[] {10}));
    }

    @Test
    void pangramStrategiesRecognizeCompleteAndIncompleteAlphabets() {
        String pangram = "The quick brown fox jumps over the lazy dog";
        String incomplete = "The quick brown fox jumps over the azy dog";
        assertThat(Pangram.isPangram(pangram)).isTrue();
        assertThat(Pangram.isPangram2(pangram)).isTrue();
        assertThat(Pangram.isPangramUsingSet(pangram)).isTrue();
        assertThat(Pangram.isPangram(incomplete)).isFalse();
        assertThat(Pangram.isPangram2(incomplete)).isFalse();
        assertThat(Pangram.isPangramUsingSet(incomplete)).isFalse();
        assertThat(Pangram.isPangram("")).isFalse();
        assertThat(Pangram.isPangram2("short")).isFalse();
    }

    @Test
    void permutationsAreUniqueAndCoverAllArrangements() {
        assertThat(PermuteString.getPermutations("abc"))
            .containsExactlyInAnyOrder("abc", "acb", "bac", "bca", "cab", "cba");
        assertThat(PermuteString.getPermutations("aab")).containsExactlyInAnyOrder("aab", "aba", "baa");
        assertThat(PermuteString.getPermutations("a")).containsExactly("a");
        assertThat(PermuteString.getPermutations("")).isEmpty();
    }

    @Test
    void returnsEverySubsequenceIncludingEmptyInStableOrder() {
        assertThat(ReturnSubsequence.getSubsequences("abc"))
            .containsExactly("", "c", "b", "bc", "a", "ac", "ab", "abc");
        assertThat(ReturnSubsequence.getSubsequences("")).containsExactly("");
    }

    @Test
    void rotatesStringsAndArraysByMovingTheirPrefixToTheEnd() {
        assertThat(Rotation.rotation("abcdef", 2)).isEqualTo("cdefab");
        assertThat(Rotation.rotation("abcdef", 0)).isEqualTo("abcdef");
        assertThat(Rotation.rotation("abcdef", 6)).isEqualTo("abcdef");
        char[] values = "abcdef".toCharArray();
        Rotation.rotation(values, 2);
        assertThat(values).containsExactly('c', 'd', 'e', 'f', 'a', 'b');
        char[] unchanged = "abc".toCharArray();
        Rotation.reverse(unchanged, 0, 2);
        assertThat(unchanged).containsExactly('c', 'b', 'a');
    }

    @Test
    void compressesAdjacentRunsAndLeavesSingleCharactersUnchanged() {
        assertThat(StringCompression.compress("a")).isEqualTo("a");
        assertThat(StringCompression.compress("aaabbc")).isEqualTo("a3b2c");
        assertThat(StringCompression.compress("abcd")).isEqualTo("abcd");
        assertThat(StringCompression.compress("")).isEmpty();
        assertThat(StringCompression.appendCount("", 1, 'x')).isEqualTo("x");
        assertThat(StringCompression.appendCount("", 3, 'x')).isEqualTo("x3");
    }

    @Test
    void ranksFrequentWordsByCountThenAlphabetically() {
        assertThat(TopKFrequentWords.findTopKFrequentWords(new String[] {"i", "love", "leetcode", "i", "love", "coding"}, 2))
            .containsExactly("i", "love");
        assertThat(TopKFrequentWords.findTopKFrequentWords(new String[] {"b", "a", "c"}, 2)).containsExactly("a", "b");
        assertThat(TopKFrequentWords.findTopKFrequentWords(new String[] {"a", "a", "b"}, 5)).containsExactly("a", "b");
        assertThat(TopKFrequentWords.findTopKFrequentWords(new String[] {"a"}, 0)).isEmpty();
        assertThat(TopKFrequentWords.findTopKFrequentWords(new String[0], 3)).isEmpty();
    }

    @Test
    void topKRejectsInvalidInputs() {
        assertThatIllegalArgumentException().isThrownBy(() -> TopKFrequentWords.findTopKFrequentWords(null, 1));
        assertThatIllegalArgumentException().isThrownBy(() -> TopKFrequentWords.findTopKFrequentWords(new String[0], -1));
        assertThatIllegalArgumentException().isThrownBy(() -> TopKFrequentWords.findTopKFrequentWords(new String[] {"a", null}, 1));
    }

    @Test
    void wordLadderFindsShortestPathAndReportsWhenNoPathExists() {
        assertThat(WordLadder.ladderLength("hit", "cog", List.of("hot", "dot", "dog", "lot", "log", "cog"))).isEqualTo(5);
        assertThat(WordLadder.ladderLength("hit", "cog", List.of("hot", "dot", "dog"))).isZero();
        assertThat(WordLadder.ladderLength("hit", "cog", List.of("hot", "dot", "lot"))).isZero();
    }

    @Test
    @Tag("suspected-bug")
    void wordLadderShouldReturnOneWhenEndpointsAreIdentical() {
        assertThat(WordLadder.ladderLength("hit", "hit", List.of("hit"))).isEqualTo(1);
    }
}
