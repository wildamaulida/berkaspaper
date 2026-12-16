package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class CrosswordSolverTest {
    @Test
    void checksPlacementFitAndExistingLetters() {
        char[][] puzzle = {{' ', ' ', ' '}, {' ', 'X', ' '}, {' ', ' ', ' '}};

        assertThat(CrosswordSolver.isValid(puzzle, "AB", 0, 0, false)).isTrue();
        assertThat(CrosswordSolver.isValid(puzzle, "AB", 0, 0, true)).isTrue();
        assertThat(CrosswordSolver.isValid(puzzle, "ABCD", 0, 0, false)).isFalse();
        assertThat(CrosswordSolver.isValid(puzzle, "AB", 0, 0, false)).isTrue();
        assertThat(CrosswordSolver.isValid(puzzle, "ABC", 0, 1, true)).isFalse();
    }

    @Test
    void placesAndRemovesWordsInBothOrientations() {
        char[][] puzzle = {{' ', ' '}, {' ', ' '}};

        CrosswordSolver.placeWord(puzzle, "AB", 0, 0, false);
        assertThat(Arrays.deepToString(puzzle)).isEqualTo("[[A, B], [ ,  ]]");
        CrosswordSolver.removeWord(puzzle, "AB", 0, 0, false);
        CrosswordSolver.placeWord(puzzle, "CD", 0, 1, true);
        assertThat(Arrays.deepToString(puzzle)).isEqualTo("[[ , C], [ , D]]");
        CrosswordSolver.removeWord(puzzle, "CD", 0, 1, true);
        assertThat(Arrays.deepToString(puzzle)).isEqualTo("[[ ,  ], [ ,  ]]");
    }

    @Test
    void solvesBoardByPlacingEveryWordAndLeavesImpossibleBoardUnchanged() {
        char[][] puzzle = {{' ', ' '}, {' ', ' '}};

        assertThat(CrosswordSolver.solveCrossword(puzzle, List.of("AB", "CD"))).isTrue();
        assertThat(Arrays.deepToString(puzzle)).isEqualTo("[[A, C], [B, D]]");

        char[][] impossible = {{' ', ' '}};
        assertThat(CrosswordSolver.solveCrossword(impossible, List.of("ABC"))).isFalse();
        assertThat(Arrays.deepToString(impossible)).isEqualTo("[[ ,  ]]");
    }
}
