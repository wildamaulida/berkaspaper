package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class CrosswordSolverTests {
    @Test
    void validatesPlacesAndRemovesWordsInBothOrientations() {
        char[][] puzzle = {{' ', ' '}, {' ', ' '}};
        assertThat(CrosswordSolver.isValid(puzzle, "ab", 0, 0, false)).isTrue();
        assertThat(CrosswordSolver.isValid(puzzle, "ab", 0, 0, true)).isTrue();
        assertThat(CrosswordSolver.isValid(puzzle, "abc", 0, 0, false)).isFalse();
        assertThat(CrosswordSolver.isValid(puzzle, "abc", 0, 0, true)).isFalse();

        CrosswordSolver.placeWord(puzzle, "ab", 0, 0, false);
        assertThat(puzzle[0]).containsExactly('a', 'b');
        CrosswordSolver.removeWord(puzzle, "ab", 0, 0, false);
        CrosswordSolver.placeWord(puzzle, "cd", 0, 1, true);
        assertArrayEquals(new char[][] {{' ', 'c'}, {' ', 'd'}}, puzzle);
        CrosswordSolver.removeWord(puzzle, "cd", 0, 1, true);
        assertArrayEquals(new char[][] {{' ', ' '}, {' ', ' '}}, puzzle);
    }

    @Test
    void solvesAWordAndRestoresPuzzleWhenNoPlacementIsPossible() {
        char[][] puzzle = {{' ', ' '}};
        assertThat(CrosswordSolver.solveCrossword(puzzle, List.of("hi"))).isTrue();
        assertArrayEquals(new char[][] {{'h', 'i'}}, puzzle);

        char[][] impossible = {{' ', ' '}};
        assertThat(CrosswordSolver.solveCrossword(impossible, List.of("cat"))).isFalse();
        assertArrayEquals(new char[][] {{' ', ' '}}, impossible);
    }

    @Test
    void restoresEarlierPlacementsWhenARequiredWordCannotFit() {
        char[][] puzzle = {{' ', ' '}, {' ', ' '}};

        assertThat(CrosswordSolver.solveCrossword(puzzle, List.of("ab", "xyz"))).isFalse();
        assertArrayEquals(new char[][] {{' ', ' '}, {' ', ' '}}, puzzle);
    }

    @Test
    @org.junit.jupiter.api.Tag("suspected-bug")
    void shouldNotSucceedWhenSomeWordsRemainUnplaced() {
        char[][] puzzle = {{' ', ' '}};

        assertThat(CrosswordSolver.solveCrossword(puzzle, List.of("ab", "c"))).isFalse();
    }
}
