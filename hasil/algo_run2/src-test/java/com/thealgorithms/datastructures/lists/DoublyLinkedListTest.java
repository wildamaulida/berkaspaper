package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class DoublyLinkedListTest {
    @Test
    void helperOperationsMaintainAForwardAndBackwardChain() throws ReflectiveOperationException {
        DoublyLinkedList list = new DoublyLinkedList();
        LinkOperations operations = new LinkOperations();
        operations.insertTail(2, list);
        syncEndpoints(operations, list);
        operations.insertTail(4, list);
        syncEndpoints(operations, list);
        operations.insertElementByIndex(3, 1, list);
        assertThat(captureBothDirections(list)).isEqualTo("2 3 4 \n4 3 2 \n");

        operations.insertOrdered(1, list);
        syncEndpoints(operations, list);
        assertThat(captureBothDirections(list)).isEqualTo("1 2 3 4 \n4 3 2 1 \n");
        operations.delete(3);
        assertThat(captureBothDirections(list)).isEqualTo("1 2 4 \n4 2 1 \n");

        operations.reverse();
        syncEndpoints(operations, list);
        assertThat(captureBothDirections(list)).isEqualTo("4 2 1 \n1 2 4 \n");
        operations.deleteHead();
        syncEndpoints(operations, list);
        operations.deleteTail();
        syncEndpoints(operations, list);
        assertThat(captureBothDirections(list)).isEqualTo("2 \n2 \n");
        operations.clearList();
        syncEndpoints(operations, list);
        assertThat(list.isEmpty()).isTrue();
        assertThat(captureBothDirections(list)).isEqualTo("\n\n");
    }

    @Test
    void duplicateRemovalAndNodeDeletionChangeTheDisplayedContents() throws ReflectiveOperationException {
        DoublyLinkedList list = new DoublyLinkedList();
        LinkOperations operations = new LinkOperations();
        operations.insertTail(1, list);
        syncEndpoints(operations, list);
        operations.insertTail(2, list);
        operations.insertTail(2, list);
        operations.insertTail(3, list);
        syncEndpoints(operations, list);
        assertThat(captureBothDirections(list)).isEqualTo("1 2 2 3 \n3 2 2 1 \n");
        operations.removeDuplicates(list);
        syncEndpoints(operations, list);
        assertThat(captureBothDirections(list)).isEqualTo("1 2 3 \n3 2 1 \n");

        Link middle = operationsHead(operations).next;
        operations.deleteNode(middle);
        syncEndpoints(operations, list);
        assertThat(captureBothDirections(list)).isEqualTo("1 3 \n3 1 \n");
    }

    @Test
    void emptyListDisplaysNoValues() {
        DoublyLinkedList list = new DoublyLinkedList();
        assertThat(list.isEmpty()).isTrue();
        assertThat(captureBothDirections(list)).isEqualTo("\n\n");
    }

    @Test
    void indexAndOrderedInsertionsCoverHeadTailAndBounds() throws ReflectiveOperationException {
        DoublyLinkedList list = new DoublyLinkedList(new int[0]);
        LinkOperations operations = new LinkOperations();
        operations.insertTail(3, list);
        syncEndpoints(operations, list);
        operations.insertElementByIndex(1, 0, list);
        syncEndpoints(operations, list);
        assertThat(captureBothDirections(list)).isEqualTo("1 3 \n3 1 \n");
        assertThatThrownBy(() -> operations.insertElementByIndex(9, 10, list)).isInstanceOf(IndexOutOfBoundsException.class);

        operations.insertOrdered(5, list);
        syncEndpoints(operations, list);
        assertThat(captureBothDirections(list)).isEqualTo("1 3 5 \n5 3 1 \n");
        operations.insertOrdered(0, list);
        syncEndpoints(operations, list);
        assertThat(captureBothDirections(list)).isEqualTo("0 1 3 5 \n5 3 1 0 \n");
    }

    @Test
    void indexInsertionAtCurrentSizeAppendsToTheTail() throws ReflectiveOperationException {
        DoublyLinkedList list = new DoublyLinkedList();
        LinkOperations operations = new LinkOperations();
        operations.insertTail(1, list);
        syncEndpoints(operations, list);
        operations.insertTail(3, list);
        syncEndpoints(operations, list);

        operations.insertElementByIndex(5, 2, list);
        syncEndpoints(operations, list);

        assertThat(captureBothDirections(list)).isEqualTo("1 3 5 \n5 3 1 \n");
    }

    @Test
    @Tag("suspected-bug")
    void insertingAtTheHeadMustNotCorruptTheSizeUsedByLaterIndexInsertions() throws ReflectiveOperationException {
        DoublyLinkedList list = new DoublyLinkedList();
        LinkOperations operations = new LinkOperations();
        operations.insertTail(3, list);
        syncEndpoints(operations, list);
        operations.insertElementByIndex(1, 0, list);
        syncEndpoints(operations, list);

        operations.insertElementByIndex(5, 2, list);
        syncEndpoints(operations, list);

        assertThat(captureBothDirections(list)).isEqualTo("1 3 5 \n5 3 1 \n");
    }

    @Test
    void deletingNodesAtEitherEndAndReversingEmptyStateAreSafe() throws ReflectiveOperationException {
        DoublyLinkedList list = new DoublyLinkedList();
        LinkOperations operations = new LinkOperations();
        operations.reverse();
        operations.insertTail(1, list);
        syncEndpoints(operations, list);
        operations.insertTail(2, list);
        operations.insertTail(3, list);
        syncEndpoints(operations, list);
        operations.deleteNode(operationsTail(operations));
        syncEndpoints(operations, list);
        assertThat(captureBothDirections(list)).isEqualTo("1 2 \n2 1 \n");
        operations.deleteNode(operationsHead(operations));
        syncEndpoints(operations, list);
        assertThat(captureBothDirections(list)).isEqualTo("2 \n2 \n");
        assertThatThrownBy(() -> operations.delete(99)).isInstanceOf(RuntimeException.class);
    }

    @Test
    @Tag("suspected-bug")
    void linkDemoDisplaysTheListAfterEachOperation() {
        String output = captureOutput(() -> Link.main(new String[0]));

        assertThat(output)
            .contains(
                "10 7 13 \n13 7 10 \n",
                "3 5 10 13 23 67 \n",
                "67 23 13 10 5 3 \n")
            .endsWith("20 \n20 \n");
    }

    @Test
    @Tag("suspected-bug")
    void arrayConstructorShouldBuildAListInInputOrder() {
        DoublyLinkedList list = new DoublyLinkedList(new int[] {2, 5, 8});
        assertThat(list.isEmpty()).isFalse();
        assertThat(captureBothDirections(list)).isEqualTo("2 5 8 \n8 5 2 \n");
    }

    private static void syncEndpoints(LinkOperations operations, DoublyLinkedList list) throws ReflectiveOperationException {
        list.head = operationsHead(operations);
        Field tail = DoublyLinkedList.class.getDeclaredField("tail");
        tail.setAccessible(true);
        tail.set(list, operationsTail(operations));
    }

    private static Link operationsHead(LinkOperations operations) throws ReflectiveOperationException {
        return (Link) operationsField("head").get(operations);
    }

    private static Link operationsTail(LinkOperations operations) throws ReflectiveOperationException {
        return (Link) operationsField("tail").get(operations);
    }

    private static Field operationsField(String name) throws ReflectiveOperationException {
        Field field = LinkOperations.class.getDeclaredField(name);
        field.setAccessible(true);
        return field;
    }

    private static String captureBothDirections(DoublyLinkedList list) {
        return captureOutput(() -> {
            list.display();
            list.displayBackwards();
        });
    }

    private static String captureOutput(Runnable action) {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try (PrintStream captured = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            System.setOut(captured);
            action.run();
        } finally {
            System.setOut(original);
        }
        return bytes.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
