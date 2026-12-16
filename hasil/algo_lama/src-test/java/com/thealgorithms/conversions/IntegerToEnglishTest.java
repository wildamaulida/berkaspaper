package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

final class IntegerToEnglishTest {
    @Test
    void shouldTranslateZeroAndKnownValuesAcrossThousandsGroups() {
        assertThat(IntegerToEnglish.integerToEnglishWords(0)).isEqualTo("Zero");
        assertThat(IntegerToEnglish.integerToEnglishWords(19)).isEqualTo("Nineteen");
        assertThat(IntegerToEnglish.integerToEnglishWords(105)).isEqualTo("One Hundred Five");
        assertThat(IntegerToEnglish.integerToEnglishWords(12345)).isEqualTo("Twelve Thousand Three Hundred Forty Five");
        assertThat(IntegerToEnglish.integerToEnglishWords(Integer.MAX_VALUE))
            .isEqualTo("Two Billion One Hundred Forty Seven Million Four Hundred Eighty Three Thousand Six Hundred Forty Seven");
    }
}
