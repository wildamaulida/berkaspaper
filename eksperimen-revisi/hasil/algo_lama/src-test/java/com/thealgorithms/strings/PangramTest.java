package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class PangramTest {
    @Test
    void allVariantsRecognizeClassicPangramAndMissingLetters() {
        String pangram = "The quick brown fox jumps over the lazy dog";
        String missing = "The quick brown fox jumps over the azy dog";
        MainStreamAssertions.assertNoOutput(() -> Pangram.main(new String[0]));
        assertThat(Pangram.isPangram(pangram)).isTrue();
        assertThat(Pangram.isPangram2(pangram)).isTrue();
        assertThat(Pangram.isPangramUsingSet(pangram)).isTrue();
        assertThat(Pangram.isPangram(missing)).isFalse();
        assertThat(Pangram.isPangram2(missing)).isFalse();
        assertThat(Pangram.isPangramUsingSet(missing)).isFalse();
        assertThat(Pangram.isPangram("")).isFalse();
    }

    @Test
    void caseAndPunctuationDoNotPreventAsciiLetterRecognition() {
        assertThat(Pangram.isPangram("ABCDEFGHIJKLMNOPQRSTUVWXYZ")).isTrue();
        assertThat(Pangram.isPangram2("ABCDEFGHIJKLMNOPQRSTUVWXYZ")).isTrue();
        assertThat(Pangram.isPangramUsingSet("ABCDEFGHIJKLMNOPQRSTUVWXYZ")).isTrue();
    }

    @Test
    @Tag("suspected-bug")
    void setBasedVariantMustRequireAllAsciiLettersInsteadOfAny26UniqueCharacters() {
        assertThat(Pangram.isPangramUsingSet("abcdefghijklmnopqrstuvwxy!")).isFalse();
    }
}
