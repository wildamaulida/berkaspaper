package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class WordSearchTest {
    private final WordSearch wordSearch = new WordSearch();

    @Test
    void findsWordsAndRestoresBoardAfterSearch() {
        char[][] board = {{'A', 'B', 'C', 'E'}, {'S', 'F', 'C', 'S'}, {'A', 'D', 'E', 'E'}};
        char[][] original = {{'A', 'B', 'C', 'E'}, {'S', 'F', 'C', 'S'}, {'A', 'D', 'E', 'E'}};

        assertThat(wordSearch.exist(board, "ABCCED")).isTrue();
        assertThat(board).isDeepEqualTo(original);
        assertThat(wordSearch.exist(board, "SEE")).isTrue();
        assertThat(board).isDeepEqualTo(original);
        assertThat(wordSearch.exist(board, "ABCB")).isFalse();
        assertThat(board).isDeepEqualTo(original);
    }

    @Test
    void handlesSingleCellAndRepeatedLetterPaths() {
        assertThat(wordSearch.exist(new char[][] {{'A'}}, "A")).isTrue();
        assertThat(wordSearch.exist(new char[][] {{'A'}}, "AA")).isFalse();
        assertThat(wordSearch.exist(new char[][] {{'A', 'A'}, {'A', 'A'}}, "AAAA")).isTrue();
    }

    @Test
    @Tag("suspected-bug")
    void emptyWordMatchesWithoutIndexingTheWord() {
        assertThat(wordSearch.exist(new char[][] {{'A'}}, "")).isTrue();
    }
}
