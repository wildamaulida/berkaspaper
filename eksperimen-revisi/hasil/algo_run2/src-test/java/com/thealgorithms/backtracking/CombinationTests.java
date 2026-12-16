package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.TreeSet;
import org.junit.jupiter.api.Test;

class CombinationTests {
    @Test
    void createsSortedSetsOfTheRequestedLengthWithoutMutatingInput() {
        Integer[] values = {3, 1, 2};

        assertThat(Combination.combination(values, 2))
            .containsExactly(new TreeSet<>(java.util.List.of(1, 2)), new TreeSet<>(java.util.List.of(1, 3)), new TreeSet<>(java.util.List.of(2, 3)));
        assertThat(values).containsExactly(3, 1, 2);
    }

    @Test
    void returnsNoResultsForZeroOrImpossibleLengths() {
        assertThat(Combination.combination(new Integer[] {1, 2}, 0)).isEmpty();
        assertThat(Combination.combination(new Integer[] {1, 2}, 3)).isEmpty();
        assertThat(Combination.combination(new Integer[0], 1)).isEmpty();
    }

    @Test
    void rejectsNegativeLengths() {
        assertThrows(IllegalArgumentException.class, () -> Combination.combination(new Integer[] {1}, -1));
    }
}
