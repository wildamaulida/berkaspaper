package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

class WordSearchTest {
    @Test
    void findsAdjacentWordsAndRestoresTheBoardAfterSearch() {
        char[][] board = {
            {'A', 'B', 'C', 'E'},
            {'S', 'F', 'C', 'S'},
            {'A', 'D', 'E', 'E'},
        };
        char[][] original = copy(board);
        WordSearch search = new WordSearch();

        assertThat(search.exist(board, "ABCCED")).isTrue();
        assertThat(search.exist(board, "SEE")).isTrue();
        assertThat(Arrays.deepToString(board)).isEqualTo(Arrays.deepToString(original));
    }

    @Test
    void rejectsWordsRequiringCellReuseOrMissingLettersAndFindsSingleCell() {
        char[][] board = {{'A', 'B'}, {'C', 'D'}};
        WordSearch search = new WordSearch();

        assertThat(search.exist(board, "ABCB")).isFalse();
        assertThat(search.exist(board, "AZ")).isFalse();
        assertThat(search.exist(new char[][] {{'Q'}}, "Q")).isTrue();
        assertThat(search.exist(new char[][] {{'Q'}}, "R")).isFalse();
    }

    private static char[][] copy(char[][] board) {
        char[][] copy = new char[board.length][];
        for (int row = 0; row < board.length; row++) {
            copy[row] = board[row].clone();
        }
        return copy;
    }
}
