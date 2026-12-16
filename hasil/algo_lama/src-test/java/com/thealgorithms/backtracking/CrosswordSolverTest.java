package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

class CrosswordSolverTest {
    @Test
    @Timeout(2)
    void placesRequiredWordAndLeavesPuzzleSolved() {
        char[][] puzzle = {{' ', ' ', ' '}};

        assertThat(CrosswordSolver.solveCrossword(puzzle, List.of("CAT"))).isTrue();

        assertThat(puzzle[0]).containsExactly('C', 'A', 'T');
    }

    @Test
    @Timeout(2)
    void recognizesUnplaceableWordsAndSupportsPlacementReversal() {
        char[][] puzzle = {{' ', ' '}};
        assertThat(CrosswordSolver.isValid(puzzle, "CAT", 0, 0, false)).isFalse();
        assertThat(CrosswordSolver.isValid(puzzle, "OK", 0, 0, false)).isTrue();

        CrosswordSolver.placeWord(puzzle, "OK", 0, 0, false);
        assertThat(puzzle[0]).containsExactly('O', 'K');
        CrosswordSolver.removeWord(puzzle, "OK", 0, 0, false);
        assertThat(puzzle[0]).containsExactly(' ', ' ');
    }

    @Test
    @Timeout(2)
    @Tag("suspected-bug")
    void rejectsUnplacedWordsWhenNoBlankCellsRemain() {
        assertThat(CrosswordSolver.solveCrossword(new char[][] {{'X'}}, List.of("Y"))).isFalse();
    }
}
