package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(3)
class YensKShortestPathsTest {
    @Test
    void returnsLooplessPathsByCostThenLexicographicOrder() {
        int[][] weights = {
            {-1, 1, 1, -1},
            {-1, -1, -1, 1},
            {-1, -1, -1, 1},
            {-1, -1, -1, -1}
        };
        assertThat(YensKShortestPaths.kShortestPaths(weights, 0, 3, 5))
            .containsExactly(List.of(0, 1, 3), List.of(0, 2, 3));
    }

    @Test
    void handlesUnreachableZeroCostAndTrivialPathsWithoutMutatingInput() {
        int[][] weights = {
            {-1, 0, -1},
            {-1, -1, 0},
            {-1, -1, -1}
        };
        int[][] original = java.util.Arrays.stream(weights).map(int[]::clone).toArray(int[][]::new);
        assertThat(YensKShortestPaths.kShortestPaths(weights, 0, 2, 3))
            .containsExactly(List.of(0, 1, 2));
        assertThat(java.util.Arrays.deepEquals(weights, original)).isTrue();
        assertThat(YensKShortestPaths.kShortestPaths(weights, 2, 0, 2)).isEmpty();
        assertThat(YensKShortestPaths.kShortestPaths(weights, 1, 1, 2))
            .containsExactly(List.of(1));
    }

    @Test
    void rejectsMalformedMatricesWeightsAndOptions() {
        assertThatIllegalArgumentException().isThrownBy(
            () -> YensKShortestPaths.kShortestPaths(null, 0, 0, 1));
        assertThatIllegalArgumentException().isThrownBy(
            () -> YensKShortestPaths.kShortestPaths(new int[][] {{-1, 0}}, 0, 0, 1));
        assertThatIllegalArgumentException().isThrownBy(
            () -> YensKShortestPaths.kShortestPaths(new int[][] {{-2}}, 0, 0, 1));
        assertThatIllegalArgumentException().isThrownBy(
            () -> YensKShortestPaths.kShortestPaths(new int[][] {{-1}}, 0, 0, 0));
    }
}
