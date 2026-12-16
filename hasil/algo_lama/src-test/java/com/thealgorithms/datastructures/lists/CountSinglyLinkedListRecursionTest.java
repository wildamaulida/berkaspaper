package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

final class CountSinglyLinkedListRecursionTest {
    @Test
    void shouldCountEmptyAndPopulatedListsRecursively() {
        CountSinglyLinkedListRecursion list = new CountSinglyLinkedListRecursion();
        assertThat(list.count()).isZero();

        list.insert(1);
        list.insert(2);
        list.insert(3);
        assertThat(list.count()).isEqualTo(3);
    }

    @Test
    void shouldReflectDeletesAndReinsertions() {
        CountSinglyLinkedListRecursion list = new CountSinglyLinkedListRecursion();
        list.insert(10);
        list.insert(20);
        list.deleteHead();
        assertThat(list.count()).isOne();

        list.insert(30);
        assertThat(list.count()).isEqualTo(2);
    }
}
