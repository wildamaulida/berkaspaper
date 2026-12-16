package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

class SinglyLinkedListTest {
    @Test
    void insertsReadsSearchesAndDeletesAtRequestedPositions() {
        SinglyLinkedList list = new SinglyLinkedList();
        assertThat(list.isEmpty()).isTrue();
        assertThat(list.getHead()).isNull();
        assertThat(list.count()).isZero();
        assertThat(list.toString()).isEmpty();

        list.insert(2);
        list.insertHead(1);
        list.insertNth(4, 2);
        list.insertNth(3, 2);
        assertThat(list).containsExactly(1, 2, 3, 4);
        assertThat(list.size()).isEqualTo(4);
        assertThat(list.getNth(0)).isEqualTo(1);
        assertThat(list.getNth(3)).isEqualTo(4);
        assertThat(list.search(3)).isTrue();
        assertThat(list.search(8)).isFalse();

        list.deleteNth(2);
        list.deleteHead();
        list.delete();
        assertThat(list.toString()).isEqualTo("2");
        assertThat(list.count()).isEqualTo(1);
        list.clear();
        assertThat(list.isEmpty()).isTrue();
    }

    @Test
    void rejectsOutOfBoundsOperationsAndIteratorExhaustion() {
        SinglyLinkedList list = new SinglyLinkedList();
        assertThatThrownBy(() -> list.getNth(0)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(list::delete).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(list::deleteHead).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> list.insertNth(1, 1)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> list.checkBounds(-1, 0, 3)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> list.checkBounds(4, 0, 3)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> list.iterator().next()).isInstanceOf(NoSuchElementException.class);
    }

    @Test
    void findsMiddleSwapsValuesAndReversesBothWays() {
        SinglyLinkedList list = listOf(1, 2, 3, 4, 5);
        assertThat(list.middle().value).isEqualTo(3);
        list.swapNodes(1, 4);
        assertThat(list).containsExactly(4, 2, 3, 1, 5);
        list.swapNodes(2, 5);
        assertThat(list).containsExactly(4, 5, 3, 1, 2);
        list.swapNodes(2, 99);
        assertThat(list).containsExactly(4, 5, 3, 1, 2);

        list.setHead(list.reverseListIter(list.getHead()));
        assertThat(list).containsExactly(2, 1, 3, 5, 4);
        list.setHead(list.reverseListRec(list.getHead()));
        assertThat(list).containsExactly(4, 5, 3, 1, 2);
        assertThat(list.detectLoop()).isFalse();
    }

    @Test
    void handlesEmptyAndSingleNodeReverseAndSwapCases() {
        SinglyLinkedList empty = new SinglyLinkedList();
        assertThat(empty.middle()).isNull();
        assertThat(empty.reverseListIter(null)).isNull();
        assertThat(empty.reverseListRec(null)).isNull();
        empty.swapNodes(1, 1);
        empty.swapNodes(1, 2);

        SinglyLinkedListNode only = new SinglyLinkedListNode(8);
        assertThat(empty.reverseListIter(only)).isSameAs(only);
        assertThat(empty.reverseListRec(only)).isSameAs(only);

        SinglyLinkedList withHead = listOf(1, 2);
        withHead.swapNodes(1, 2);
        assertThat(withHead).containsExactly(2, 1);
        withHead.swapNodes(2, 1);
        assertThat(withHead).containsExactly(1, 2);
        assertThat(withHead.reverseListRec(withHead.getHead()).value).isEqualTo(2);
    }

    @Test
    void detectsCyclesAndRemovesAdjacentDuplicateRuns() {
        SinglyLinkedListNode first = new SinglyLinkedListNode(1);
        first.next = new SinglyLinkedListNode(2);
        first.next.next = first;
        SinglyLinkedList cycle = new SinglyLinkedList(first, 2);
        assertThat(cycle.detectLoop()).isTrue();

        SinglyLinkedList list = listOf(1, 1, 2, 3, 3, 3, 4);
        list.deleteDuplicates();
        assertThat(list).containsExactly(1, 2, 3, 4);
        SinglyLinkedList noDuplicates = listOf(4, 5, 6);
        noDuplicates.deleteDuplicates();
        assertThat(noDuplicates).containsExactly(4, 5, 6);
    }

    @Test
    @org.junit.jupiter.api.Tag("suspected-bug")
    void deletingDuplicateRunsShouldUpdateSize() {
        SinglyLinkedList list = listOf(1, 1, 2, 2);
        list.deleteDuplicates();

        assertThat(list.size()).isEqualTo(2);
    }

    @Test
    void printWritesTheListInOrder() {
        SinglyLinkedList list = listOf(6, 7, 8);
        assertPrints(new SinglyLinkedList(), "");
        assertPrints(listOf(6), "6" + System.lineSeparator());
        assertThat(list.isEmpty()).isFalse();
        assertPrints(list, "6->7->8" + System.lineSeparator());
    }

    private static void assertPrints(SinglyLinkedList list, String expected) {
        java.io.ByteArrayOutputStream output = new java.io.ByteArrayOutputStream();
        java.io.PrintStream original = System.out;
        try {
            System.setOut(new java.io.PrintStream(output));
            list.print();
        } finally {
            System.setOut(original);
        }
        assertThat(output.toString()).isEqualTo(expected);
    }

    private static SinglyLinkedList listOf(int... values) {
        SinglyLinkedList list = new SinglyLinkedList();
        for (int value : values) {
            list.insert(value);
        }
        return list;
    }
}
