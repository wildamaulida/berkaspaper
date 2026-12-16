package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatInAMazeTests {
    @Test
    void returnsAllPathsInDirectionOrderWithoutRevisitingCells() {
        assertThat(RatInAMaze.findPaths(new int[][] {{1, 1}, {1, 1}})).containsExactly("DR", "RD");
    }

    @Test
    void handlesSingleCellAndBlockedEndpoints() {
        assertThat(RatInAMaze.findPaths(new int[][] {{1}})).containsExactly("");
        assertThat(RatInAMaze.findPaths(new int[][] {{0}})).isEmpty();
        assertThat(RatInAMaze.findPaths(new int[][] {{1, 0}, {1, 0}})).isEmpty();
        assertThat(RatInAMaze.findPaths(new int[][] {{1, 1}, {0, 1}})).containsExactly("RD");
    }

    @Test
    void exploresAValidLeftMoveWithoutRevisitingThePreviousRoute() {
        int[][] maze = {
            {1, 1, 0, 0},
            {1, 1, 0, 0},
            {1, 1, 1, 1},
            {0, 0, 0, 1},
        };

        assertThat(RatInAMaze.findPaths(maze)).contains("RDLDRRRD");
    }

    @Test
    void exploresAValidUpMoveWithoutRevisitingThePreviousRoute() {
        int[][] maze = {
            {1, 1, 1, 0},
            {1, 1, 1, 0},
            {0, 0, 1, 1},
            {0, 0, 0, 1},
        };

        assertThat(RatInAMaze.findPaths(maze)).contains("DRURDDRD");
    }

    @Test
    void rejectsNullEmptyAndNonSquareMazes() {
        assertThrows(IllegalArgumentException.class, () -> RatInAMaze.findPaths(null));
        assertThrows(IllegalArgumentException.class, () -> RatInAMaze.findPaths(new int[0][0]));
        assertThrows(IllegalArgumentException.class, () -> RatInAMaze.findPaths(new int[][] {{1, 1}}));
    }
}
