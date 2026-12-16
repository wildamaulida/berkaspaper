package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class QuickSortLinkedListTest {
    @Test
    void sortsUnorderedValuesIncludingDuplicatesInTheOriginalList() {
        SinglyLinkedList list = listOf(5, 3, 8, 1, 5, -2, 7);
        new QuickSortLinkedList(list).sortList();
        assertThat(list.toString()).isEqualTo("-2->1->3->5->5->7->8");
        assertThat(list.size()).isEqualTo(7);
    }

    @Test
    void handlesEmptyAndSingletonLists() {
        SinglyLinkedList empty = new SinglyLinkedList();
        new QuickSortLinkedList(empty).sortList();
        assertThat(empty.toString()).isEmpty();

        SinglyLinkedList singleton = listOf(6);
        new QuickSortLinkedList(singleton).sortList();
        assertThat(singleton.toString()).isEqualTo("6");
    }

    private static SinglyLinkedList listOf(int... values) {
        SinglyLinkedList list = new SinglyLinkedList();
        for (int value : values) {
            list.insert(value);
        }
        return list;
    }
}
