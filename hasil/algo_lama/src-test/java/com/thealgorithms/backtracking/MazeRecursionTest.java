package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayDeque;
import java.util.Queue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

class MazeRecursionTest {
    @Test
    @Timeout(2)
    void solvesBothStrategiesAndProducesAConnectedMarkedRoute() {
        for (int strategy = 0; strategy < 2; strategy++) {
            int[][] map = openMaze(4, 5);
            int[][] solved = strategy == 0
                ? MazeRecursion.solveMazeUsingFirstStrategy(map, 0, 0, 3, 4)
                : MazeRecursion.solveMazeUsingSecondStrategy(map, 0, 0, 3, 4);
            assertThat(solved).isSameAs(map);
            assertThat(solved[0][0]).isEqualTo(2);
            assertThat(solved[3][4]).isEqualTo(2);
            assertThat(countReachablePath(solved, 0, 0)).isGreaterThan(0);
            for (int[] row : solved) {
                for (int value : row) {
                    assertThat(value).isBetween(0, 3);
                }
            }
        }
    }

    @Test
    @Timeout(2)
    void returnsNullForBlockedRouteAndReportsExactValidationErrors() {
        int[][] blocked = openMaze(3, 3);
        blocked[0][1] = 1;
        blocked[1][0] = 1;
        assertThat(MazeRecursion.solveMazeUsingFirstStrategy(blocked, 0, 0, 2, 0)).isNull();
        assertThatThrownBy(() -> MazeRecursion.solveMazeUsingFirstStrategy(null))
            .isExactlyInstanceOf(IllegalArgumentException.class)
            .hasMessage("Maze must not be null or empty.");
        assertThatThrownBy(() -> MazeRecursion.solveMazeUsingSecondStrategy(new int[][] {{0, 0}, {0}}))
            .isExactlyInstanceOf(IllegalArgumentException.class)
            .hasMessage("Maze must be a non-empty rectangular matrix.");
        assertThatThrownBy(() -> MazeRecursion.solveMazeUsingFirstStrategy(openMaze(2, 2), -1, 0, 1, 1))
            .isExactlyInstanceOf(IllegalArgumentException.class)
            .hasMessage("Start and goal coordinates must be inside the maze.");
    }

    private static int[][] openMaze(int rows, int columns) {
        return new int[rows][columns];
    }

    private static int countReachablePath(int[][] map, int startRow, int startColumn) {
        boolean[][] seen = new boolean[map.length][map[0].length];
        Queue<int[]> queue = new ArrayDeque<>();
        queue.add(new int[] {startRow, startColumn});
        seen[startRow][startColumn] = true;
        int count = 0;
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!queue.isEmpty()) {
            int[] current = queue.remove();
            count++;
            for (int[] direction : directions) {
                int row = current[0] + direction[0];
                int column = current[1] + direction[1];
                if (row >= 0 && row < map.length && column >= 0 && column < map[0].length
                    && map[row][column] == 2 && !seen[row][column]) {
                    seen[row][column] = true;
                    queue.add(new int[] {row, column});
                }
            }
        }
        return count;
    }
}
