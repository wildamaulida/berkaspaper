package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

final class SearchSinglyLinkedListRecursionTest {
    @Test
    void shouldSearchRecursivelyIncludingHeadAndMissingValues() {
        SearchSinglyLinkedListRecursion list = new SearchSinglyLinkedListRecursion();
        list.insert(1);
        list.insert(2);
        list.insert(3);

        assertThat(list.search(1)).isTrue();
        assertThat(list.search(2)).isTrue();
        assertThat(list.search(3)).isTrue();
        assertThat(list.search(4)).isFalse();
    }

    @Test
    void shouldSearchEmptyListAsFalse() {
        assertThat(new SearchSinglyLinkedListRecursion().search(0)).isFalse();
    }
}
