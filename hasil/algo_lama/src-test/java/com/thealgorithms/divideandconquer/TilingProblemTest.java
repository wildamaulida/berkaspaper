package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

final class TilingProblemTest {
    @Test
    void shouldTilePowerOfTwoBoardsWithEveryMissingSquareLocation() {
        for (int size : new int[] {1, 2, 4, 8}) {
            int[][] missingSquares = {{0, 0}, {size - 1, size - 1}, {0, size - 1}, {size - 1, 0}, {size / 2, size / 2}};
            for (int[] missing : missingSquares) {
                int[][] board = TilingProblem.solveTiling(size, missing[0], missing[1]);
                assertValidTiling(board, missing[0], missing[1]);
            }
        }
    }

    @Test
    void shouldReturnAOneCellBoardWithTheMissingCellUntouched() {
        assertThat(TilingProblem.solveTiling(1, 0, 0)).isDeepEqualTo(new int[][] {{0}});
    }

    private static void assertValidTiling(int[][] board, int missingRow, int missingColumn) {
        Map<Integer, Integer> tileCounts = new HashMap<>();
        Map<Integer, int[]> bounds = new HashMap<>();
        for (int row = 0; row < board.length; row++) {
            for (int column = 0; column < board.length; column++) {
                int tile = board[row][column];
                if (row == missingRow && column == missingColumn) {
                    assertThat(tile).isZero();
                } else {
                    assertThat(tile).isPositive();
                    tileCounts.merge(tile, 1, Integer::sum);
                    int[] tileBounds = bounds.get(tile);
                    if (tileBounds == null) {
                        tileBounds = new int[] {row, row, column, column};
                        bounds.put(tile, tileBounds);
                    }
                    tileBounds[0] = Math.min(tileBounds[0], row);
                    tileBounds[1] = Math.max(tileBounds[1], row);
                    tileBounds[2] = Math.min(tileBounds[2], column);
                    tileBounds[3] = Math.max(tileBounds[3], column);
                }
            }
        }
        assertThat(tileCounts).hasSize((board.length * board.length - 1) / 3);
        assertThat(tileCounts.values()).allSatisfy(count -> assertThat(count).isEqualTo(3));
        assertThat(bounds.values()).allSatisfy(tileBounds -> {
            assertThat(tileBounds[1] - tileBounds[0]).isEqualTo(1);
            assertThat(tileBounds[3] - tileBounds[2]).isEqualTo(1);
        });
    }
}
