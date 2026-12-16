package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class CombinationSumTests {
    @Test
    void findsUniqueCombinationsWithReusableCandidates() {
        int[] candidates = {7, 2, 3, 6};

        assertThat(CombinationSum.combinationSum(candidates, 7)).containsExactly(List.of(2, 2, 3), List.of(7));
        assertThat(candidates).containsExactly(2, 3, 6, 7);
    }

    @Test
    void handlesZeroTargetAndMissingCandidates() {
        assertThat(CombinationSum.combinationSum(new int[] {1, 2}, 0)).containsExactly(List.of());
        assertThat(CombinationSum.combinationSum(new int[] {2}, 1)).isEmpty();
        assertThat(CombinationSum.combinationSum(null, 3)).isEmpty();
        assertThat(CombinationSum.combinationSum(new int[0], 3)).isEmpty();
    }
}
