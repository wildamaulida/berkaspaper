package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SearchSinglyLinkedListRecursionTest {
    @Test
    void recursivelySearchesEmptyAndPopulatedLists() {
        SearchSinglyLinkedListRecursion list = new SearchSinglyLinkedListRecursion();
        assertThat(list.search(1)).isFalse();
        list.insert(2);
        list.insert(4);
        list.insert(6);
        assertThat(list.search(2)).isTrue();
        assertThat(list.search(6)).isTrue();
        assertThat(list.search(5)).isFalse();
    }
}
