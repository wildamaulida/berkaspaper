package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class PangramTest {
    private static final String PANGRAM = "The quick brown fox jumps over the lazy dog";

    @Test
    void allImplementationsRecognizeCompleteAlphabet() {
        assertThat(Pangram.isPangram(PANGRAM)).isTrue();
        assertThat(Pangram.isPangram2(PANGRAM)).isTrue();
        assertThat(Pangram.isPangramUsingSet(PANGRAM)).isTrue();
    }

    @Test
    void rejectMissingLettersAndIgnoreCase() {
        String incomplete = "The quick brown fox jumps over the azy dog";
        assertThat(Pangram.isPangram(incomplete)).isFalse();
        assertThat(Pangram.isPangram2(incomplete)).isFalse();
        assertThat(Pangram.isPangramUsingSet(incomplete)).isFalse();
        assertThat(Pangram.isPangram(PANGRAM.toUpperCase())).isTrue();
    }
}
