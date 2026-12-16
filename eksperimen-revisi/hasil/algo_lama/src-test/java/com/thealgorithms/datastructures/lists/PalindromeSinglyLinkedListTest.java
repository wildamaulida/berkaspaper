package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

final class PalindromeSinglyLinkedListTest {
    @Test
    void shouldDetectPalindromesInIterableAndOptimisedImplementations() {
        java.util.List<Integer> palindrome = java.util.List.of(1, 2, 3, 2, 1);
        assertThat(PalindromeSinglyLinkedList.isPalindrome(palindrome)).isTrue();
        assertThat(PalindromeSinglyLinkedList.isPalindrome(java.util.List.of(1, 2, 3))).isFalse();
        assertThat(PalindromeSinglyLinkedList.isPalindrome(java.util.List.of())).isTrue();

        PalindromeSinglyLinkedList.Node head =
            nodeChain(1, 2, 3, 2, 1);
        assertThat(PalindromeSinglyLinkedList.isPalindromeOptimised(head)).isTrue();
        assertThat(PalindromeSinglyLinkedList.isPalindromeOptimised(
            nodeChain(1, 2, 3))).isFalse();
    }

    @Test
    void shouldHandleNullAndOneNodeOptimisedInput() {
        assertThat(PalindromeSinglyLinkedList.isPalindromeOptimised(null)).isTrue();
        assertThat(PalindromeSinglyLinkedList.isPalindromeOptimised(
            new PalindromeSinglyLinkedList.Node(9))).isTrue();
    }

    private PalindromeSinglyLinkedList.Node nodeChain(int... values) {
        PalindromeSinglyLinkedList.Node head = null;
        PalindromeSinglyLinkedList.Node tail = null;
        for (int value : values) {
            PalindromeSinglyLinkedList.Node node = new PalindromeSinglyLinkedList.Node(value);
            if (head == null) {
                head = node;
            } else {
                tail.next = node;
            }
            tail = node;
        }
        return head;
    }
}
