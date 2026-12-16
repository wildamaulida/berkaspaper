package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

final class QuickSortLinkedListTest {
    @Test
    void shouldSortPopulatedListAndPreserveSize() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.insert(5);
        list.insert(1);
        list.insert(4);
        list.insert(2);
        list.insert(3);

        new QuickSortLinkedList(list).sortList();

        assertThat(list.toString()).isEqualTo("1->2->3->4->5");
        assertThat(list.size()).isEqualTo(5);
        assertThat(list.search(3)).isTrue();
    }

    @Test
    void shouldHandleEmptyAndOneNodeLists() {
        SinglyLinkedList empty = new SinglyLinkedList();
        new QuickSortLinkedList(empty).sortList();
        assertThat(empty.isEmpty()).isTrue();

        SinglyLinkedList one = new SinglyLinkedList();
        one.insert(42);
        new QuickSortLinkedList(one).sortList();
        assertThat(one.toString()).isEqualTo("42");
    }
}
