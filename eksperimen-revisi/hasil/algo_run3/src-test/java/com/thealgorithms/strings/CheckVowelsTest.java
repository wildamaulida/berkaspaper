package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CheckVowelsTest {

    @Test
    void detectsVowelsWithoutCaseSensitivity() {
        assertThat(CheckVowels.hasVowels("rhythm")).isFalse();
        assertThat(CheckVowels.hasVowels("SKY")).isFalse();
        assertThat(CheckVowels.hasVowels("TRY A")).isTrue();
    }

    @Test
    void handlesNullAndEmptyInput() {
        assertThat(CheckVowels.hasVowels(null)).isFalse();
        assertThat(CheckVowels.hasVowels("")).isFalse();
    }
}
