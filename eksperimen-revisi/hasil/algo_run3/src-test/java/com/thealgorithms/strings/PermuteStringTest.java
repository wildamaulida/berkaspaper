package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Set;
import org.junit.jupiter.api.Test;

class PermuteStringTest {

    @Test
    void returnsEveryDistinctPermutation() {
        assertThat(PermuteString.getPermutations("abc")).containsExactlyInAnyOrder("abc", "acb", "bac", "bca", "cab", "cba");
        assertThat(PermuteString.getPermutations("aab")).isEqualTo(Set.of("aab", "aba", "baa"));
    }

    @Test
    void returnsTheOnlyPermutationForOneCharacter() {
        assertThat(PermuteString.getPermutations("x")).containsExactly("x");
    }
}
