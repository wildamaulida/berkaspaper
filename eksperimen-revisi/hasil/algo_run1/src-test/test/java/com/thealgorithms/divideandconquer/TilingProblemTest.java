package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

class TilingProblemTest {

    @Test
    void shouldLeaveOneCellBoardEmpty() {
        assertThat(TilingProblem.solveTiling(1, 0, 0)).isDeepEqualTo(new int[][] {{0}});
    }

    @Test
    void shouldTileTwoByTwoBoardForEveryMissingCorner() {
        for (int missingRow = 0; missingRow < 2; missingRow++) {
            for (int missingCol = 0; missingCol < 2; missingCol++) {
                assertValidTiling(TilingProblem.solveTiling(2, missingRow, missingCol), missingRow, missingCol);
            }
        }
    }

    @Test
    void shouldTileLargerBoardsWithoutCoveringTheMissingCell() {
        for (int missingRow = 0; missingRow < 4; missingRow++) {
            for (int missingCol = 0; missingCol < 4; missingCol++) {
                assertValidTiling(TilingProblem.solveTiling(4, missingRow, missingCol), missingRow, missingCol);
            }
        }
    }

    private static void assertValidTiling(int[][] board, int missingRow, int missingCol) {
        Map<Integer, Integer> tileCounts = new HashMap<>();
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                if (row == missingRow && col == missingCol) {
                    assertThat(board[row][col]).isZero();
                } else {
                    assertThat(board[row][col]).isPositive();
                    tileCounts.merge(board[row][col], 1, Integer::sum);
                }
            }
        }
        assertThat(tileCounts.values()).allSatisfy(count -> assertThat(count).isEqualTo(3));
        assertThat(tileCounts.values()).hasSize(board.length * board.length / 3);
    }
}
