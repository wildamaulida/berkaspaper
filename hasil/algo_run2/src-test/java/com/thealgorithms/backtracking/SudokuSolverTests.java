package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.Test;

class SudokuSolverTests {
    @Test
    void solvesAnAlmostCompleteBoardWithoutChangingGivenCells() {
        int[][] board = {
            {0, 2, 3, 4, 5, 6, 7, 8, 9},
            {4, 5, 6, 7, 8, 9, 1, 2, 3},
            {7, 8, 9, 1, 2, 3, 4, 5, 6},
            {2, 3, 4, 5, 6, 7, 8, 9, 1},
            {5, 6, 7, 8, 9, 1, 2, 3, 4},
            {8, 9, 1, 2, 3, 4, 5, 6, 7},
            {3, 4, 5, 6, 7, 8, 9, 1, 2},
            {6, 7, 8, 9, 1, 2, 3, 4, 5},
            {9, 1, 2, 3, 4, 5, 6, 7, 8},
        };

        assertThat(SudokuSolver.solveSudoku(board)).isTrue();
        assertThat(board[0]).containsExactly(1, 2, 3, 4, 5, 6, 7, 8, 9);
    }

    @Test
    void returnsFalseForInvalidShapeOrAnUnsolvableBoard() {
        assertThat(SudokuSolver.solveSudoku(null)).isFalse();
        assertThat(SudokuSolver.solveSudoku(new int[0][0])).isFalse();
        int[][] jagged = new int[9][9];
        jagged[8] = new int[8];
        assertThat(SudokuSolver.solveSudoku(jagged)).isFalse();

        int[][] impossible = new int[9][9];
        for (int i = 1; i <= 8; i++) {
            impossible[0][i] = i;
        }
        impossible[1][0] = 9;
        assertThat(SudokuSolver.solveSudoku(impossible)).isFalse();
        assertThat(impossible[0][0]).isZero();
    }

    @Test
    void rejectsCandidateAlreadyPresentInItsSubgrid() {
        int[][] board = {
            {0, 2, 3, 4, 5, 6, 7, 8, 9},
            {4, 1, 6, 7, 8, 9, 1, 2, 3},
            {7, 8, 9, 1, 2, 3, 4, 5, 6},
            {2, 3, 4, 5, 6, 7, 8, 9, 1},
            {5, 6, 7, 8, 9, 1, 2, 3, 4},
            {8, 9, 1, 2, 3, 4, 5, 6, 7},
            {3, 4, 5, 6, 7, 8, 9, 1, 2},
            {6, 7, 8, 9, 1, 2, 3, 4, 5},
            {9, 1, 2, 3, 4, 5, 6, 7, 8},
        };

        assertThat(SudokuSolver.solveSudoku(board)).isFalse();
        assertThat(board[0][0]).isZero();
    }

    @Test
    void acceptsACompletedBoard() {
        int[][] completed = {
            {1, 2, 3, 4, 5, 6, 7, 8, 9},
            {4, 5, 6, 7, 8, 9, 1, 2, 3},
            {7, 8, 9, 1, 2, 3, 4, 5, 6},
            {2, 3, 4, 5, 6, 7, 8, 9, 1},
            {5, 6, 7, 8, 9, 1, 2, 3, 4},
            {8, 9, 1, 2, 3, 4, 5, 6, 7},
            {3, 4, 5, 6, 7, 8, 9, 1, 2},
            {6, 7, 8, 9, 1, 2, 3, 4, 5},
            {9, 1, 2, 3, 4, 5, 6, 7, 8},
        };
        assertThat(SudokuSolver.solveSudoku(completed)).isTrue();
    }

    @Test
    void printBoardSeparatesThreeByThreeBlocks() {
        int[][] board = new int[9][9];
        for (int row = 0; row < board.length; row++) {
            for (int column = 0; column < board[row].length; column++) {
                board[row][column] = column + 1;
            }
        }

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try (PrintStream captured = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(captured);
            SudokuSolver.printBoard(board);
        } finally {
            System.setOut(original);
        }

        String row = "123|456|789";
        String expected = String.join(
            System.lineSeparator(),
            List.of(row, row, row, "-----------", row, row, row, "-----------", row, row, row))
            + System.lineSeparator();
        assertThat(output.toString(StandardCharsets.UTF_8)).isEqualTo(expected);
    }
}
