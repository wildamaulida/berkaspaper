package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

class KnightsTourTests {
    @AfterEach
    void resetGlobalBoard() {
        KnightsTour.resetBoard();
    }

    @Test
    void resetMarksTheInteriorAndItsBoundary() {
        KnightsTour.resetBoard();

        assertThat(KnightsTour.total).isEqualTo(64);
        assertThat(KnightsTour.grid[0][0]).isEqualTo(-1);
        assertThat(KnightsTour.grid[2][2]).isZero();
        assertThat(KnightsTour.grid[9][9]).isZero();
        assertThat(KnightsTour.grid[10][10]).isEqualTo(-1);
    }

    @Test
    void reportsOnlyLegalMovesAndCountsTheirOpenNeighbors() {
        KnightsTour.resetBoard();

        assertThat(KnightsTour.countNeighbors(2, 2)).isEqualTo(2);
        assertThat(KnightsTour.neighbors(2, 2)).extracting(move -> List.of(move[0], move[1]))
            .containsExactly(List.of(3, 4), List.of(4, 3));
        KnightsTour.grid[3][4] = 1;
        assertThat(KnightsTour.countNeighbors(2, 2)).isEqualTo(1);
        assertThat(KnightsTour.neighbors(2, 2)).extracting(move -> List.of(move[0], move[1]))
            .containsExactly(List.of(4, 3));
    }

    @Test
    void solvesAOneMoveReducedTourAndDetectsOrphans() {
        KnightsTour.resetBoard();
        KnightsTour.total = 1;
        KnightsTour.grid[2][2] = 1;

        assertThat(KnightsTour.solve(2, 2, 1)).isTrue();
        assertThat(KnightsTour.grid[3][4]).isEqualTo(1);

        KnightsTour.resetBoard();
        KnightsTour.total = 4;
        KnightsTour.grid[2][2] = 1;
        KnightsTour.grid[3][4] = 2;
        assertThat(KnightsTour.orphanDetected(2, 3, 4)).isFalse();
        KnightsTour.grid[4][3] = 3;
        KnightsTour.grid[4][2] = 1;
        KnightsTour.grid[5][3] = 1;
        KnightsTour.grid[5][5] = 1;
        KnightsTour.grid[4][6] = 1;
        KnightsTour.grid[2][6] = 1;
        KnightsTour.grid[3][4] = 0;
        assertThat(KnightsTour.orphanDetected(2, 2, 2)).isTrue();
    }

    @Test
    void distinguishesADeadEndBeforeTheTourIsCompleteFromItsFinalMove() {
        KnightsTour.resetBoard();
        KnightsTour.total = 64;
        KnightsTour.grid[3][4] = 1;
        KnightsTour.grid[4][3] = 1;

        assertThat(KnightsTour.solve(2, 2, 1)).isFalse();

        KnightsTour.total = 1;
        assertThat(KnightsTour.solve(2, 2, 1)).isFalse();
    }
}
