package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashSet;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

class UniquePermutationTest {
    @Test
    @Timeout(2)
    void returnsKnownUniquePermutationsForRepeatedCharacters() {
        List<String> results = UniquePermutation.generateUniquePermutations("AAB");

        assertThat(results).containsExactly("AAB", "ABA", "BAA");
        assertThat(new HashSet<>(results)).hasSameSizeAs(results);
        assertThat(results).allSatisfy(result -> assertThat(result.chars().sorted().toArray()).containsExactly('A', 'A', 'B'));
    }

    @Test
    @Timeout(2)
    void handlesEmptyAndNullStrings() {
        assertThat(UniquePermutation.generateUniquePermutations("")).containsExactly("");
        assertThat(UniquePermutation.generateUniquePermutations(null)).isEmpty();
        assertThat(UniquePermutation.generateUniquePermutations("AAAA")).containsExactly("AAAA");
    }
}
