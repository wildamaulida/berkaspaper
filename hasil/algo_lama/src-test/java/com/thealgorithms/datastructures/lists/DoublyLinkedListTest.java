package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

final class DoublyLinkedListTest {
    @Test
    void shouldStartEmpty() {
        DoublyLinkedList list = new DoublyLinkedList();

        assertThat(list.isEmpty()).isTrue();
    }

    @Test
    void shouldRejectNullArrayConstructor() {
        assertThatThrownBy(() -> new DoublyLinkedList(null))
            .isInstanceOf(NullPointerException.class);
    }

    @Test
    void shouldAcceptAnEmptyArrayAndPrintEmptyLists() {
        DoublyLinkedList list = new DoublyLinkedList(new int[0]);
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            list.display();
            list.displayBackwards();
        } finally {
            System.setOut(originalOut);
        }

        assertThat(list.isEmpty()).isTrue();
        assertThat(output.toString()).isEqualTo(System.lineSeparator() + System.lineSeparator());

        list.head = new Link(7);
        list.head.next = new Link(9);
        output.reset();
        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            list.display();
        } finally {
            System.setOut(originalOut);
        }
        assertThat(output.toString()).isEqualTo("7 9 " + System.lineSeparator());
    }

    @Test
    void shouldDisplayBackwardsWhenTailIsSet() throws ReflectiveOperationException {
        DoublyLinkedList list = new DoublyLinkedList();
        list.head = new Link(7);
        list.head.next = new Link(9);
        list.head.next.previous = list.head;
        Field tail = DoublyLinkedList.class.getDeclaredField("tail");
        tail.setAccessible(true);
        tail.set(list, list.head.next);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            list.displayBackwards();
        } finally {
            System.setOut(originalOut);
        }

        assertThat(output.toString()).isEqualTo("9 7 " + System.lineSeparator());
    }

    @Tag("suspected-bug")
    @Test
    void shouldConstructFromNonEmptyArray() {
        assertThat(new DoublyLinkedList(new int[] {1, 2, 3}).isEmpty()).isFalse();
    }

    @Test
    void shouldConstructFromNonEmptyArrayCurrentBehavior() {
        assertThatThrownBy(() -> new DoublyLinkedList(new int[] {1, 2, 3}))
            .isInstanceOf(NullPointerException.class);
    }

    @Test
    void shouldDeleteTheInsertedHead() {
        DoublyLinkedList list = new DoublyLinkedList();
        LinkOperations operations = new LinkOperations();
        operations.insertHead(10, list);

        assertThat(operations.deleteHead().value).isEqualTo(10);
    }

    @Test
    void shouldDeleteMissingElementWithContractMessage() {
        LinkOperations operations = new LinkOperations();
        DoublyLinkedList list = new DoublyLinkedList();
        operations.insertHead(5, list);

        assertThatThrownBy(() -> operations.delete(7))
            .isInstanceOf(RuntimeException.class)
            .hasMessage("The element to be deleted does not exist!");
    }

    @Tag("suspected-bug")
    @Test
    void shouldKeepTheBackingListInSyncWhenInsertingAHead() {
        DoublyLinkedList list = new DoublyLinkedList();
        new LinkOperations().insertHead(10, list);

        assertThat(list.isEmpty()).isFalse();
    }

    @Test
    void shouldExposeCurrentBehaviorWhenOperationsAreNotAttachedToTheList() {
        DoublyLinkedList list = new DoublyLinkedList();
        new LinkOperations().insertHead(10, list);

        assertThat(list.isEmpty()).isTrue();
    }

    @Tag("suspected-bug")
    @Test
    void shouldRunTheLinkedListDemonstration() {
        Link.main(new String[0]);
    }

    @Test
    void shouldRunTheLinkedListDemonstrationCurrentBehavior() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            assertThatThrownBy(() -> Link.main(new String[0])).isInstanceOf(NullPointerException.class);
        } finally {
            System.setOut(originalOut);
        }
        assertThat(output.toString()).contains(System.lineSeparator());
    }

    @Test
    void shouldInsertAndDeleteAtHeadTailAndMiddle() {
        DoublyLinkedList container = new DoublyLinkedList();
        LinkOperations operations = new LinkOperations();
        operations.insertTail(10, container);
        container.head = new Link(-1);
        operations.insertHead(5, container);
        operations.insertTail(30, container);
        operations.insertElementByIndex(20, 2, container);
        operations.insertElementByIndex(1, 0, container);
        operations.insertElementByIndex(40, 6, container);

        assertThat(operations.deleteHead().value).isEqualTo(1);
        operations.delete(20);
        operations.delete(5);
        operations.delete(40);
        assertThat(operations.deleteTail().value).isEqualTo(30);
        assertThat(operations.deleteHead().value).isEqualTo(10);
        assertThat(container.isEmpty()).isFalse();
        assertThatThrownBy(() -> operations.insertElementByIndex(0, 3, container))
            .isInstanceOf(IndexOutOfBoundsException.class);
    }

    @Test
    void shouldOrderReverseAndClearOperations() {
        DoublyLinkedList container = new DoublyLinkedList();
        LinkOperations operations = new LinkOperations();
        operations.insertTail(10, container);
        container.head = new Link(-1);
        operations.insertTail(20, container);
        operations.insertOrdered(5, container);
        operations.insertOrdered(15, container);
        operations.insertOrdered(30, container);

        Link first = operations.deleteHead();
        assertThat(first.value).isEqualTo(5);
        assertThat(first.next.value).isEqualTo(10);
        operations.reverse();
        assertThat(operations.deleteHead().value).isEqualTo(30);
        operations.clearList();
        operations.insertHead(7, new DoublyLinkedList());
        assertThat(operations.deleteTail().value).isEqualTo(7);
    }

    @Test
    void shouldRemoveDuplicateValuesAndDeleteStandaloneNodes() throws ReflectiveOperationException {
        DoublyLinkedList container = new DoublyLinkedList();
        LinkOperations operations = new LinkOperations();
        operations.insertTail(1, container);
        container.head = new Link(1);
        container.head.next = new Link(2);
        container.head.next.next = new Link(2);
        container.head.next.next.next = new Link(3);
        operations.insertTail(2, container);
        operations.insertTail(2, container);
        operations.insertTail(3, container);
        operations.removeDuplicates(container);
        assertThat(operations.deleteHead().value).isEqualTo(1);
        assertThat(operations.deleteHead().value).isEqualTo(2);
        assertThat(operations.deleteHead().value).isEqualTo(3);

        LinkOperations deleteNodeOperations = new LinkOperations();
        DoublyLinkedList empty = new DoublyLinkedList();
        deleteNodeOperations.insertTail(1, empty);
        empty.head = new Link(-1);
        deleteNodeOperations.insertTail(2, empty);
        Field operationsHead = LinkOperations.class.getDeclaredField("head");
        operationsHead.setAccessible(true);
        deleteNodeOperations.deleteNode((Link) operationsHead.get(deleteNodeOperations));
        assertThat(deleteNodeOperations.deleteHead().value).isEqualTo(2);

        LinkOperations tailDeleteOperations = new LinkOperations();
        DoublyLinkedList tailDeleteContainer = new DoublyLinkedList();
        tailDeleteOperations.insertTail(1, tailDeleteContainer);
        tailDeleteContainer.head = new Link(-1);
        tailDeleteOperations.insertTail(2, tailDeleteContainer);
        Link tail = new Link(3);
        tailDeleteOperations.deleteNode(tail);
        assertThat(tailDeleteOperations.deleteHead().value).isEqualTo(1);

        Link middle = new Link(2);
        middle.previous = new Link(1);
        middle.next = new Link(3);
        deleteNodeOperations.deleteNode(middle);
        assertThat(middle.previous.next).isSameAs(middle.next);
        assertThat(middle.next.previous).isSameAs(middle.previous);
    }
}
