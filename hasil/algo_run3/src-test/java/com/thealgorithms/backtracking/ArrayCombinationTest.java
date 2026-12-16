package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

class ArrayCombinationTest {
    @Test
    void generatesCombinationsFromZeroThroughNMinusOne() {
        assertThat(ArrayCombination.combination(4, 2)).containsExactly(
            List.of(0, 1), List.of(0, 2), List.of(0, 3), List.of(1, 2), List.of(1, 3), List.of(2, 3));
    }

    @Test
    void handlesEmptyAndBoundaryCombinations() {
        assertThat(ArrayCombination.combination(3, 0)).containsExactly(List.of());
        assertThat(ArrayCombination.combination(3, 3)).containsExactly(List.of(0, 1, 2));
        assertThat(ArrayCombination.combination(0, 0)).containsExactly(List.of());
    }

    @Test
    void rejectsOutOfRangeCombinationLengths() {
        assertThatThrownBy(() -> ArrayCombination.combination(3, -1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ArrayCombination.combination(3, 4)).isInstanceOf(IllegalArgumentException.class);
    }
}
