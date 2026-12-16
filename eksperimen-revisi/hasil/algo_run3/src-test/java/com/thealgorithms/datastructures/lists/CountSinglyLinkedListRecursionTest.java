package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CountSinglyLinkedListRecursionTest {
    @Test
    void countsEmptyAndPopulatedListsRecursively() {
        CountSinglyLinkedListRecursion list = new CountSinglyLinkedListRecursion();
        assertThat(list.count()).isZero();
        list.insert(10);
        list.insertHead(5);
        list.insert(20);
        assertThat(list.count()).isEqualTo(3);
        assertThat(list.toString()).isEqualTo("5->10->20");
    }
}
