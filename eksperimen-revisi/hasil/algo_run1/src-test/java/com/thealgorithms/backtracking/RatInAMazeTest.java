package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

class RatInAMazeTest {
    @Test
    void returnsAllPathsInDirectionTraversalOrder() {
        int[][] maze = {{1, 1}, {1, 1}};

        assertThat(RatInAMaze.findPaths(maze)).containsExactly("DR", "RD");
        assertThat(Arrays.deepToString(maze)).isEqualTo("[[1, 1], [1, 1]]");
    }

    @Test
    void returnsNoPathWhenEitherEndpointIsBlockedOrNoRouteExists() {
        assertThat(RatInAMaze.findPaths(new int[][] {{0, 1}, {1, 1}})).isEmpty();
        assertThat(RatInAMaze.findPaths(new int[][] {{1, 1}, {1, 0}})).isEmpty();
        assertThat(RatInAMaze.findPaths(new int[][] {{1, 0}, {0, 1}})).isEmpty();
        assertThat(RatInAMaze.findPaths(new int[][] {{1}})).containsExactly("");
    }

    @Test
    void rejectsNullEmptyAndNonSquareMazes() {
        assertThatIllegalArgumentException().isThrownBy(() -> RatInAMaze.findPaths(null));
        assertThatIllegalArgumentException().isThrownBy(() -> RatInAMaze.findPaths(new int[0][0]));
        assertThatIllegalArgumentException().isThrownBy(() -> RatInAMaze.findPaths(new int[][] {{1, 1}, {1}}));
    }
}
