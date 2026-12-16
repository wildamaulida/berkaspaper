package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class TilingProblemBehaviorTest {

    @Test
    void sizeOneBoardContainsOnlyTheMissingSquare() {
        assertThat(TilingProblem.solveTiling(1, 0, 0)[0]).containsExactly(0);
    }

    @Test
    void tilesTheSmallestBoardWithOneLShapedTile() {
        int[][] board = TilingProblem.solveTiling(2, 1, 0);
        assertThat(board[0][0]).isEqualTo(board[0][1]).isEqualTo(board[1][1]).isNotZero();
        assertThat(board[1][0]).isZero();
        assertBoardHasOneMissingCellAndCompleteTiles(board, 1, 0);
    }

    @ParameterizedTest
    @CsvSource({"0, 0", "0, 3", "3, 0", "3, 3"})
    void tilesEveryQuadrantOfAFourByFourBoard(int missingRow, int missingColumn) {
        int[][] board = TilingProblem.solveTiling(4, missingRow, missingColumn);
        assertBoardHasOneMissingCellAndCompleteTiles(board, missingRow, missingColumn);
    }

    private static void assertBoardHasOneMissingCellAndCompleteTiles(int[][] board, int missingRow, int missingColumn) {
        assertThat(board.length).isGreaterThan(0);
        Map<Integer, Integer> frequencies = new HashMap<>();
        int zeroCount = 0;
        for (int row = 0; row < board.length; row++) {
            assertThat(board[row]).hasSize(board.length);
            for (int column = 0; column < board.length; column++) {
                int label = board[row][column];
                if (label == 0) {
                    zeroCount++;
                    assertThat(row).isEqualTo(missingRow);
                    assertThat(column).isEqualTo(missingColumn);
                } else {
                    frequencies.merge(label, 1, Integer::sum);
                }
            }
        }

        assertThat(zeroCount).isEqualTo(1);
        for (int count : frequencies.values()) {
            assertThat(count).isEqualTo(3);
        }
    }
}
