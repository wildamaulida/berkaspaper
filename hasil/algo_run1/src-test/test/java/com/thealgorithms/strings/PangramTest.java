package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class PangramTest {
    @Test
    void recognizesPangramsWithAllThreeImplementations() {
        String pangram = "The quick brown fox jumps over the lazy dog";
        assertThat(Pangram.isPangram(pangram)).isTrue();
        assertThat(Pangram.isPangram2(pangram)).isTrue();
        assertThat(Pangram.isPangramUsingSet(pangram)).isTrue();
        assertThat(Pangram.isPangram("missing letters")).isFalse();
        assertThat(Pangram.isPangram2("short")).isFalse();
    }

    @Test
    @Tag("suspected-bug")
    void setImplementationDoesNotCountPunctuationAsAlphabetLetters() {
        assertThat(Pangram.isPangramUsingSet("!\"#$%&'()*+,-./0123456789:")).isFalse();
    }
}
