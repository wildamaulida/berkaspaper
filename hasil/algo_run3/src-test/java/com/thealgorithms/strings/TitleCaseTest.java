package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class TitleCaseTest {

    @Test
    void capitalizesEachWhitespaceDelimitedWord() {
        assertThat(TitleCase.toTitleCase("hello WORLD")).isEqualTo("Hello World");
        assertThat(TitleCase.toTitleCase("  one\ttWO!")).isEqualTo("  One\tTwo!");
    }

    @Test
    void returnsEmptyForNullOrEmptyInput() {
        assertThat(TitleCase.toTitleCase(null)).isEmpty();
        assertThat(TitleCase.toTitleCase("")).isEmpty();
    }
}
