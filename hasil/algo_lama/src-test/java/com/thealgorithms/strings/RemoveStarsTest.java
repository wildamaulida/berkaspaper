package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;

class RemoveStarsTest {
    @ParameterizedTest
    @NullAndEmptySource
    void removesNothingFromEmptyAndRejectsNull(String input) {
        if (input == null) {
            assertThatThrownBy(() -> RemoveStars.removeStars(input)).isInstanceOf(NullPointerException.class);
        } else {
            assertThat(RemoveStars.removeStars(input)).isEmpty();
        }
    }

    @Test
    void eachStarErasesClosestExistingCharacter() {
        assertThat(RemoveStars.removeStars("leet**cod*e")).isEqualTo("lecoe");
        assertThat(RemoveStars.removeStars("***abc")).isEqualTo("abc");
        assertThat(RemoveStars.removeStars("abc***")).isEmpty();
    }

    @Test
    @Tag("suspected-bug")
    void starShouldRemoveCompleteSupplementaryCharacter() {
        assertThat(RemoveStars.removeStars("😀*")).isEmpty();
    }
}
