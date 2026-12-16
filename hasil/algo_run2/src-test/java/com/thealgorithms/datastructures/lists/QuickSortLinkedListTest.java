package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class QuickSortLinkedListTest {
    @Test
    void sortsInPlaceWithDuplicatesAndBoundaryListSizes() {
        SinglyLinkedList values = of(5, 1, 4, 1, 3, 2);
        new QuickSortLinkedList(values).sortList();
        assertThat(values.toString()).isEqualTo("1->1->2->3->4->5");
        assertThat(values.count()).isEqualTo(6);

        SinglyLinkedList singleton = of(9);
        new QuickSortLinkedList(singleton).sortList();
        assertThat(singleton.toString()).isEqualTo("9");
        SinglyLinkedList empty = new SinglyLinkedList();
        new QuickSortLinkedList(empty).sortList();
        assertThat(empty.toString()).isEmpty();
    }

    private static SinglyLinkedList of(int... values) {
        SinglyLinkedList list = new SinglyLinkedList();
        for (int value : values) {
            list.insert(value);
        }
        return list;
    }
}
