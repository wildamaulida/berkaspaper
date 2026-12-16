package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

class LetterCombinationsOfPhoneNumberTest {
    @Test
    void expandsDigitsInKeypadOrderAndHandlesNullEmptyAndZeroOne() {
        assertThat(LetterCombinationsOfPhoneNumber.getCombinations(new int[] {2, 3}))
            .containsExactly("ad", "ae", "af", "bd", "be", "bf", "cd", "ce", "cf");
        assertThat(LetterCombinationsOfPhoneNumber.getCombinations(null)).containsExactly("");
        assertThat(LetterCombinationsOfPhoneNumber.getCombinations(new int[0])).containsExactly("");
        assertThat(LetterCombinationsOfPhoneNumber.getCombinations(new int[] {0})).containsExactly(" ");
        assertThat(LetterCombinationsOfPhoneNumber.getCombinations(new int[] {1})).isEqualTo(List.of(""));
    }

    @Test
    void validatesEveryDigitEncountered() {
        assertThatThrownBy(() -> LetterCombinationsOfPhoneNumber.getCombinations(new int[] {-1}))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Input numbers must in the range [0, 9]");
        assertThatThrownBy(() -> LetterCombinationsOfPhoneNumber.getCombinations(new int[] {2, 10}))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Input numbers must in the range [0, 9]");
    }
}
