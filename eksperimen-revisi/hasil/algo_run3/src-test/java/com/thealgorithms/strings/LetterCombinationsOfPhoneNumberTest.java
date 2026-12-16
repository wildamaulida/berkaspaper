package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

class LetterCombinationsOfPhoneNumberTest {

    @Test
    void formsCartesianProductOfKeypadLetters() {
        assertThat(LetterCombinationsOfPhoneNumber.getCombinations(new int[] {2, 3}))
            .containsExactly("ad", "ae", "af", "bd", "be", "bf", "cd", "ce", "cf");
        assertThat(LetterCombinationsOfPhoneNumber.getCombinations(new int[0])).isEqualTo(List.of(""));
        assertThat(LetterCombinationsOfPhoneNumber.getCombinations(null)).isEqualTo(List.of(""));
    }

    @Test
    void rejectsDigitsOutsideKeypadRange() {
        assertThatThrownBy(() -> LetterCombinationsOfPhoneNumber.getCombinations(new int[] {10}))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> LetterCombinationsOfPhoneNumber.getCombinations(new int[] {-1}))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
