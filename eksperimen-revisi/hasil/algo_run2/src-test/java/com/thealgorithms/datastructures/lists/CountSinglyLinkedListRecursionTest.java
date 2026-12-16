package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CountSinglyLinkedListRecursionTest {
    @Test
    void countsEmptyAndPopulatedListsAfterChanges() {
        CountSinglyLinkedListRecursion list = new CountSinglyLinkedListRecursion();
        assertThat(list.count()).isZero();
        list.insert(2);
        list.insert(4);
        list.insertHead(1);
        assertThat(list.toString()).isEqualTo("1->2->4");
        assertThat(list.count()).isEqualTo(3);
        list.deleteNth(1);
        assertThat(list.toString()).isEqualTo("1->4");
        assertThat(list.count()).isEqualTo(2);
        list.clear();
        assertThat(list.count()).isZero();
    }
}
