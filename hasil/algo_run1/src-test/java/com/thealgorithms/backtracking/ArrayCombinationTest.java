package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.List;
import org.junit.jupiter.api.Test;

class ArrayCombinationTest {
    @Test
    void generatesCombinationsInIncreasingIndexOrder() {
        assertThat(ArrayCombination.combination(4, 2)).containsExactly(
            List.of(0, 1), List.of(0, 2), List.of(0, 3), List.of(1, 2), List.of(1, 3), List.of(2, 3));
    }

    @Test
    void handlesEmptyAndFullLengthCombinations() {
        assertThat(ArrayCombination.combination(3, 0)).containsExactly(List.of());
        assertThat(ArrayCombination.combination(3, 3)).containsExactly(List.of(0, 1, 2));
    }

    @Test
    void rejectsNegativeValuesAndLengthsLargerThanTheSet() {
        assertThatIllegalArgumentException().isThrownBy(() -> ArrayCombination.combination(3, -1));
        assertThatIllegalArgumentException().isThrownBy(() -> ArrayCombination.combination(2, 3));
        assertThatIllegalArgumentException().isThrownBy(() -> ArrayCombination.combination(-1, 0));
    }
}
