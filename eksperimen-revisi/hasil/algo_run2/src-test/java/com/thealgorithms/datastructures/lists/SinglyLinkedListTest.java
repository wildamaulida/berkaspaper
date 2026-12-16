package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

class SinglyLinkedListTest {
    @Test
    void insertsReadsSearchesDeletesAndMaintainsIterationOrder() {
        SinglyLinkedList list = new SinglyLinkedList();
        assertThat(list.isEmpty()).isTrue();
        assertThat(list.toString()).isEmpty();
        list.insert(3);
        list.insertHead(1);
        list.insertNth(2, 1);
        list.insertNth(4, 3);
        assertThat(list.toString()).isEqualTo("1->2->3->4");
        assertThat(list.size()).isEqualTo(4);
        assertThat(list.count()).isEqualTo(4);
        assertThat(list.getNth(0)).isEqualTo(1);
        assertThat(list.getNth(3)).isEqualTo(4);
        assertThat(list.search(3)).isTrue();
        assertThat(list.search(8)).isFalse();
        java.util.List<Integer> iterated = new ArrayList<>();
        list.forEach(iterated::add);
        assertThat(iterated).containsExactly(1, 2, 3, 4);

        list.deleteNth(1);
        list.delete();
        assertThat(list.toString()).isEqualTo("1->3");
        list.deleteHead();
        assertThat(list.toString()).isEqualTo("3");
        assertThat(list.size()).isEqualTo(1);
    }

    @Test
    void rejectsInvalidPositionsAndIteratorExhaustion() {
        SinglyLinkedList list = new SinglyLinkedList();
        assertThatThrownBy(list::delete).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> list.getNth(0)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> list.insertNth(1, 1)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> list.deleteNth(-1)).isInstanceOf(IndexOutOfBoundsException.class);

        list.insert(6);
        var iterator = list.iterator();
        assertThat(iterator.next()).isEqualTo(6);
        assertThatThrownBy(iterator::next).isInstanceOf(NoSuchElementException.class);
        assertThatThrownBy(() -> list.insertNth(9, 2)).isInstanceOf(IndexOutOfBoundsException.class);
    }

    @Test
    void swapsValuesReversesNodesAndRemovesRepeatedRuns() {
        SinglyLinkedList list = of(1, 2, 3, 4);
        list.swapNodes(1, 4);
        assertThat(list.toString()).isEqualTo("4->2->3->1");
        list.swapNodes(2, 99);
        assertThat(list.toString()).isEqualTo("4->2->3->1");
        assertThat(values(list.reverseListIter(list.getHead()))).containsExactly(1, 3, 2, 4);

        list = of(1, 2, 2, 3, 4, 4, 5);
        list.deleteDuplicates();
        assertThat(list.toString()).isEqualTo("1->2->3->4->5");
        list.clear();
        assertThat(list.isEmpty()).isTrue();
        assertThat(list.size()).isZero();
    }

    @Test
    void recursiveReverseAndMiddleReturnTheExpectedNodes() {
        SinglyLinkedList list = of(1, 2, 3, 4, 5);
        assertThat(list.middle().value).isEqualTo(3);
        assertThat(of(1, 2, 3, 4).middle().value).isEqualTo(2);
        assertThat(values(list.reverseListRec(list.getHead()))).containsExactly(5, 4, 3, 2, 1);
        assertThat(new SinglyLinkedList().middle()).isNull();
        assertThat(list.detectLoop()).isFalse();
        assertThat(new SinglyLinkedList().reverseListIter(null)).isNull();
    }

    @Test
    void detectsALoopWhenTheTailPointsBackIntoTheList() {
        SinglyLinkedListNode first = new SinglyLinkedListNode(1);
        SinglyLinkedListNode second = new SinglyLinkedListNode(2);
        first.next = second;
        second.next = first;
        SinglyLinkedList list = new SinglyLinkedList(first, 2);

        assertThat(list.detectLoop()).isTrue();
    }

    @Test
    void demonstrationMainPrintsItsResultingListStates() {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try (PrintStream captured = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            System.setOut(captured);
            SinglyLinkedList.main(new String[0]);
        } finally {
            System.setOut(original);
        }
        String output = bytes.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
        assertThat(output).contains("10->7->5->3->1", "7->3", "0->2->3->4");
    }

    @Test
    @org.junit.jupiter.api.Tag("suspected-bug")
    void deletingDuplicateRunsShouldKeepTheTrackedSizeConsistent() {
        SinglyLinkedList list = of(1, 2, 2, 3, 3, 3, 4);
        list.deleteDuplicates();
        assertThat(list.toString()).isEqualTo("1->2->3->4");
        assertThat(list.size()).isEqualTo(4);
    }

    private static SinglyLinkedList of(int... values) {
        SinglyLinkedList list = new SinglyLinkedList();
        for (int value : values) {
            list.insert(value);
        }
        return list;
    }

    private static java.util.List<Integer> values(SinglyLinkedListNode node) {
        java.util.List<Integer> values = new java.util.ArrayList<>();
        while (node != null) {
            values.add(node.value);
            node = node.next;
        }
        return values;
    }
}
