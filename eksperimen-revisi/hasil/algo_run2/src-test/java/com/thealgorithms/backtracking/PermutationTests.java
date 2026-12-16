package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class PermutationTests {
    @Test
    void returnsEveryPermutationAndDoesNotMutateInputOrAliasResults() {
        Integer[] input = {1, 2, 3};
        List<Integer[]> results = Permutation.permutation(input);

        assertThat(results).extracting(List::of)
            .containsExactly(List.of(1, 2, 3), List.of(1, 3, 2), List.of(2, 1, 3),
                List.of(2, 3, 1), List.of(3, 2, 1), List.of(3, 1, 2));
        assertThat(input).containsExactly(1, 2, 3);
        assertThat(results.get(0)).isNotSameAs(results.get(1));
    }

    @Test
    void returnsOneEmptyPermutationForEmptyInput() {
        assertThat(Permutation.permutation(new String[0])).hasSize(1);
        assertThat(Permutation.permutation(new String[0]).get(0)).isEmpty();
    }
}
