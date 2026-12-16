package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

class KnightsTourTest {
    @Test
    @Timeout(5)
    void resetCreatesAnEightByEightBoardWithSentinelBorder() {
        KnightsTour.resetBoard();

        assertThat(KnightsTour.total).isEqualTo(64);
        assertThat(KnightsTour.grid).hasDimensions(12, 12);
        for (int row = 0; row < 12; row++) {
            for (int column = 0; column < 12; column++) {
                boolean border = row < 2 || row > 9 || column < 2 || column > 9;
                assertThat(KnightsTour.grid[row][column]).isEqualTo(border ? -1 : 0);
            }
        }
    }

    @Test
    @Timeout(10)
    @Tag("suspected-bug")
    void findsATourWhoseConsecutiveCellsAreLegalKnightMoves() {
        KnightsTour.resetBoard();
        assertThat(KnightsTour.solve(2, 2, 1)).isTrue();

        Set<String> visited = new HashSet<>();
        visited.add("2,2");
        for (int[] cell : numberedCells()) {
            assertThat(visited.add(cell[1] + "," + cell[2])).isTrue();
        }
        assertThat(visited).hasSize(65);
        List<int[]> path = numberedCells();
        int previousRow = 2;
        int previousColumn = 2;
        for (int[] cell : path) {
            int row = cell[1];
            int column = cell[2];
            int rowDelta = Math.abs(row - previousRow);
            int columnDelta = Math.abs(column - previousColumn);
            assertThat(rowDelta == 1 && columnDelta == 2 || rowDelta == 2 && columnDelta == 1).isTrue();
            previousRow = row;
            previousColumn = column;
        }
    }

    private static List<int[]> numberedCells() {
        java.util.ArrayList<int[]> cells = new java.util.ArrayList<>();
        for (int row = 2; row <= 9; row++) {
            for (int column = 2; column <= 9; column++) {
                if (KnightsTour.grid[row][column] > 0) {
                    cells.add(new int[] {KnightsTour.grid[row][column], row, column});
                }
            }
        }
        cells.sort(java.util.Comparator.comparingInt(cell -> cell[0]));
        assertThat(cells).hasSize(64);
        return cells;
    }
}
