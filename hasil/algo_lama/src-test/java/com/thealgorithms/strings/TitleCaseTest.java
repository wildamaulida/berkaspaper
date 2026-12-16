package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.api.Test;

class TitleCaseTest {
    @ParameterizedTest
    @NullAndEmptySource
    void nullAndEmptyReturnEmptyString(String input) {
        assertThat(TitleCase.toTitleCase(input)).isEmpty();
    }

    @Test
    void capitalizesFirstLetterAfterWhitespaceAndPunctuationAndPreservesWhitespace() {
        assertThat(TitleCase.toTitleCase("the QUICK brown fox")).isEqualTo("The Quick Brown Fox");
        assertThat(TitleCase.toTitleCase("  hello\tWORLD  ")).isEqualTo("  Hello\tWorld  ");
        assertThat(TitleCase.toTitleCase("42nd & 7TH")).isEqualTo("42Nd & 7Th");
        assertThat(TitleCase.toTitleCase("   ")).isEqualTo("   ");
        assertThat(TitleCase.toTitleCase("éCOLE 😀x")).isEqualTo("École 😀X");
    }
}
