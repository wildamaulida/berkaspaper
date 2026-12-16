package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;

class DoublyLinkedListTest {
    @Test
    void emptyListReportsEmptyAndDisplaysNoNodes() throws Exception {
        DoublyLinkedList list = new DoublyLinkedList();
        assertThat(list.isEmpty()).isTrue();
        assertThat(capture(list::display)).isEqualTo(System.lineSeparator());
        assertThat(capture(list::displayBackwards)).isEqualTo(System.lineSeparator());
    }

    @Test
    void displaysItsHeadChainInForwardAndReverseOrder() throws Exception {
        DoublyLinkedList list = new DoublyLinkedList();
        Link first = new Link(1);
        Link second = new Link(2);
        first.next = second;
        second.previous = first;
        list.head = first;

        assertThat(list.isEmpty()).isFalse();
        assertThat(capture(list::display)).isEqualTo("1 2 " + System.lineSeparator());
        assertThat(capture(list::displayBackwards)).isEqualTo(System.lineSeparator());
    }

    @Test
    @org.junit.jupiter.api.Tag("suspected-bug")
    void arrayConstructorShouldBuildTheRequestedList() {
        DoublyLinkedList list = new DoublyLinkedList(new int[] {1, 2, 3});
        assertThat(list.isEmpty()).isFalse();
    }

    @Test
    @org.junit.jupiter.api.Tag("suspected-bug")
    void listOperationsShouldUpdateTheDisplayedList() throws Exception {
        DoublyLinkedList list = new DoublyLinkedList();
        LinkOperations operations = new LinkOperations();
        operations.insertTail(4, list);
        assertThat(list.isEmpty()).isFalse();
        assertThat(capture(list::display)).isEqualTo("4 " + System.lineSeparator());
    }

    @Test
    void rejectsNullArrayConstructorArgument() {
        assertThatThrownBy(() -> new DoublyLinkedList(null)).isInstanceOf(NullPointerException.class);
        assertThat(new DoublyLinkedList(new int[0]).isEmpty()).isTrue();
    }

    @Test
    void linkOperationsMutateTheirNodesAcrossInsertDeleteReverseAndClear() {
        DoublyLinkedList owner = new DoublyLinkedList();
        LinkOperations operations = new LinkOperations();
        operations.insertHead(2, owner);
        owner.head = new Link(-1);
        operations.insertHead(1, owner);
        operations.insertTail(3, owner);
        operations.insertElementByIndex(4, 2, owner);
        operations.insertOrdered(0, owner);
        operations.insertOrdered(3, owner);
        operations.insertOrdered(9, owner);

        operations.delete(4);
        assertThatThrownBy(() -> operations.delete(99)).isInstanceOf(RuntimeException.class);
        Link removedHead = operations.deleteHead();
        assertThat(removedHead.value).isEqualTo(0);
        assertThat(removedHead.next.value).isEqualTo(1);
        operations.deleteNode(removedHead.next);
        assertThat(operations.deleteTail().value).isEqualTo(9);

        operations.reverse();
        Link reversedHead = operations.deleteHead();
        assertThat(reversedHead.value).isEqualTo(3);
        assertThat(reversedHead.next.value).isEqualTo(3);
        assertThat(reversedHead.next.next.value).isEqualTo(2);
        operations.clearList();
    }

    @Test
    void supportsIndexInsertionAtHeadTailAndMiddleAndRejectsIndicesPastSize() {
        DoublyLinkedList headOwner = new DoublyLinkedList();
        LinkOperations headOperations = new LinkOperations();
        headOperations.insertHead(2, headOwner);
        headOwner.head = new Link(-1);
        headOperations.insertElementByIndex(1, 0, headOwner);
        assertThat(headOperations.deleteHead().value).isEqualTo(1);

        DoublyLinkedList tailOwner = new DoublyLinkedList();
        LinkOperations tailOperations = new LinkOperations();
        tailOperations.insertHead(1, tailOwner);
        tailOwner.head = new Link(-1);
        tailOperations.insertElementByIndex(2, 1, tailOwner);
        assertThat(tailOperations.deleteTail().value).isEqualTo(2);

        DoublyLinkedList middleOwner = new DoublyLinkedList();
        LinkOperations middleOperations = new LinkOperations();
        middleOperations.insertHead(1, middleOwner);
        middleOwner.head = new Link(-1);
        middleOperations.insertTail(3, middleOwner);
        middleOperations.insertElementByIndex(2, 1, middleOwner);
        Link first = middleOperations.deleteHead();
        assertThat(first.value).isEqualTo(1);
        assertThat(first.next.value).isEqualTo(2);
        assertThat(first.next.next.value).isEqualTo(3);
        assertThatThrownBy(() -> middleOperations.insertElementByIndex(4, 99, middleOwner))
            .isInstanceOf(IndexOutOfBoundsException.class);
    }

    @Test
    void deletingTheOnlyElementClearsEitherEndAndNodeDeletionHandlesEndCases() {
        DoublyLinkedList owner = new DoublyLinkedList();
        LinkOperations headOperations = new LinkOperations();
        headOperations.insertHead(1, owner);
        assertThat(headOperations.deleteHead().value).isEqualTo(1);

        headOperations.insertHead(2, owner);
        assertThat(headOperations.deleteTail().value).isEqualTo(2);

        headOperations.insertHead(3, owner);
        headOperations.delete(3);

        headOperations.insertHead(4, owner);
        headOperations.deleteNode(new Link(4));

        headOperations.insertHead(5, owner);
        Link left = new Link(6);
        Link middle = new Link(7);
        Link right = new Link(8);
        left.next = middle;
        middle.previous = left;
        middle.next = right;
        right.previous = middle;
        headOperations.deleteNode(middle);
        assertThat(left.next).isSameAs(right);
        assertThat(right.previous).isSameAs(left);
    }

    @Test
    @Tag("suspected-bug")
    void duplicateRemovalShouldRemoveEveryRepeatedValue() {
        DoublyLinkedList owner = new DoublyLinkedList();
        LinkOperations operations = new LinkOperations();
        operations.insertHead(1, owner);
        owner.head = new Link(-1);
        operations.insertTail(2, owner);
        operations.insertTail(2, owner);
        operations.insertTail(3, owner);

        Link first = operations.deleteHead();
        owner.head = first.next;
        operations.removeDuplicates(owner);

        Link remaining = operations.deleteHead();
        assertThat(remaining.value).isEqualTo(3);
    }

    @Test
    @Tag("suspected-bug")
    void negativeIndexInsertionShouldBeRejected() {
        DoublyLinkedList owner = new DoublyLinkedList();
        LinkOperations operations = new LinkOperations();
        operations.insertHead(1, owner);
        owner.head = new Link(-1);
        assertThatThrownBy(() -> operations.insertElementByIndex(2, -1, owner))
            .isInstanceOf(IndexOutOfBoundsException.class);
    }

    @Test
    void linkDisplayWritesItsValue() throws Exception {
        assertThat(capture(() -> new Link(42).displayLink())).isEqualTo("42 ");
    }

    private static String capture(Runnable action) throws Exception {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try (PrintStream captured = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(captured);
            action.run();
        } finally {
            System.setOut(original);
        }
        return output.toString(StandardCharsets.UTF_8);
    }
}
