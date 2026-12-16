package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CountSinglyLinkedListRecursionTest {
    @Test
    void countsFromHeadIncludingEmptyAndAfterMutations() {
        CountSinglyLinkedListRecursion list = new CountSinglyLinkedListRecursion();

        assertThat(list.count()).isZero();
        list.insert(4);
        list.insert(5);
        list.insertHead(3);
        assertThat(list.count()).isEqualTo(3);
        list.deleteNth(1);
        assertThat(list.count()).isEqualTo(2);
        list.clear();
        assertThat(list.count()).isZero();
    }
}
