package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MiddleOfLinkedListTest {
    @Test
    void returnsNullForEmptyAndMiddleForOddOrEvenListsWithoutMutation() {
        assertThat(MiddleOfLinkedList.middleNode(null)).isNull();
        SinglyLinkedList odd = of(1, 2, 3, 4, 5);
        assertThat(MiddleOfLinkedList.middleNode(odd.getHead()).value).isEqualTo(3);
        assertThat(odd.toString()).isEqualTo("1->2->3->4->5");

        SinglyLinkedList even = of(10, 20, 30, 40);
        assertThat(MiddleOfLinkedList.middleNode(even.getHead()).value).isEqualTo(30);
        assertThat(even.toString()).isEqualTo("10->20->30->40");
    }

    private static SinglyLinkedList of(int... values) {
        SinglyLinkedList list = new SinglyLinkedList();
        for (int value : values) {
            list.insert(value);
        }
        return list;
    }
}
