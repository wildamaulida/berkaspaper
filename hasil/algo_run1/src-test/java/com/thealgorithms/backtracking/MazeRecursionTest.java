package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

class MazeRecursionTest {
    @Test
    void bothStrategiesMarkAReachableRouteAndDeadEnds() {
        int[][] first = {{0, 0, 0}, {0, 0, 0}};
        int[][] second = {{0, 0, 0}, {0, 0, 0}};

        assertThat(MazeRecursion.solveMazeUsingFirstStrategy(first, 0, 0, 1, 2)).isSameAs(first);
        assertThat(Arrays.deepToString(first)).isEqualTo("[[2, 0, 0], [2, 2, 2]]");
        assertThat(MazeRecursion.solveMazeUsingSecondStrategy(second, 0, 0, 1, 2)).isSameAs(second);
        assertThat(Arrays.deepToString(second)).isEqualTo("[[2, 2, 2], [0, 0, 2]]");

        int[][] deadEnd = {{0, 1}, {1, 0}};
        assertThat(MazeRecursion.solveMazeUsingFirstStrategy(deadEnd, 0, 0, 1, 1)).isNull();
        assertThat(Arrays.deepToString(deadEnd)).isEqualTo("[[3, 1], [1, 0]]");
    }

    @Test
    void handlesEqualStartAndGoalAndFixedEndpoints() {
        int[][] oneCell = {{0}};
        assertThat(MazeRecursion.solveMazeUsingSecondStrategy(oneCell, 0, 0, 0, 0)).isSameAs(oneCell);
        assertThat(Arrays.deepToString(oneCell)).isEqualTo("[[2]]");

        int[][] solved = new int[7][6];
        assertThat(MazeRecursion.solveMazeUsingFirstStrategy(solved)).isSameAs(solved);
        assertThat(solved[1][1]).isEqualTo(2);
        assertThat(solved[6][5]).isEqualTo(2);
        assertThat(MazeRecursion.solveMazeUsingSecondStrategy(new int[2][2])).isNull();
        int[][] alreadySolved = new int[7][6];
        alreadySolved[6][5] = 2;
        assertThat(MazeRecursion.solveMazeUsingSecondStrategy(alreadySolved)).isSameAs(alreadySolved);
    }

    @Test
    void rejectsMalformedMazesAndOutOfBoundsCoordinates() {
        assertThatIllegalArgumentException().isThrownBy(() -> MazeRecursion.solveMazeUsingFirstStrategy(null));
        assertThatIllegalArgumentException().isThrownBy(() -> MazeRecursion.solveMazeUsingSecondStrategy(new int[0][0]));
        assertThatIllegalArgumentException().isThrownBy(() -> MazeRecursion.solveMazeUsingFirstStrategy(new int[][] {{0}, {0, 0}}));
        assertThatIllegalArgumentException().isThrownBy(() -> MazeRecursion.solveMazeUsingFirstStrategy(new int[][] {{0}}, -1, 0, 0, 0));
        assertThat(MazeRecursion.solveMazeUsingFirstStrategy(new int[7][5])).isNull();
    }
}
