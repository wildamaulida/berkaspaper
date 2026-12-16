package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.List;
import org.junit.jupiter.api.Test;

class LetterCombinationsOfPhoneNumberTest {
    @Test
    void buildsCartesianProductAndHandlesEmptyInputs() {
        assertThat(LetterCombinationsOfPhoneNumber.getCombinations(new int[] {2, 3}))
            .containsExactly("ad", "ae", "af", "bd", "be", "bf", "cd", "ce", "cf");
        assertThat(LetterCombinationsOfPhoneNumber.getCombinations(new int[0])).containsExactly("");
        assertThat(LetterCombinationsOfPhoneNumber.getCombinations(null)).isEqualTo(List.of(""));
    }

    @Test
    void digitsWithoutLettersAndInvalidValuesAreHandled() {
        assertThat(LetterCombinationsOfPhoneNumber.getCombinations(new int[] {1})).containsExactly("");
        assertThat(LetterCombinationsOfPhoneNumber.getCombinations(new int[] {0})).containsExactly(" ");
        assertThatIllegalArgumentException().isThrownBy(() -> LetterCombinationsOfPhoneNumber.getCombinations(new int[] {10}));
        assertThatIllegalArgumentException().isThrownBy(() -> LetterCombinationsOfPhoneNumber.getCombinations(new int[] {-1}));
    }
}
