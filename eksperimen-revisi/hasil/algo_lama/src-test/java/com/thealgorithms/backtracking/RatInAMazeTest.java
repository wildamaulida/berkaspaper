package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.HashSet;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

class RatInAMazeTest {
    @Test
    @Timeout(2)
    void findsTheTwoKnownRoutesAndValidatesEveryPath() {
        int[][] maze = {
            {1, 0, 0, 0},
            {1, 1, 0, 1},
            {0, 1, 0, 0},
            {0, 1, 1, 1}
        };
        List<String> paths = RatInAMaze.findPaths(maze);

        assertThat(paths).containsExactly("DRDDRR");
        assertThat(new HashSet<>(paths)).hasSameSizeAs(paths);
        assertThat(paths).allSatisfy(path -> assertValidPath(maze, path));
    }

    @Test
    @Timeout(2)
    void handlesTrivialAndBlockedMazesAndThrowsExactValidationErrors() {
        assertThat(RatInAMaze.findPaths(new int[][] {{1}})).containsExactly("");
        assertThat(RatInAMaze.findPaths(new int[][] {{0}})).isEmpty();
        assertThat(RatInAMaze.findPaths(new int[][] {{1, 0}, {0, 1}})).isEmpty();
        assertThatThrownBy(() -> RatInAMaze.findPaths(null))
            .isExactlyInstanceOf(IllegalArgumentException.class)
            .hasMessage("Maze must not be null or empty.");
        assertThatThrownBy(() -> RatInAMaze.findPaths(new int[][] {{1, 1}, {1}}))
            .isExactlyInstanceOf(IllegalArgumentException.class)
            .hasMessage("Maze must be a square (n x n) matrix.");
    }

    private static void assertValidPath(int[][] maze, String path) {
        boolean[][] visited = new boolean[maze.length][maze.length];
        int row = 0;
        int column = 0;
        visited[row][column] = true;
        for (char direction : path.toCharArray()) {
            switch (direction) {
                case 'D' -> row++;
                case 'L' -> column--;
                case 'R' -> column++;
                case 'U' -> row--;
                default -> throw new AssertionError("Unexpected move: " + direction);
            }
            assertThat(row).isBetween(0, maze.length - 1);
            assertThat(column).isBetween(0, maze.length - 1);
            assertThat(maze[row][column]).isEqualTo(1);
            assertThat(visited[row][column]).isFalse();
            visited[row][column] = true;
        }
        assertThat(row).isEqualTo(maze.length - 1);
        assertThat(column).isEqualTo(maze.length - 1);
    }
}
