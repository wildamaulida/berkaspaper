package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

final class SinglyLinkedListTest {
    @Test
    void shouldInsertGetSearchSwapAndReverse() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.insertHead(10);
        list.insert(20);
        list.insertNth(15, 1);

        assertThat(list.toString()).isEqualTo("10->15->20");
        assertThat(list.size()).isEqualTo(3);
        assertThat(list.count()).isEqualTo(3);
        assertThat(list.search(15)).isTrue();
        assertThat(list.search(99)).isFalse();
        assertThat(list.getNth(1)).isEqualTo(15);

        list.swapNodes(10, 20);
        assertThat(list.toString()).isEqualTo("20->15->10");
    }

    @Test
    void shouldDeleteBoundsIteratorAndClear() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.insert(1);
        list.insert(2);
        list.insert(3);
        list.deleteNth(1);
        assertThat(list.toString()).isEqualTo("1->3");

        Iterator<Integer> iterator = list.iterator();
        assertThat(iterator.next()).isEqualTo(1);
        assertThat(iterator.hasNext()).isTrue();
        assertThat(iterator.next()).isEqualTo(3);
        assertThat(iterator.hasNext()).isFalse();
        assertThatThrownBy(iterator::next).isInstanceOf(NoSuchElementException.class);

        list.clear();
        assertThat(list.isEmpty()).isTrue();
        assertThat(list.size()).isZero();
        assertThat(list.toString()).isEmpty();
        assertThatThrownBy(() -> list.delete()).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> list.getNth(0)).isInstanceOf(IndexOutOfBoundsException.class);
    }

    @Test
    void shouldDetectLoopMiddleAndRemoveMiddleDuplicates() {
        SinglyLinkedListNode head = new SinglyLinkedListNode(1);
        head.next = new SinglyLinkedListNode(2);
        head.next.next = new SinglyLinkedListNode(2);
        head.next.next.next = new SinglyLinkedListNode(3);
        SinglyLinkedList list = new SinglyLinkedList(head, 4);

        assertThat(list.middle().value).isEqualTo(2);
        assertThat(list.detectLoop()).isFalse();
        list.deleteDuplicates();
        assertThat(list.toString()).isEqualTo("1->2->3");

        head.next.next = head;
        assertThat(list.detectLoop()).isTrue();
    }

    @Test
    void shouldReverseFromNodeBothIterativelyAndRecursively() {
        SinglyLinkedList list = new SinglyLinkedList();
        SinglyLinkedListNode head = new SinglyLinkedListNode(1);
        head.next = new SinglyLinkedListNode(2);
        head.next.next = new SinglyLinkedListNode(3);

        assertThat(nodeValues(list.reverseListIter(head))).containsExactly(3, 2, 1);
        head = new SinglyLinkedListNode(1);
        head.next = new SinglyLinkedListNode(2);
        head.next.next = new SinglyLinkedListNode(3);
        assertThat(nodeValues(list.reverseListRec(head))).containsExactly(3, 2, 1);
    }

    @Test
    void shouldHandleEmptySingleAndBoundaryCases() {
        SinglyLinkedList list = new SinglyLinkedList();
        assertThat(list.middle()).isNull();
        assertThat(list.detectLoop()).isFalse();
        assertThat(list.isEmpty()).isTrue();
        assertThat(list.reverseListIter(null)).isNull();
        assertThat(list.reverseListRec(null)).isNull();
        list.swapNodes(1, 1);
        list.swapNodes(1, 2);
        list.deleteDuplicates();
        list.print();

        list.insertNth(1, 0);
        assertThat(list.isEmpty()).isFalse();
        assertThat(list.detectLoop()).isFalse();
        assertThat(list.middle().value).isEqualTo(1);
        assertThat(list.reverseListIter(list.getHead()).value).isEqualTo(1);
        assertThat(list.reverseListRec(list.getHead()).value).isEqualTo(1);
        list.swapNodes(1, 2);
        list.swapNodes(2, 1);
        list.deleteHead();
        assertThat(list.isEmpty()).isTrue();
    }

    @Test
    void shouldCoverSwapDuplicateAndIndexedMutationBranches() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.insert(1);
        list.insert(2);
        list.insert(3);
        list.swapNodes(2, 3);
        assertThat(list.toString()).isEqualTo("1->3->2");
        list.swapNodes(1, 3);
        assertThat(list.toString()).isEqualTo("3->1->2");
        list.swapNodes(3, 99);
        list.swapNodes(99, 3);
        assertThat(list.toString()).isEqualTo("3->1->2");

        SinglyLinkedList swapToHead = new SinglyLinkedList();
        swapToHead.insert(1);
        swapToHead.insert(2);
        swapToHead.swapNodes(2, 1);
        assertThat(swapToHead.toString()).isEqualTo("2->1");

        list.deleteDuplicates();
        assertThat(list.toString()).isEqualTo("3->1->2");
        list.insertNth(4, 3);
        list.insertNth(5, 2);
        assertThat(list.toString()).isEqualTo("3->1->5->2->4");
        list.deleteNth(4);
        list.deleteNth(0);
        assertThat(list.toString()).isEqualTo("1->5->2");
        assertThatThrownBy(() -> list.insertNth(6, 4)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> list.checkBounds(-1, 0, 0)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> list.checkBounds(1, 0, 0)).isInstanceOf(IndexOutOfBoundsException.class);

        SinglyLinkedList duplicates = new SinglyLinkedList();
        duplicates.insert(1);
        duplicates.insert(1);
        duplicates.insert(2);
        duplicates.insert(3);
        duplicates.insert(3);
        duplicates.deleteDuplicates();
        assertThat(duplicates.toString()).isEqualTo("1->2->3");
    }

    @Test
    void shouldRunDemonstrationEntryPoint() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            SinglyLinkedList.main(new String[0]);
        } finally {
            System.setOut(originalOut);
        }
        assertThat(output.toString()).contains("10->7->5->3->1");
    }

    private java.util.List<Integer> nodeValues(SinglyLinkedListNode head) {
        java.util.List<Integer> values = new java.util.ArrayList<>();
        for (SinglyLinkedListNode current = head; current != null; current = current.next) {
            values.add(current.value);
        }
        return values;
    }
}
