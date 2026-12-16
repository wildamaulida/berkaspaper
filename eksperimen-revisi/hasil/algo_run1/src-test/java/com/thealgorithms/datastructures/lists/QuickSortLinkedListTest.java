package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class QuickSortLinkedListTest {
    @Test
    void sortsInPlaceWithDuplicatesAndLeavesSizeAlone() {
        SinglyLinkedList list = new SinglyLinkedList();
        for (int value : new int[] {5, 3, 8, 1, 5, 2}) {
            list.insert(value);
        }

        new QuickSortLinkedList(list).sortList();

        assertThat(list.toString()).isEqualTo("1->2->3->5->5->8");
        assertThat(list.size()).isEqualTo(6);
    }

    @Test
    void handlesEmptyAndSingleNodeLists() {
        SinglyLinkedList empty = new SinglyLinkedList();
        new QuickSortLinkedList(empty).sortList();
        assertThat(empty.toString()).isEmpty();

        SinglyLinkedList single = new SinglyLinkedList();
        single.insert(4);
        new QuickSortLinkedList(single).sortList();
        assertThat(single.toString()).isEqualTo("4");
    }
}
