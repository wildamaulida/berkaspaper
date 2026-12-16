package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.TreeSet;
import org.junit.jupiter.api.Test;

class CombinationTest {
    @Test
    void createsSortedSetsForEachRequestedCombination() {
        assertThat(Combination.combination(new Integer[] {3, 1, 2}, 2))
            .containsExactly(new TreeSet<>(List.of(1, 2)), new TreeSet<>(List.of(1, 3)), new TreeSet<>(List.of(2, 3)));
    }

    @Test
    void returnsNoCombinationsForZeroOrTooLargeLength() {
        assertThat(Combination.combination(new String[] {"a", "b"}, 0)).isEmpty();
        assertThat(Combination.combination(new String[] {"a", "b"}, 3)).isEmpty();
        assertThat(Combination.combination(new String[0], 1)).isEmpty();
    }

    @Test
    void rejectsNegativeLength() {
        assertThatThrownBy(() -> Combination.combination(new Integer[] {1}, -1)).isInstanceOf(IllegalArgumentException.class);
    }
}
