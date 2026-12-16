package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SearchSinglyLinkedListRecursionTest {
    @Test
    void searchesEmptyAndPopulatedListsRecursively() {
        SearchSinglyLinkedListRecursion list = new SearchSinglyLinkedListRecursion();
        assertThat(list.search(1)).isFalse();
        list.insert(4);
        list.insert(8);
        list.insert(12);
        assertThat(list.search(4)).isTrue();
        assertThat(list.search(8)).isTrue();
        assertThat(list.search(12)).isTrue();
        assertThat(list.search(-1)).isFalse();
    }
}
