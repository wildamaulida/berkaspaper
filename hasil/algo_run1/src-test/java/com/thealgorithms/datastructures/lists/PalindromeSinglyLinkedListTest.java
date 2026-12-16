package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class PalindromeSinglyLinkedListTest {
    @Test
    void stackApproachHandlesEmptyAndSymmetricSequences() {
        assertThat(PalindromeSinglyLinkedList.isPalindrome(List.of())).isTrue();
        assertThat(PalindromeSinglyLinkedList.isPalindrome(List.of(1, 2, 1))).isTrue();
        assertThat(PalindromeSinglyLinkedList.isPalindrome(List.of(1, 2, 2, 1))).isTrue();
        assertThat(PalindromeSinglyLinkedList.isPalindrome(List.of(1, 2, 3))).isFalse();
    }

    @Test
    void optimizedApproachHandlesNullSingleEvenAndUnequalInputs() {
        assertThat(PalindromeSinglyLinkedList.isPalindromeOptimised(null)).isTrue();
        assertThat(PalindromeSinglyLinkedList.isPalindromeOptimised(node(5, null))).isTrue();
        assertThat(PalindromeSinglyLinkedList.isPalindromeOptimised(node(1, node(2, node(1, null)))))
            .isTrue();
        assertThat(PalindromeSinglyLinkedList.isPalindromeOptimised(node(1, node(2, node(3, null)))))
            .isFalse();
    }

    @Test
    @org.junit.jupiter.api.Tag("suspected-bug")
    void iterableComparisonShouldUseValueEquality() {
        assertThat(PalindromeSinglyLinkedList.isPalindrome(List.of(1000, 2, 1000))).isTrue();
    }

    private static PalindromeSinglyLinkedList.Node node(int value, PalindromeSinglyLinkedList.Node next) {
        PalindromeSinglyLinkedList.Node node = new PalindromeSinglyLinkedList.Node(value);
        node.next = next;
        return node;
    }
}
