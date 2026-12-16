package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Set;
import org.junit.jupiter.api.Test;

class PermuteStringTest {
    @Test
    void returnsEveryUniquePermutation() {
        assertThat(PermuteString.getPermutations("abc"))
            .containsExactlyInAnyOrder("abc", "acb", "bac", "bca", "cab", "cba");
        assertThat(PermuteString.getPermutations("aab")).isEqualTo(Set.of("aab", "aba", "baa"));
    }

    @Test
    void emptyStringHasNoPermutations() {
        assertThat(PermuteString.getPermutations("")).isEmpty();
    }
}
