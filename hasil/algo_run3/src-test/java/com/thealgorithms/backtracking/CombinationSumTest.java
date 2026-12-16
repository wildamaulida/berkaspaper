package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class CombinationSumTest {
    @Test
    void findsUniqueCombinationsWithReusableCandidates() {
        assertThat(CombinationSum.combinationSum(new int[] {2, 3, 6, 7}, 7))
            .containsExactly(List.of(2, 2, 3), List.of(7));
    }

    @Test
    void handlesEmptyInputsZeroTargetsAndNoSolution() {
        assertThat(CombinationSum.combinationSum(null, 7)).isEmpty();
        assertThat(CombinationSum.combinationSum(new int[0], 7)).isEmpty();
        assertThat(CombinationSum.combinationSum(new int[] {2, 3}, 0)).containsExactly(List.of());
        assertThat(CombinationSum.combinationSum(new int[] {2, 4}, 3)).isEmpty();
    }
}
