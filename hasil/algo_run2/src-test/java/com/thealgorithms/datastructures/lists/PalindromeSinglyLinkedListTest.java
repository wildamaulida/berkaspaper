package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class PalindromeSinglyLinkedListTest {
    @Test
    void checksIterableAndNodeBasedPalindromesForEmptyOddEvenAndNonPalindromeCases() {
        assertThat(PalindromeSinglyLinkedList.isPalindrome(List.of())).isTrue();
        assertThat(PalindromeSinglyLinkedList.isPalindrome(List.of(1, 2, 1))).isTrue();
        assertThat(PalindromeSinglyLinkedList.isPalindrome(List.of(1, 2, 2, 1))).isTrue();
        assertThat(PalindromeSinglyLinkedList.isPalindrome(List.of(1, 2, 3))).isFalse();
        assertThat(PalindromeSinglyLinkedList.isPalindromeOptimised(null)).isTrue();

        PalindromeSinglyLinkedList.Node odd = nodes(4, 7, 4);
        assertThat(PalindromeSinglyLinkedList.isPalindromeOptimised(odd)).isTrue();
        assertThat(PalindromeSinglyLinkedList.isPalindromeOptimised(nodes(1, 2, 2, 1))).isTrue();
        assertThat(PalindromeSinglyLinkedList.isPalindromeOptimised(nodes(1, 2, 3))).isFalse();
    }

    @Test
    @Tag("suspected-bug")
    void iterablePalindromeShouldCompareLargeIntegerValuesRatherThanObjectIdentity() {
        assertThat(PalindromeSinglyLinkedList.isPalindrome(List.of(1000, 1000))).isTrue();
    }

    private static PalindromeSinglyLinkedList.Node nodes(int... values) {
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
