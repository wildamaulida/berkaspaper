package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class MergeSortedSinglyLinkedListTest {
    @Test
    void mergesSortedListsAndPreservesTheElementCount() {
        SinglyLinkedList first = listOf(1, 4, 7);
        SinglyLinkedList second = listOf(2, 3, 8);

        SinglyLinkedList merged = MergeSortedSinglyLinkedList.merge(first, second);

        assertThat(merged.toString()).isEqualTo("1->2->3->4->7->8");
        assertThat(merged.size()).isEqualTo(6);
        assertThat(merged.count()).isEqualTo(6);
    }

    @Test
    void handlesEmptyListsAndRejectsNullInputs() {
        SinglyLinkedList empty = new SinglyLinkedList();
        assertThat(MergeSortedSinglyLinkedList.merge(empty, listOf(2, 5)).toString()).isEqualTo("2->5");
        assertThat(MergeSortedSinglyLinkedList.merge(empty, new SinglyLinkedList()).toString()).isEmpty();
        assertThatThrownBy(() -> MergeSortedSinglyLinkedList.merge(null, empty)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> MergeSortedSinglyLinkedList.merge(empty, null)).isInstanceOf(NullPointerException.class);
    }

    private static SinglyLinkedList listOf(int... values) {
        SinglyLinkedList list = new SinglyLinkedList();
        for (int value : values) {
            list.insert(value);
        }
        return list;
    }
}
