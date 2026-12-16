package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

class WordSearchTest {
    private final WordSearch wordSearch = new WordSearch();

    @Test
    @Timeout(2)
    void findsAdjacentWordsAndRejectsReusingACell() {
        char[][] board = {
            {'A', 'B', 'C', 'E'},
            {'S', 'F', 'C', 'S'},
            {'A', 'D', 'E', 'E'}
        };
        assertThat(wordSearch.exist(board, "ABCCED")).isTrue();
        assertThat(wordSearch.exist(board, "SEE")).isTrue();
        assertThat(wordSearch.exist(board, "ABCB")).isFalse();
    }

    @Test
    @Timeout(2)
    void restoresBoardAfterSuccessAndFailureAndHandlesOneCell() {
        char[][] board = {{'a', 'b'}, {'c', 'd'}};
        char[][] original = {{'a', 'b'}, {'c', 'd'}};
        assertThat(wordSearch.exist(board, "abd")).isTrue();
        assertThat(board[0]).containsExactly(original[0]);
        assertThat(board[1]).containsExactly(original[1]);
        assertThat(wordSearch.exist(board, "abda")).isFalse();
        assertThat(board[0]).containsExactly(original[0]);
        assertThat(board[1]).containsExactly(original[1]);
        assertThat(wordSearch.exist(new char[][] {{'x'}}, "x")).isTrue();
        assertThat(wordSearch.exist(new char[][] {{'x'}}, "xx")).isFalse();
    }
}
