package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class UniquePermutationTest {
    @Test
    void generatesDistinctPermutationsInSortedOrder() {
        assertThat(UniquePermutation.generateUniquePermutations("AAB"))
            .containsExactly("AAB", "ABA", "BAA");
        assertThat(UniquePermutation.generateUniquePermutations("BAA"))
            .containsExactly("AAB", "ABA", "BAA");
    }

    @Test
    void handlesNullEmptyAndAllRepeatedCharacters() {
        assertThat(UniquePermutation.generateUniquePermutations(null)).isEmpty();
        assertThat(UniquePermutation.generateUniquePermutations("")).containsExactly("");
        assertThat(UniquePermutation.generateUniquePermutations("XXX")).containsExactly("XXX");
    }
}
