package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class IntegerToEnglishTest {

    @Test
    void spellsZeroSmallNumbersAndSeparatedThousands() {
        assertThat(IntegerToEnglish.integerToEnglishWords(0)).isEqualTo("Zero");
        assertThat(IntegerToEnglish.integerToEnglishWords(42)).isEqualTo("Forty Two");
        assertThat(IntegerToEnglish.integerToEnglishWords(1_000_010)).isEqualTo("One Million Ten");
        assertThat(IntegerToEnglish.integerToEnglishWords(12_345)).isEqualTo("Twelve Thousand Three Hundred Forty Five");
    }

    @Test
    void spellsTheMaximumPositiveInt() {
        assertThat(IntegerToEnglish.integerToEnglishWords(Integer.MAX_VALUE))
            .isEqualTo("Two Billion One Hundred Forty Seven Million Four Hundred Eighty Three Thousand Six Hundred Forty Seven");
    }

    @Test
    void spellsExactTensAndHundredsWithoutTrailingOnes() {
        assertThat(IntegerToEnglish.integerToEnglishWords(40)).isEqualTo("Forty");
        assertThat(IntegerToEnglish.integerToEnglishWords(100)).isEqualTo("One Hundred");
    }
}
