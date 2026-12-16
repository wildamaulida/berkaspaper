package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class SudokuSolverTest {
    @Test
    void solvesPuzzleAndLeavesSolvedBoard() {
        int[][] board = {
            {5, 3, 4, 6, 7, 8, 9, 1, 0},
            {6, 7, 2, 1, 9, 5, 3, 4, 8},
            {1, 9, 8, 3, 4, 2, 5, 6, 7},
            {8, 5, 9, 7, 6, 1, 4, 2, 3},
            {4, 2, 6, 8, 5, 3, 7, 9, 1},
            {7, 1, 3, 9, 2, 4, 8, 5, 6},
            {9, 6, 1, 5, 3, 7, 2, 8, 4},
            {2, 8, 7, 4, 1, 9, 6, 3, 5},
            {3, 4, 5, 2, 8, 6, 1, 7, 9}
        };

        assertThat(SudokuSolver.solveSudoku(board)).isTrue();
        assertThat(board[0]).containsExactly(5, 3, 4, 6, 7, 8, 9, 1, 2);
    }

    @Test
    void rejectsNullAndWrongSizedBoards() {
        assertThat(SudokuSolver.solveSudoku(null)).isFalse();
        assertThat(SudokuSolver.solveSudoku(new int[8][9])).isFalse();
        assertThat(SudokuSolver.solveSudoku(new int[9][8])).isFalse();
    }

    @Test
    void fillsSeveralEmptyCellsAndPrintsBoard() {
        int[][] board = {
            {0, 3, 4, 6, 7, 8, 9, 1, 2},
            {6, 0, 2, 1, 9, 5, 3, 4, 8},
            {1, 9, 0, 3, 4, 2, 5, 6, 7},
            {8, 5, 9, 7, 6, 1, 4, 2, 3},
            {4, 2, 6, 8, 5, 3, 7, 9, 1},
            {7, 1, 3, 9, 2, 4, 8, 5, 6},
            {9, 6, 1, 5, 3, 7, 2, 8, 4},
            {2, 8, 7, 4, 1, 9, 6, 3, 5},
            {3, 4, 5, 2, 8, 6, 1, 7, 9}
        };
        assertThat(SudokuSolver.solveSudoku(board)).isTrue();
        assertThat(board[0][0]).isEqualTo(5);
        assertThat(board[1][1]).isEqualTo(7);
        assertThat(board[2][2]).isEqualTo(8);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        try (PrintStream captured = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(captured);
            SudokuSolver.printBoard(board);
        } finally {
            System.setOut(originalOut);
        }
        List<String> rows = new ArrayList<>();
        for (int rowIndex = 0; rowIndex < board.length; rowIndex++) {
            int[] row = board[rowIndex];
            rows.add(String.format("%d%d%d|%d%d%d|%d%d%d", row[0], row[1], row[2], row[3], row[4], row[5], row[6], row[7], row[8]));
            if ((rowIndex + 1) % 3 == 0 && rowIndex < board.length - 1) {
                rows.add("-----------");
            }
        }
        assertThat(output.toString(StandardCharsets.UTF_8)).isEqualTo(String.join(System.lineSeparator(), rows) + System.lineSeparator());
    }

    @Test
    @Tag("suspected-bug")
    void rejectsAlreadyInvalidCompletedBoard() {
        int[][] board = new int[9][9];
        for (int row = 0; row < board.length; row++) {
            for (int column = 0; column < board[row].length; column++) {
                board[row][column] = (row * 3 + row / 3 + column) % 9 + 1;
            }
        }
        board[0][1] = board[0][0];

        assertThat(SudokuSolver.solveSudoku(board)).isFalse();
    }
}
