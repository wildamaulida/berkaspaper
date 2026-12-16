package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

class SudokuSolverTest {
    @Test
    @Timeout(5)
    void solvesPuzzleAndPreservesEveryGivenClue() {
        int[][] board = {
            {5, 3, 0, 0, 7, 0, 0, 0, 0},
            {6, 0, 0, 1, 9, 5, 0, 0, 0},
            {0, 9, 8, 0, 0, 0, 0, 6, 0},
            {8, 0, 0, 0, 6, 0, 0, 0, 3},
            {4, 0, 0, 8, 0, 3, 0, 0, 1},
            {7, 0, 0, 0, 2, 0, 0, 0, 6},
            {0, 6, 0, 0, 0, 0, 2, 8, 0},
            {0, 0, 0, 4, 1, 9, 0, 0, 5},
            {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };
        int[][] clues = copy(board);

        assertThat(SudokuSolver.solveSudoku(board)).isTrue();

        for (int index = 0; index < 9; index++) {
            assertThat(board[index]).containsExactlyInAnyOrder(1, 2, 3, 4, 5, 6, 7, 8, 9);
            int[] column = new int[9];
            for (int row = 0; row < 9; row++) {
                column[row] = board[row][index];
                if (clues[row][index] != 0) {
                    assertThat(board[row][index]).isEqualTo(clues[row][index]);
                }
            }
            assertThat(column).containsExactlyInAnyOrder(1, 2, 3, 4, 5, 6, 7, 8, 9);
        }
        for (int row = 0; row < 9; row += 3) {
            for (int column = 0; column < 9; column += 3) {
                int[] box = new int[9];
                int index = 0;
                for (int boxRow = row; boxRow < row + 3; boxRow++) {
                    for (int boxColumn = column; boxColumn < column + 3; boxColumn++) {
                        box[index++] = board[boxRow][boxColumn];
                    }
                }
                assertThat(box).containsExactlyInAnyOrder(1, 2, 3, 4, 5, 6, 7, 8, 9);
            }
        }
    }

    @Test
    @Timeout(2)
    void rejectsInvalidDimensionsAndReportsUnsolvableBoard() {
        assertThat(SudokuSolver.solveSudoku(null)).isFalse();
        assertThat(SudokuSolver.solveSudoku(new int[8][9])).isFalse();
        assertThat(SudokuSolver.solveSudoku(new int[9][8])).isFalse();
        int[][] unsolvable = {
            {0, 1, 2, 3, 4, 6, 7, 8, 9},
            {5, 7, 2, 1, 9, 5, 3, 4, 8},
            {1, 9, 8, 3, 4, 2, 5, 6, 7},
            {8, 5, 9, 7, 6, 1, 4, 2, 3},
            {4, 2, 6, 8, 5, 3, 7, 9, 1},
            {7, 1, 3, 9, 2, 4, 8, 5, 6},
            {9, 6, 1, 5, 3, 7, 2, 8, 4},
            {2, 8, 7, 4, 1, 9, 6, 3, 5},
            {3, 4, 5, 2, 8, 6, 1, 7, 9}
        };
        assertThat(SudokuSolver.solveSudoku(unsolvable)).isFalse();
    }

    @Test
    @Tag("suspected-bug")
    void rejectsCompletedBoardsThatViolateSudokuRules() {
        int[][] invalidCompleteBoard = {
            {1, 3, 4, 6, 7, 8, 9, 1, 2},
            {6, 7, 2, 1, 9, 5, 3, 4, 8},
            {5, 9, 8, 3, 4, 2, 5, 6, 7},
            {8, 5, 9, 7, 6, 1, 4, 2, 3},
            {4, 2, 6, 8, 5, 3, 7, 9, 1},
            {7, 1, 3, 9, 2, 4, 8, 5, 6},
            {9, 6, 1, 5, 3, 7, 2, 8, 4},
            {2, 8, 7, 4, 1, 9, 6, 3, 5},
            {3, 4, 5, 2, 8, 6, 1, 7, 9}
        };
        assertThat(SudokuSolver.solveSudoku(invalidCompleteBoard)).isFalse();
    }

    private static int[][] copy(int[][] board) {
        int[][] copy = new int[board.length][];
        for (int row = 0; row < board.length; row++) {
            copy[row] = board[row].clone();
        }
        return copy;
    }
}
