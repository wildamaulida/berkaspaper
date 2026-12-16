package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class TitleCaseTest {
    @Test
    void capitalizesFirstLetterAfterWhitespaceAndLowercasesRest() {
        assertThat(TitleCase.toTitleCase("the QUICK brown fox")).isEqualTo("The Quick Brown Fox");
        assertThat(TitleCase.toTitleCase("  123-HELLO  world")).isEqualTo("  123-Hello  World");
        assertThat(TitleCase.toTitleCase(" \t")).isEqualTo(" \t");
    }

    @Test
    void returnsEmptyForNullOrEmptyInput() {
        assertThat(TitleCase.toTitleCase(null)).isEmpty();
        assertThat(TitleCase.toTitleCase("")).isEmpty();
    }
}
