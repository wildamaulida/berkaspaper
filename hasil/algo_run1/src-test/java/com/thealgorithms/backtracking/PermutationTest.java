package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;

class PermutationTest {
    @Test
    void returnsEveryPermutationAsAnIndependentArray() {
        Integer[] input = {1, 2, 3};

        var permutations = Permutation.permutation(input);

        Set<String> values = permutations.stream().map(Arrays::toString).collect(Collectors.toSet());
        assertThat(values).containsExactlyInAnyOrder("[1, 2, 3]", "[1, 3, 2]", "[2, 1, 3]", "[2, 3, 1]", "[3, 2, 1]", "[3, 1, 2]");
        assertThat(permutations).hasSize(6);
        assertThat(input).containsExactly(1, 2, 3);
        permutations.get(0)[0] = 99;
        assertThat(permutations.get(1)).doesNotContain(99);
    }

    @Test
    void handlesEmptyAndRepeatedInputValues() {
        assertThat(Permutation.permutation(new String[0])).hasSize(1).first().isEqualTo(new String[0]);
        assertThat(Permutation.permutation(new Integer[] {4, 4})).hasSize(2)
            .allSatisfy(permutation -> assertThat(permutation).containsExactly(4, 4));
    }
}
