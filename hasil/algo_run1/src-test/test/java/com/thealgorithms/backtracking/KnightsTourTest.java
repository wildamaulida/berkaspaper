package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class KnightsTourTest {
    @BeforeEach
    void resetBoard() {
        KnightsTour.resetBoard();
    }

    @Test
    void resetCreatesAnEightByEightInteriorWithBlockedBuffer() {
        assertThat(KnightsTour.grid).hasDimensions(12, 12);
        assertThat(KnightsTour.total).isEqualTo(64);
        assertThat(KnightsTour.grid[0][2]).isEqualTo(-1);
        assertThat(KnightsTour.grid[2][2]).isZero();
        assertThat(KnightsTour.grid[9][9]).isZero();
        assertThat(KnightsTour.grid[10][9]).isEqualTo(-1);
    }

    @Test
    void enumeratesAvailableMovesAndCountsTheirOpenNeighbors() {
        Set<String> moves = KnightsTour.neighbors(2, 2).stream()
            .map(move -> move[0] + "," + move[1])
            .collect(Collectors.toSet());

        assertThat(moves).containsExactlyInAnyOrder("3,4", "4,3");
        assertThat(KnightsTour.countNeighbors(2, 2)).isEqualTo(2);
        assertThat(KnightsTour.countNeighbors(3, 4)).isEqualTo(6);
        assertThat(KnightsTour.neighbors(2, 2)).allSatisfy(move -> assertThat(move).hasSize(3));
    }

    @Test
    void detectsAnOrphanAndCanBacktrackWhenNoMoveIsAvailable() {
        Arrays.stream(KnightsTour.grid).forEach(row -> Arrays.fill(row, -1));
        KnightsTour.grid[2][2] = 1;
        KnightsTour.grid[3][4] = 0;
        KnightsTour.total = 8;
        assertThat(KnightsTour.orphanDetected(1, 2, 2)).isTrue();
        assertThat(KnightsTour.orphanDetected(7, 2, 2)).isFalse();

        KnightsTour.grid[3][4] = -1;
        assertThat(KnightsTour.solve(2, 2, 1)).isFalse();
    }

    @Test
    void solvesOneRemainingMoveAndAcceptsCompletedTour() {
        KnightsTour.total = 1;
        assertThat(KnightsTour.solve(2, 2, 2)).isTrue();

        KnightsTour.total = 2;
        assertThat(KnightsTour.solve(2, 2, 2)).isTrue();
        assertThat(KnightsTour.grid[3][4]).isEqualTo(2);
        assertThat(KnightsTour.solve(2, 2, 3)).isTrue();
    }
}
