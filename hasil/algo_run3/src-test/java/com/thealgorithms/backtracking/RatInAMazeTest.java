package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class RatInAMazeTest {
    @Test
    void findsAllPathsInDeterministicDirectionOrder() {
        int[][] maze = {{1, 0, 0, 0}, {1, 1, 0, 1}, {0, 1, 0, 0}, {0, 1, 1, 1}};

        assertThat(RatInAMaze.findPaths(maze)).containsExactly("DRDDRR");
        assertThat(maze).isDeepEqualTo(new int[][] {{1, 0, 0, 0}, {1, 1, 0, 1}, {0, 1, 0, 0}, {0, 1, 1, 1}});
    }

    @Test
    void handlesSingleCellBlockedEndpointsAndNoRoute() {
        assertThat(RatInAMaze.findPaths(new int[][] {{1}})).containsExactly("");
        assertThat(RatInAMaze.findPaths(new int[][] {{0}})).isEmpty();
        assertThat(RatInAMaze.findPaths(new int[][] {{1, 0}, {0, 1}})).isEmpty();
        assertThat(RatInAMaze.findPaths(new int[][] {{1, 1}, {1, 1}})).containsExactly("DR", "RD");
    }

    @Test
    void rejectsNullEmptyAndNonSquareMazes() {
        assertThatThrownBy(() -> RatInAMaze.findPaths(null)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> RatInAMaze.findPaths(new int[0][0])).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> RatInAMaze.findPaths(new int[][] {{1, 0, 1}, {1, 1, 0}})).isInstanceOf(IllegalArgumentException.class);
    }
}
