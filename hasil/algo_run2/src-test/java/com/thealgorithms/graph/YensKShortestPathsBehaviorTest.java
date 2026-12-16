package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

class YensKShortestPathsBehaviorTest {

    @Test
    void returnsLooplessPathsInIncreasingCostOrderWithoutChangingInput() {
        int[][] weights = {
            {-1, 1, 1, 5},
            {-1, -1, -1, 1},
            {-1, -1, -1, 2},
            {-1, -1, -1, -1}
        };
        assertThat(YensKShortestPaths.kShortestPaths(weights, 0, 3, 4))
            .containsExactly(List.of(0, 1, 3), List.of(0, 2, 3), List.of(0, 3));
        assertThat(weights[0]).containsExactly(-1, 1, 1, 5);
    }

    @Test
    void handlesUnreachableDestinationTrivialPathAndInvalidArguments() {
        assertThat(YensKShortestPaths.kShortestPaths(new int[][] {{-1, -1}, {-1, -1}}, 0, 1, 1)).isEmpty();
        assertThat(YensKShortestPaths.kShortestPaths(new int[][] {{0}}, 0, 0, 3)).containsExactly(List.of(0));
        assertThat(YensKShortestPaths.kShortestPaths(new int[][] {{-1, 0}, {-1, -1}}, 0, 1, 1))
            .containsExactly(List.of(0, 1));

        assertThatThrownBy(() -> YensKShortestPaths.kShortestPaths(null, 0, 0, 1))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> YensKShortestPaths.kShortestPaths(new int[][] {{-2}}, 0, 0, 1))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> YensKShortestPaths.kShortestPaths(new int[][] {{-1}}, 0, 0, 0))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> YensKShortestPaths.kShortestPaths(new int[][] {{-1}}, 1, 0, 1))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void ordersEqualCostAlternativesLexicographically() {
        int[][] weights = {
            {-1, 1, 1, 1, -1, -1},
            {-1, -1, -1, -1, 1, 0},
            {-1, -1, -1, -1, 1, -1},
            {-1, -1, -1, -1, 4, -1},
            {-1, -1, -1, -1, -1, -1},
            {-1, -1, -1, -1, 1, -1}
        };

        assertThat(YensKShortestPaths.kShortestPaths(weights, 0, 4, 3))
            .containsExactly(List.of(0, 1, 4), List.of(0, 1, 5, 4), List.of(0, 2, 4));
    }

    @Test
    void prioritizesLowerCostSpurCandidatesBeforeLexicographicTieBreaking() {
        int[][] weights = {
            {-1, 1, 1, -1, -1, -1},
            {-1, -1, -1, -1, 1, 0},
            {-1, -1, -1, -1, 4, -1},
            {-1, -1, -1, -1, -1, -1},
            {-1, -1, -1, -1, -1, -1},
            {-1, -1, -1, -1, 1, -1}
        };

        assertThat(YensKShortestPaths.kShortestPaths(weights, 0, 4, 3))
            .containsExactly(List.of(0, 1, 4), List.of(0, 1, 5, 4), List.of(0, 2, 4));
    }
}
