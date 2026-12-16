package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class PermuteStringTest {
    @Test
    void returnsEveryUniquePermutationForLengthsZeroOneAndTwo() {
        assertThat(PermuteString.getPermutations("")).isEmpty();
        assertThat(PermuteString.getPermutations("a")).containsExactly("a");
        assertThat(PermuteString.getPermutations("ab")).containsExactlyInAnyOrder("ab", "ba");
        assertThat(PermuteString.getPermutations("aab")).containsExactlyInAnyOrder("aab", "aba", "baa");
    }

    @Test
    void nullThrowsNaturalNullPointerException() {
        assertThatThrownBy(() -> PermuteString.getPermutations(null)).isInstanceOf(NullPointerException.class);
    }

    @Test
    @Tag("suspected-bug")
    void shouldNotSplitSurrogatePairsIntoSeparatePermutations() {
        assertThat(PermuteString.getPermutations("😀")).containsExactly("😀");
    }
}
