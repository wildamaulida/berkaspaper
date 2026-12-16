package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class PalindromeSinglyLinkedListTest {
    @Test
    void checksIterableAndNodeBasedPalindromes() {
        assertThat(PalindromeSinglyLinkedList.isPalindrome(List.of(1, 2, 3, 2, 1))).isTrue();
        assertThat(PalindromeSinglyLinkedList.isPalindrome(List.of(1, 2, 2, 1))).isTrue();
        assertThat(PalindromeSinglyLinkedList.isPalindrome(List.of(1, 2, 3))).isFalse();
        assertThat(PalindromeSinglyLinkedList.isPalindrome(List.of())).isTrue();

        assertThat(PalindromeSinglyLinkedList.isPalindromeOptimised(chain(1, 2, 3, 2, 1))).isTrue();
        assertThat(PalindromeSinglyLinkedList.isPalindromeOptimised(chain(1, 2, 2, 1))).isTrue();
        assertThat(PalindromeSinglyLinkedList.isPalindromeOptimised(chain(1, 2, 3))).isFalse();
        assertThat(PalindromeSinglyLinkedList.isPalindromeOptimised(null)).isTrue();
        assertThat(PalindromeSinglyLinkedList.isPalindromeOptimised(new PalindromeSinglyLinkedList.Node(4))).isTrue();
    }

    @Test
    @Tag("suspected-bug")
    void iterableComparisonShouldUseValueEqualityForLargeIntegers() {
        assertThat(PalindromeSinglyLinkedList.isPalindrome(List.of(1_000, 1_000))).isTrue();
    }

    private static PalindromeSinglyLinkedList.Node chain(int... values) {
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
