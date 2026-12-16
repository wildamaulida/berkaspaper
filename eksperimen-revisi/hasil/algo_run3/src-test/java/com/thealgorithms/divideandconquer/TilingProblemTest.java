package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class TilingProblemTest {
    @Test
    void tilesTwoByTwoBoardAroundTheMissingSquare() {
        int[][] board = TilingProblem.solveTiling(2, 0, 0);

        assertThat(board[0][0]).isZero();
        assertThat(board[0][1]).isPositive();
        assertThat(board[1][0]).isEqualTo(board[0][1]);
        assertThat(board[1][1]).isEqualTo(board[0][1]);
    }

    @Test
    void tilesFourByFourBoardWithEachLShapedTileUsedThreeTimes() {
        int[][] board = TilingProblem.solveTiling(4, 2, 1);
        Map<Integer, Long> counts = Arrays.stream(board).flatMapToInt(Arrays::stream).boxed()
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        assertThat(board).hasDimensions(4, 4);
        assertThat(board[2][1]).isZero();
        assertThat(counts).containsEntry(0, 1L);
        assertThat(counts.entrySet()).filteredOn(entry -> entry.getKey() != 0).allSatisfy(entry -> assertThat(entry.getValue()).isEqualTo(3));
        assertThat(counts).hasSize(6);
    }

    @Test
    void handlesTheOneCellBoard() {
        assertThat(TilingProblem.solveTiling(1, 0, 0)).isEqualTo(new int[][] {{0}});
    }

    @Test
    @Tag("suspected-bug")
    void rejectsAnOddSizedBoard() {
        assertThatThrownBy(() -> TilingProblem.solveTiling(3, 0, 0)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @Tag("suspected-bug")
    void rejectsMissingCellOutsideBoard() {
        assertThatThrownBy(() -> TilingProblem.solveTiling(2, 2, 2)).isInstanceOf(IllegalArgumentException.class);
    }
}
