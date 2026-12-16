package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class MazeRecursionTest {
    @Test
    void strategiesMarkTheirDeterministicPath() {
        int[][] first = {{0, 0}, {0, 0}};
        int[][] second = {{0, 0}, {0, 0}};

        assertThat(MazeRecursion.solveMazeUsingFirstStrategy(first, 0, 0, 1, 1)).isSameAs(first);
        assertThat(first).isDeepEqualTo(new int[][] {{2, 0}, {2, 2}});
        assertThat(MazeRecursion.solveMazeUsingSecondStrategy(second, 0, 0, 1, 1)).isSameAs(second);
        assertThat(second).isDeepEqualTo(new int[][] {{2, 2}, {0, 2}});
    }

    @Test
    void marksDeadEndsAndReturnsNullWhenNoPathExists() {
        int[][] map = {{0, 1}, {0, 1}};

        assertThat(MazeRecursion.solveMazeUsingFirstStrategy(map, 0, 0, 1, 1)).isNull();
        assertThat(map).isDeepEqualTo(new int[][] {{3, 1}, {3, 1}});
    }

    @Test
    void validatesMapsAndCoordinates() {
        assertThatThrownBy(() -> MazeRecursion.solveMazeUsingFirstStrategy(null, 0, 0, 0, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> MazeRecursion.solveMazeUsingSecondStrategy(new int[0][0], 0, 0, 0, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> MazeRecursion.solveMazeUsingFirstStrategy(new int[][] {{0}, {0, 0}}, 0, 0, 1, 0))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> MazeRecursion.solveMazeUsingSecondStrategy(new int[][] {{0}}, -1, 0, 0, 0))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void fixedEndpointOverloadsHandleOutOfBoundsAndAlreadyReachedGoal() {
        assertThat(MazeRecursion.solveMazeUsingFirstStrategy(new int[6][6])).isNull();
        int[][] map = new int[7][6];
        map[6][5] = 2;
        assertThat(MazeRecursion.solveMazeUsingSecondStrategy(map)).isSameAs(map);
    }

    @Test
    void fixedEndpointAndSameCellRoutesAreMarked() {
        int[][] fixedEndpointMap = new int[7][6];
        assertThat(MazeRecursion.solveMazeUsingFirstStrategy(fixedEndpointMap)).isSameAs(fixedEndpointMap);
        assertThat(fixedEndpointMap[1][1]).isEqualTo(2);
        assertThat(fixedEndpointMap[6][5]).isEqualTo(2);

        int[][] sameCellMap = {{0}};
        assertThat(MazeRecursion.solveMazeUsingSecondStrategy(sameCellMap, 0, 0, 0, 0)).isSameAs(sameCellMap);
        assertThat(sameCellMap).isDeepEqualTo(new int[][] {{2}});
    }

    @Test
    void blockedStartCannotBeUsed() {
        int[][] map = {{1}};

        assertThat(MazeRecursion.solveMazeUsingFirstStrategy(map, 0, 0, 0, 0)).isNull();
        assertThat(map).isDeepEqualTo(new int[][] {{1}});
    }
}
