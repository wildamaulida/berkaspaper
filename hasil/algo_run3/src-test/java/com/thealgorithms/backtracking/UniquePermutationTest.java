package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class UniquePermutationTest {
    @Test
    void generatesUniquePermutationsInSortedTraversalOrder() {
        assertThat(UniquePermutation.generateUniquePermutations("AAB")).containsExactly("AAB", "ABA", "BAA");
    }

    @Test
    void handlesNullEmptyAndSingletonInput() {
        assertThat(UniquePermutation.generateUniquePermutations(null)).isEmpty();
        assertThat(UniquePermutation.generateUniquePermutations("")).containsExactly("");
        assertThat(UniquePermutation.generateUniquePermutations("x")).containsExactly("x");
    }
}
