package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SearchSinglyLinkedListRecursionTest {
    @Test
    void searchesHeadTailAndMissingValuesIncludingAfterDeletion() {
        SearchSinglyLinkedListRecursion list = new SearchSinglyLinkedListRecursion();
        assertThat(list.search(5)).isFalse();
        list.insert(2);
        list.insert(5);
        list.insert(9);
        assertThat(list.search(2)).isTrue();
        assertThat(list.search(9)).isTrue();
        assertThat(list.search(7)).isFalse();
        list.deleteNth(1);
        assertThat(list.search(5)).isFalse();
        assertThat(list.toString()).isEqualTo("2->9");
    }
}
