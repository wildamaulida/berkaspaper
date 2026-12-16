package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CheckVowelsTest {
    @Test
    void detectsEnglishVowelsRegardlessOfCase() {
        assertThat(CheckVowels.hasVowels("rhythm")).isFalse();
        assertThat(CheckVowels.hasVowels("SKYLINE")).isTrue();
        assertThat(CheckVowels.hasVowels("")).isFalse();
        assertThat(CheckVowels.hasVowels(null)).isFalse();
    }
}
