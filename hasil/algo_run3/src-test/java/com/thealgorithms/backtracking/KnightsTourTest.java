package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class KnightsTourTest {
    @Test
    void resetInitializesInteriorAndBoundaryAndCountsAvailableMoves() {
        KnightsTour.resetBoard();

        assertThat(KnightsTour.total).isEqualTo(64);
        assertThat(KnightsTour.grid[0][0]).isEqualTo(-1);
        assertThat(KnightsTour.grid[2][2]).isZero();
        assertThat(KnightsTour.countNeighbors(2, 2)).isEqualTo(2);
        assertThat(KnightsTour.neighbors(2, 2))
            .extracting(neighbor -> List.of(neighbor[0], neighbor[1], neighbor[2]))
            .containsExactly(List.of(3, 4, 6), List.of(4, 3, 6));
    }

    @Test
    void detectsBlockedAndLastMoveConditions() {
        KnightsTour.resetBoard();

        assertThat(KnightsTour.orphanDetected(KnightsTour.total - 1, 2, 2)).isFalse();
        assertThat(KnightsTour.solve(0, 0, 1)).isFalse();
        assertThat(KnightsTour.solve(2, 2, KnightsTour.total + 1)).isTrue();
    }

    @Test
    void detectsAnUnreachableNeighborAsAnOrphan() {
        KnightsTour.resetBoard();
        for (int row = 2; row <= 9; row++) {
            for (int column = 2; column <= 9; column++) {
                KnightsTour.grid[row][column] = -1;
            }
        }
        KnightsTour.grid[3][4] = 0;

        assertThat(KnightsTour.orphanDetected(1, 2, 2)).isTrue();
    }

    @Test
    void marksACompletedFinalMove() {
        KnightsTour.resetBoard();

        assertThat(KnightsTour.solve(2, 2, KnightsTour.total)).isTrue();
        assertThat(KnightsTour.grid[3][4]).isEqualTo(KnightsTour.total);
    }
}
