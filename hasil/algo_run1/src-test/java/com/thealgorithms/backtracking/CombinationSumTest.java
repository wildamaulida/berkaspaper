package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class CombinationSumTest {
    @Test
    void returnsUniqueNondecreasingCombinationsWithReusableCandidates() {
        int[] candidates = {7, 2, 3, 6};

        assertThat(CombinationSum.combinationSum(candidates, 7))
            .containsExactly(List.of(2, 2, 3), List.of(7));
        assertThat(candidates).containsExactly(2, 3, 6, 7);
    }

    @Test
    void handlesZeroTargetsAndNoPossibleCombination() {
        assertThat(CombinationSum.combinationSum(new int[] {2, 3}, 0)).containsExactly(List.of());
        assertThat(CombinationSum.combinationSum(new int[] {2, 4}, 3)).isEmpty();
        assertThat(CombinationSum.combinationSum(new int[] {2, 4}, -1)).isEmpty();
    }

    @Test
    void nullOrEmptyCandidatesHaveNoCombinations() {
        assertThat(CombinationSum.combinationSum(null, 5)).isEmpty();
        assertThat(CombinationSum.combinationSum(new int[0], 5)).isEmpty();
    }
}
