package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class UniquePermutationTests {
    @Test
    void removesDuplicatePermutationsAndSortsResults() {
        assertThat(UniquePermutation.generateUniquePermutations("aab")).containsExactly("aab", "aba", "baa");
        assertThat(UniquePermutation.generateUniquePermutations("")).containsExactly("");
    }

    @Test
    void returnsEmptyResultsForNullInput() {
        assertThat(UniquePermutation.generateUniquePermutations(null)).isEmpty();
    }
}
