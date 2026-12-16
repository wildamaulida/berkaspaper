package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Field;
import org.junit.jupiter.api.Test;

class DoublyLinkedListTest {
    @Test
    void emptyListDisplaysSafelyAndArrayConstructorRejectsNull() {
        DoublyLinkedList list = new DoublyLinkedList();
        assertThat(list.isEmpty()).isTrue();
        assertOutput(list::display, System.lineSeparator());
        assertOutput(list::displayBackwards, System.lineSeparator());
        list.head = new Link(3);
        list.head.next = new Link(4);
        assertOutput(list::display, "3 4 " + System.lineSeparator());
        assertThatThrownBy(() -> new DoublyLinkedList(null)).isInstanceOf(NullPointerException.class);
    }

    @Test
    @org.junit.jupiter.api.Tag("suspected-bug")
    void arrayConstructorShouldBuildTheRequestedList() {
        assertThatCode(() -> new DoublyLinkedList(new int[] {1, 2})).doesNotThrowAnyException();
    }

    @Test
    @org.junit.jupiter.api.Tag("suspected-bug")
    void linkOperationsShouldUpdateTheSuppliedList() {
        DoublyLinkedList list = new DoublyLinkedList();
        LinkOperations operations = new LinkOperations();
        operations.insertHead(5, list);

        assertThat(list.isEmpty()).isFalse();
    }

    @Test
    void linkOperationsMaintainOrderAcrossInsertDeleteReverseAndClear() throws ReflectiveOperationException {
        DoublyLinkedList owner = new DoublyLinkedList();
        LinkOperations operations = operationsFor(owner, 2, 4, 6);

        operations.insertHead(1, owner);
        owner.head = operationsHead(operations);
        operations.insertTail(7, owner);
        operations.insertElementByIndex(3, 2, owner);
        assertThat(linkValues(operationsHead(operations))).containsExactly(1, 2, 3, 4, 6, 7);
        assertThat(operationsSize(operations)).isEqualTo(6);

        operations.insertOrdered(5, owner);
        assertThat(linkValues(operationsHead(operations))).containsExactly(1, 2, 3, 4, 5, 6, 7);
        operations.delete(4);
        assertThat(linkValues(operationsHead(operations))).containsExactly(1, 2, 3, 5, 6, 7);
        assertThat(operations.deleteHead().value).isEqualTo(1);
        owner.head = operationsHead(operations);
        assertThat(operations.deleteTail().value).isEqualTo(7);
        operations.reverse();
        assertThat(linkValues(operationsHead(operations))).containsExactly(6, 5, 3, 2);

        operations.clearList();
        assertThat(operationsHead(operations)).isNull();
        assertThat(operationsSize(operations)).isZero();
        owner.head = null;
        operations.insertHead(9, owner);
        owner.head = operationsHead(operations);
        assertThat(linkValues(operationsHead(operations))).containsExactly(9);
    }

    @Test
    void supportsOrderedEndpointsIndexedBoundsAndDuplicateRemoval() throws ReflectiveOperationException {
        DoublyLinkedList owner = new DoublyLinkedList();
        LinkOperations operations = operationsFor(owner, 2, 4);

        operations.insertOrdered(1, owner);
        owner.head = operationsHead(operations);
        operations.insertOrdered(5, owner);
        operations.insertOrdered(3, owner);
        assertThat(linkValues(operationsHead(operations))).containsExactly(1, 2, 3, 4, 5);
        assertThatThrownBy(() -> operations.insertElementByIndex(8, 100, owner))
            .isInstanceOf(IndexOutOfBoundsException.class);

        DoublyLinkedList duplicateOwner = new DoublyLinkedList();
        LinkOperations duplicates = operationsFor(duplicateOwner, 1, 2, 2, 3);
        duplicates.removeDuplicates(duplicateOwner);
        assertThat(linkValues(operationsHead(duplicates))).containsExactly(1, 2, 3);
        assertThat(operationsSize(duplicates)).isEqualTo(3);
    }

    @Test
    void reportsMissingValuesWhenDeleting() throws ReflectiveOperationException {
        DoublyLinkedList owner = new DoublyLinkedList();
        LinkOperations operations = operationsFor(owner, 1, 2);
        assertThatThrownBy(() -> operations.delete(9)).isInstanceOf(RuntimeException.class);
    }

    @Test
    void deletesNodesByReferenceAtHeadMiddleAndTail() throws ReflectiveOperationException {
        DoublyLinkedList owner = new DoublyLinkedList();
        LinkOperations operations = operationsFor(owner, 1, 2, 3);
        Link head = operationsHead(operations);
        Link middle = head.next;
        Link tail = middle.next;

        operations.deleteNode(middle);
        assertThat(linkValues(operationsHead(operations))).containsExactly(1, 3);
        operations.deleteNode(tail);
        assertThat(linkValues(operationsHead(operations))).containsExactly(1);
        operations.deleteNode(head);
        assertThat(operationsHead(operations)).isNull();
    }

    @Test
    @org.junit.jupiter.api.Tag("suspected-bug")
    void deletingNodeAtAnEndShouldOnlyDecrementSizeOnce() throws ReflectiveOperationException {
        DoublyLinkedList owner = new DoublyLinkedList();
        LinkOperations operations = operationsFor(owner, 1, 2);
        operations.deleteNode(operationsHead(operations));

        assertThat(operationsSize(operations)).isEqualTo(1);
    }

    @Test
    @org.junit.jupiter.api.Tag("suspected-bug")
    void indexedInsertionAtAnEndShouldOnlyIncrementSizeOnce() throws ReflectiveOperationException {
        DoublyLinkedList owner = new DoublyLinkedList();
        LinkOperations operations = operationsFor(owner, 2);
        operations.insertElementByIndex(1, 0, owner);

        assertThat(operationsSize(operations)).isEqualTo(2);
    }

    private static LinkOperations operationsFor(DoublyLinkedList owner, int... values)
        throws ReflectiveOperationException {
        LinkOperations operations = new LinkOperations();
        for (int value : values) {
            operations.insertTail(value, owner);
            owner.head = operationsHead(operations);
        }
        return operations;
    }

    private static Link operationsHead(LinkOperations operations) throws ReflectiveOperationException {
        return readField(operations, "head", Link.class);
    }

    private static int operationsSize(LinkOperations operations) throws ReflectiveOperationException {
        return readField(operations, "size", Integer.class);
    }

    private static <T> T readField(Object target, String name, Class<T> type) throws ReflectiveOperationException {
        Field field = LinkOperations.class.getDeclaredField(name);
        field.setAccessible(true);
        return type.cast(field.get(target));
    }

    private static int[] linkValues(Link head) {
        java.util.List<Integer> values = new java.util.ArrayList<>();
        while (head != null) {
            values.add(head.value);
            head = head.next;
        }
        return values.stream().mapToInt(Integer::intValue).toArray();
    }

    private static void assertOutput(Runnable action, String expected) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try {
            System.setOut(new PrintStream(output));
            action.run();
        } finally {
            System.setOut(original);
        }
        assertThat(output.toString()).isEqualTo(expected);
    }
}
