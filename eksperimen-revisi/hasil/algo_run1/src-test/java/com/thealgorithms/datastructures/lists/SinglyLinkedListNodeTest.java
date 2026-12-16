package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SinglyLinkedListNodeTest {
    @Test
    void constructorsInitializeValueAndOptionalNextLink() {
        SinglyLinkedListNode empty = new SinglyLinkedListNode();
        SinglyLinkedListNode last = new SinglyLinkedListNode(8);
        SinglyLinkedListNode first = new SinglyLinkedListNode(7, last);

        assertThat(empty.next).isNull();
        assertThat(last.value).isEqualTo(8);
        assertThat(last.next).isNull();
        assertThat(first.value).isEqualTo(7);
        assertThat(first.next).isSameAs(last);
    }
}
