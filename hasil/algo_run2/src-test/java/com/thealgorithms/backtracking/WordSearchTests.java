package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class WordSearchTests {
    @Test
    void findsAdjacentWordsAndRejectsPathsThatReuseCells() {
        char[][] board = {{'A', 'B'}, {'C', 'D'}};
        WordSearch search = new WordSearch();

        assertThat(search.exist(board, "ABD")).isTrue();
        assertThat(search.exist(board, "ABCA")).isFalse();
        assertArrayEquals(new char[][] {{'A', 'B'}, {'C', 'D'}}, board);
    }

    @Test
    void supportsSingleLetterAndReportsMissingWords() {
        WordSearch search = new WordSearch();
        char[][] board = {{'x'}};

        assertThat(search.exist(board, "x")).isTrue();
        assertThat(search.exist(board, "y")).isFalse();
    }
}
