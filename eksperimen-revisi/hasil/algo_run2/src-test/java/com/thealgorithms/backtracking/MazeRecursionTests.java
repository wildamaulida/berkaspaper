package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class MazeRecursionTests {
    @Test
    void solvesWithBothDirectionStrategiesAndMarksTheRoute() {
        int[][] first = {{0, 0}, {0, 0}};
        int[][] second = {{0, 0}, {0, 0}};

        assertThat(MazeRecursion.solveMazeUsingFirstStrategy(first, 0, 0, 1, 1)).isSameAs(first);
        assertArrayEquals(new int[][] {{2, 0}, {2, 2}}, first);
        assertThat(MazeRecursion.solveMazeUsingSecondStrategy(second, 0, 0, 1, 1)).isSameAs(second);
        assertArrayEquals(new int[][] {{2, 2}, {0, 2}}, second);
    }

    @Test
    void marksDeadEndsAndHandlesAlreadyReachedOrBlockedGoals() {
        int[][] deadEnd = {{0, 0, 1}, {1, 0, 1}, {1, 1, 0}};
        assertThat(MazeRecursion.solveMazeUsingFirstStrategy(deadEnd, 0, 0, 2, 2)).isNull();
        assertArrayEquals(new int[][] {{3, 3, 1}, {1, 3, 1}, {1, 1, 0}}, deadEnd);

        int[][] reached = {{0}};
        assertThat(MazeRecursion.solveMazeUsingSecondStrategy(reached, 0, 0, 0, 0)).isSameAs(reached);
        assertArrayEquals(new int[][] {{2}}, reached);
        int[][] fixedFirstGoalReached = new int[7][6];
        fixedFirstGoalReached[6][5] = 2;
        assertThat(MazeRecursion.solveMazeUsingFirstStrategy(fixedFirstGoalReached)).isSameAs(fixedFirstGoalReached);
        int[][] fixedGoalReached = new int[7][6];
        fixedGoalReached[6][5] = 2;
        assertThat(MazeRecursion.solveMazeUsingSecondStrategy(fixedGoalReached)).isSameAs(fixedGoalReached);
        int[][] blockedStart = {{1}};
        assertThat(MazeRecursion.solveMazeUsingFirstStrategy(blockedStart, 0, 0, 0, 0)).isNull();
    }

    @Test
    void fixedFirstStrategySolvesAnOpenMaze() {
        int[][] maze = new int[7][6];

        assertThat(MazeRecursion.solveMazeUsingFirstStrategy(maze)).isSameAs(maze);
        assertThat(maze[6][5]).isEqualTo(2);
    }

    @Test
    void fixedEndpointsAndInputValidationAreHandled() {
        assertThat(MazeRecursion.solveMazeUsingFirstStrategy(new int[2][2])).isNull();
        assertThat(MazeRecursion.solveMazeUsingSecondStrategy(new int[7][6])).isNotNull();
        assertThrows(IllegalArgumentException.class, () -> MazeRecursion.solveMazeUsingFirstStrategy(null));
        assertThrows(IllegalArgumentException.class, () -> MazeRecursion.solveMazeUsingSecondStrategy(new int[0][0]));
        assertThrows(IllegalArgumentException.class, () -> MazeRecursion.solveMazeUsingFirstStrategy(new int[][] {{0, 0}, {0}}));
        assertThrows(IllegalArgumentException.class, () -> MazeRecursion.solveMazeUsingFirstStrategy(new int[2][2], -1, 0, 1, 1));
    }
}
