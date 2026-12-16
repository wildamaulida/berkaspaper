package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SortedLinkedListTest {
    @Test
    void insertsInSortedOrderAndDeletesFirstMatchingValues() {
        SortedLinkedList list = new SortedLinkedList();
        assertThat(list.isEmpty()).isTrue();
        assertThat(list.toString()).isEqualTo("[]");

        list.insert(5);
        list.insert(1);
        list.insert(3);
        list.insert(3);
        list.insert(8);
        list.insert(1);
        assertThat(list.toString()).isEqualTo("[1, 1, 3, 3, 5, 8]");
        assertThat(list.search(3)).isTrue();
        assertThat(list.search(4)).isFalse();
        assertThat(list.delete(1)).isTrue();
        assertThat(list.delete(1)).isTrue();
        assertThat(list.delete(8)).isTrue();
        assertThat(list.delete(3)).isTrue();
        assertThat(list.delete(99)).isFalse();
        assertThat(list.toString()).isEqualTo("[3, 5]");
    }

    @Test
    void deletingLastRemainingElementRestoresEmptyState() {
        SortedLinkedList list = new SortedLinkedList();
        assertThat(list.delete(1)).isFalse();
        list.insert(1);
        assertThat(list.delete(1)).isTrue();
        assertThat(list.isEmpty()).isTrue();
        list.insert(2);
        assertThat(list.toString()).isEqualTo("[2]");
    }
}
