package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class CrosswordSolverTest {
    @Test
    void checksPlacesAndRemovesWordsHorizontallyAndVertically() {
        char[][] puzzle = {{' ', ' ', ' '}, {' ', ' ', ' '}, {' ', ' ', ' '}};
        assertThat(CrosswordSolver.isValid(puzzle, "cat", 0, 0, false)).isTrue();
        assertThat(CrosswordSolver.isValid(puzzle, "dog", 0, 0, true)).isTrue();
        assertThat(CrosswordSolver.isValid(puzzle, "long", 0, 0, false)).isFalse();
        CrosswordSolver.placeWord(puzzle, "cat", 0, 0, false);
        assertThat(CrosswordSolver.isValid(puzzle, "cat", 0, 0, false)).isFalse();
        CrosswordSolver.placeWord(puzzle, "dog", 0, 0, true);
        assertThat(puzzle).isDeepEqualTo(new char[][] {{'d', 'a', 't'}, {'o', ' ', ' '}, {'g', ' ', ' '}});
        CrosswordSolver.removeWord(puzzle, "cat", 0, 0, false);
        CrosswordSolver.removeWord(puzzle, "dog", 0, 0, true);
        assertThat(puzzle).isDeepEqualTo(new char[][] {{' ', ' ', ' '}, {' ', ' ', ' '}, {' ', ' ', ' '}});
    }

    @Test
    void solvesPuzzleAndLeavesSolvedBoard() {
        char[][] puzzle = {{' ', ' ', ' '}};

        assertThat(CrosswordSolver.solveCrossword(puzzle, List.of("cat"))).isTrue();
        assertThat(puzzle).isDeepEqualTo(new char[][] {{'c', 'a', 't'}});
    }

    @Test
    void reportsImpossiblePlacementAndRestoresBoard() {
        char[][] puzzle = {{' ', ' '}};

        assertThat(CrosswordSolver.solveCrossword(puzzle, List.of("long"))).isFalse();
        assertThat(puzzle).isDeepEqualTo(new char[][] {{' ', ' '}});
    }
}
