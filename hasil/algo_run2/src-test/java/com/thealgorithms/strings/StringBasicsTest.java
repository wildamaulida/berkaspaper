package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class StringBasicsTest {

    @ParameterizedTest
    @CsvSource({"'aAbc', true", "'aabb', true", "'cba', false", "'', false", "'a-b', false", "'1abc', false"})
    void alphabeticalChecksLetterOrder(String input, boolean expected) {
        assertThat(Alphabetical.isAlphabetical(input)).isEqualTo(expected);
    }

    @Test
    void alphabeticalRejectsNullAndWhitespace() {
        assertThat(Alphabetical.isAlphabetical(null)).isFalse();
        assertThat(Alphabetical.isAlphabetical(" \t")).isFalse();
    }

    @Test
    void arrangesAlternatingCharactersAndRemainders() {
        assertThat(AlternativeStringArrange.arrange("abc", "123")).isEqualTo("a1b2c3");
        assertThat(AlternativeStringArrange.arrange("ab", "1234")).isEqualTo("a1b234");
        assertThat(AlternativeStringArrange.arrange("abcd", "12")).isEqualTo("a1b2cd");
        assertThat(AlternativeStringArrange.arrange("", "x")).isEqualTo("x");
        assertThatIllegalArgumentException().isThrownBy(() -> AlternativeStringArrange.arrange(null, "x"));
        assertThatIllegalArgumentException().isThrownBy(() -> AlternativeStringArrange.arrange("x", null));
    }

    @Test
    void allAnagramStrategiesNormalizeCaseAndPunctuation() {
        assertAnagramResults("Dormitory!", "dirty room", true);
        assertAnagramResults("listen", "silent", true);
        assertAnagramResults("aab", "abb", false);
        assertAnagramResults("abc", "abcd", false);
    }

    private static void assertAnagramResults(String first, String second, boolean expected) {
        assertThat(Anagrams.areAnagramsBySorting(first, second)).isEqualTo(expected);
        assertThat(Anagrams.areAnagramsByCountingChars(first, second)).isEqualTo(expected);
        assertThat(Anagrams.areAnagramsByCountingCharsSingleArray(first, second)).isEqualTo(expected);
        assertThat(Anagrams.areAnagramsUsingHashMap(first, second)).isEqualTo(expected);
        assertThat(Anagrams.areAnagramsBySingleFreqArray(first, second)).isEqualTo(expected);
    }

    @Test
    void checksWhetherCharactersAreUniform() {
        assertThat(CharactersSame.isAllCharactersSame("")).isTrue();
        assertThat(CharactersSame.isAllCharactersSame("aaaa")).isTrue();
        assertThat(CharactersSame.isAllCharactersSame("ab")).isFalse();
    }

    @Test
    void detectsVowelsWithoutTreatingEmptyOrNullAsContainingOne() {
        assertThat(CheckVowels.hasVowels(null)).isFalse();
        assertThat(CheckVowels.hasVowels("")).isFalse();
        assertThat(CheckVowels.hasVowels("rhythm")).isFalse();
        assertThat(CheckVowels.hasVowels("SKYline")).isTrue();
    }

    @ParameterizedTest
    @CsvSource({"'one two three', 3", "'  a  b ', 2", "'', 0"})
    void countsWordsSeparatedByWhitespace(String input, int expected) {
        assertThat(CountWords.wordCount(input)).isEqualTo(expected);
    }

    @Test
    void wordCountHandlesNullAndRemovesPunctuationInSecondaryCount() {
        assertThat(CountWords.wordCount(null)).isZero();
        assertThat(CountWords.wordCount("one two\tthree")).isEqualTo(3);
        assertThat(CountWords.secondaryWordCount(null)).isZero();
        assertThat(CountWords.secondaryWordCount("Hi, there! 42.")).isEqualTo(3);
        assertThat(CountWords.secondaryWordCount("?!")).isZero();
    }

    @Test
    @Tag("suspected-bug")
    void wordCountShouldTreatWhitespaceOnlyInputAsNoWords() {
        assertThat(CountWords.wordCount(" \t\n")).isZero();
    }

    @Test
    void bothIsogramStrategiesRecognizeRepeatedLetters() {
        assertThat(Isogram.isAlphabeticIsogram(null)).isTrue();
        assertThat(Isogram.isAlphabeticIsogram("")).isTrue();
        assertThat(Isogram.isAlphabeticIsogram("Alphabet")).isFalse();
        assertThat(Isogram.isAlphabeticIsogram("background")).isTrue();
        assertThat(Isogram.isFullIsogram("Alphabet")).isFalse();
        assertThat(Isogram.isFullIsogram("background")).isTrue();
        assertThat(Isogram.isFullIsogram("")).isTrue();
    }

    @Test
    void alphabeticIsogramRejectsNonLetters() {
        assertThatIllegalArgumentException().isThrownBy(() -> Isogram.isAlphabeticIsogram("abc1"));
    }

    @Test
    void checksIsomorphicMappingsInBothDirections() {
        assertThat(Isomorphic.areIsomorphic("egg", "add")).isTrue();
        assertThat(Isomorphic.areIsomorphic("paper", "title")).isTrue();
        assertThat(Isomorphic.areIsomorphic("foo", "bar")).isFalse();
        assertThat(Isomorphic.areIsomorphic("ab", "aa")).isFalse();
        assertThat(Isomorphic.areIsomorphic("a", "ab")).isFalse();
        assertThat(Isomorphic.areIsomorphic("", "")).isTrue();
    }

    @Test
    void lengthOfLastWordSkipsTrailingSpacesAndHandlesEmptyInput() {
        LengthOfLastWord algorithm = new LengthOfLastWord();
        assertThat(algorithm.lengthOfLastWord("Hello World  ")).isEqualTo(5);
        assertThat(algorithm.lengthOfLastWord("   fly me   to   the moon  ")).isEqualTo(4);
        assertThat(algorithm.lengthOfLastWord("")).isZero();
        assertThat(algorithm.lengthOfLastWord("   ")).isZero();
        assertThatNullPointerException().isThrownBy(() -> algorithm.lengthOfLastWord(null));
    }

    @Test
    void lowerAndUpperConvertLettersButPreserveOtherCharacters() {
        assertThat(Lower.toLowerCase("AbC-123")).isEqualTo("abc-123");
        assertThat(Lower.toLowerCase("")).isEmpty();
        assertThat(Upper.toUpperCase("aBc-123")).isEqualTo("ABC-123");
        assertThat(Upper.toUpperCase("")).isEmpty();
        assertThatIllegalArgumentException().isThrownBy(() -> Upper.toUpperCase(null));
    }

    @Test
    void movesHashesToTheEndWithoutChangingOtherCharacterOrder() {
        assertThat(MoveHashToEnd.moveHashToEnd("h#e#l#llo")).isEqualTo("helllo###");
        assertThat(MoveHashToEnd.moveHashToEnd("###")).isEqualTo("###");
        assertThat(MoveHashToEnd.moveHashToEnd("abc")).isEqualTo("abc");
        assertThat(MoveHashToEnd.moveHashToEnd("")).isEmpty();
        assertThat(MoveHashToEnd.moveHashToEnd(null)).isNull();
    }

    @Test
    void removesDuplicateCharactersKeepingTheirFirstOccurrence() {
        assertThat(RemoveDuplicateFromString.removeDuplicate("banana")).isEqualTo("ban");
        assertThat(RemoveDuplicateFromString.removeDuplicate("abca")).isEqualTo("abc");
        assertThat(RemoveDuplicateFromString.removeDuplicate("")).isEmpty();
        assertThat(RemoveDuplicateFromString.removeDuplicate(null)).isNull();
    }

    @Test
    void removesStarsFromTheClosestAvailableCharacter() {
        assertThat(RemoveStars.removeStars("leet**cod*e")).isEqualTo("lecoe");
        assertThat(RemoveStars.removeStars("***ab**c")).isEqualTo("c");
        assertThat(RemoveStars.removeStars("abc")).isEqualTo("abc");
    }

    @Test
    void reversesWordOrderAndNormalizesWhitespace() {
        assertThat(ReverseWordsInString.reverseWordsInString("  the   sky is blue  ")).isEqualTo("blue is sky the");
        assertThat(ReverseWordsInString.reverseWordsInString("single")).isEqualTo("single");
        assertThat(ReverseWordsInString.reverseWordsInString("")).isEmpty();
    }

    @Test
    void titleCasesWordsWhilePreservingWhitespaceAndPunctuation() {
        assertThat(TitleCase.toTitleCase("the QUICK brown fox")).isEqualTo("The Quick Brown Fox");
        assertThat(TitleCase.toTitleCase("...hello 2WORLD")).isEqualTo("...Hello 2World");
        assertThat(TitleCase.toTitleCase(" \t")).isEqualTo(" \t");
        assertThat(TitleCase.toTitleCase("")).isEmpty();
        assertThat(TitleCase.toTitleCase(null)).isEmpty();
    }

}
