package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;

import org.junit.jupiter.api.Test;

class MergeSortedSinglyLinkedListTest {
    @Test
    void mergesListsWithInterleavedAndEqualValues() {
        SinglyLinkedList left = of(1, 3, 5, 5);
        SinglyLinkedList right = of(2, 3, 6);

        SinglyLinkedList merged = MergeSortedSinglyLinkedList.merge(left, right);

        assertThat(merged.toString()).isEqualTo("1->2->3->3->5->5->6");
        assertThat(merged.size()).isEqualTo(7);
        assertThat(merged.count()).isEqualTo(7);
    }

    @Test
    void mergesAnEmptyListAndRejectsNullInputs() {
        SinglyLinkedList populated = of(2, 4);
        assertThat(MergeSortedSinglyLinkedList.merge(new SinglyLinkedList(), populated).toString()).isEqualTo("2->4");
        assertThat(MergeSortedSinglyLinkedList.merge(populated, new SinglyLinkedList()).toString()).isEqualTo("2->4");
        assertThat(MergeSortedSinglyLinkedList.merge(new SinglyLinkedList(), new SinglyLinkedList()).toString()).isEmpty();
        assertThatNullPointerException().isThrownBy(() -> MergeSortedSinglyLinkedList.merge(null, populated));
        assertThatNullPointerException().isThrownBy(() -> MergeSortedSinglyLinkedList.merge(populated, null));
    }

    private static SinglyLinkedList of(int... values) {
        SinglyLinkedList list = new SinglyLinkedList();
        for (int value : values) {
            list.insert(value);
        }
        return list;
    }
}
