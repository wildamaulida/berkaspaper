package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class SinglyLinkedListTest {
    @Test
    void insertsAtHeadTailAndArbitraryPositionsAndDeletesByPosition() {
        SinglyLinkedList list = new SinglyLinkedList();
        assertThat(list.isEmpty()).isTrue();
        assertThat(list.size()).isZero();
        list.insert(2);
        list.insertHead(1);
        list.insertNth(3, 2);
        list.insertNth(9, 2);
        assertThat(list.toString()).isEqualTo("1->2->9->3");
        assertThat(list.size()).isEqualTo(4);
        assertThat(list.getNth(0)).isEqualTo(1);
        assertThat(list.getNth(2)).isEqualTo(9);

        list.deleteHead();
        list.deleteNth(1);
        list.delete();
        assertThat(list.toString()).isEqualTo("2");
        assertThat(list.size()).isEqualTo(1);
        list.delete();
        assertThat(list.isEmpty()).isTrue();
        assertThat(list.count()).isZero();
    }

    @Test
    void validatesInsertDeleteAndGetBounds() {
        SinglyLinkedList list = new SinglyLinkedList();
        assertThatThrownBy(list::delete).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> list.deleteNth(0)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> list.getNth(0)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> list.insertNth(1, -1)).isInstanceOf(IndexOutOfBoundsException.class);
        list.insert(1);
        assertThatThrownBy(() -> list.insertNth(2, 2)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> list.getNth(-1)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> list.getNth(1)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> list.deleteNth(1)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> list.checkBounds(3, 0, 2)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> list.checkBounds(-1, 0, 2)).isInstanceOf(IndexOutOfBoundsException.class);
    }

    @Test
    void swapsValuesSearchesAndProvidesAnIterator() {
        SinglyLinkedList list = listOf(1, 2, 3, 4);
        list.swapNodes(1, 4);
        assertThat(list.toString()).isEqualTo("4->2->3->1");
        list.swapNodes(2, 3);
        assertThat(list.toString()).isEqualTo("4->3->2->1");
        list.swapNodes(2, 2);
        list.swapNodes(2, 99);
        list.swapNodes(1, 4);
        assertThat(list.search(3)).isTrue();
        assertThat(list.search(99)).isFalse();
        assertThat(toValues(list)).containsExactly(1, 3, 2, 4);

        Iterator<Integer> iterator = list.iterator();
        while (iterator.hasNext()) {
            iterator.next();
        }
        assertThatThrownBy(iterator::next).isInstanceOf(java.util.NoSuchElementException.class);
    }

    @Test
    void reversesIterativelyAndRecursivelyAndDetectsCycles() {
        SinglyLinkedList list = listOf(1, 2, 3);
        list.setHead(list.reverseListIter(list.getHead()));
        assertThat(list.toString()).isEqualTo("3->2->1");
        list.setHead(list.reverseListRec(list.getHead()));
        assertThat(list.toString()).isEqualTo("1->2->3");
        assertThat(list.reverseListIter(null)).isNull();
        assertThat(list.reverseListRec(null)).isNull();
        assertThat(list.detectLoop()).isFalse();

        SinglyLinkedList cyclic = new SinglyLinkedList();
        SinglyLinkedListNode first = new SinglyLinkedListNode(1);
        first.next = new SinglyLinkedListNode(2, first);
        cyclic.setHead(first);
        assertThat(cyclic.detectLoop()).isTrue();
        assertThat(listOf(1, 2).detectLoop()).isFalse();
    }

    @Test
    void countsMiddleAndFormatsPrintOutput() throws Exception {
        SinglyLinkedList list = listOf(1, 2, 3, 4);
        assertThat(list.middle().value).isEqualTo(2);
        assertThat(list.count()).isEqualTo(4);
        assertThat(list.toString()).isEqualTo("1->2->3->4");
        assertThat(capture(list::print)).isEqualTo("1->2->3->4" + System.lineSeparator());

        list.clear();
        assertThat(list.isEmpty()).isTrue();
        assertThat(list.size()).isZero();
        assertThat(list.middle()).isNull();
        assertThat(capture(list::print)).isEmpty();
    }

    @Test
    @Tag("suspected-bug")
    void removesDuplicateRunsThatDoNotBeginAtTheHead() {
        SinglyLinkedList list = listOf(1, 2, 2, 3, 4, 4);
        list.deleteDuplicates();
        assertThat(list.toString()).isEqualTo("1->3");
    }

    @Test
    @Tag("suspected-bug")
    void removesDuplicateRunAtTheHead() {
        SinglyLinkedList list = listOf(1, 1, 2, 3);
        list.deleteDuplicates();
        assertThat(list.toString()).isEqualTo("2->3");
    }

    @Test
    void executableExampleRunsThroughItsDemonstrationSequences() throws Exception {
        String output = capture(() -> SinglyLinkedList.main(new String[0]));
        assertThat(output).contains("10->7->5->3->1", "7->3", "0->2->3->4");
    }

    @Test
    void deletesAtAnInteriorIndexAndAcceptsValidBounds() {
        SinglyLinkedList list = listOf(1, 2, 3, 4);
        list.deleteNth(3);
        assertThat(list.toString()).isEqualTo("1->2->3");
        list.checkBounds(2, 0, 2);
    }

    private static SinglyLinkedList listOf(int... values) {
        SinglyLinkedList list = new SinglyLinkedList();
        for (int value : values) {
            list.insert(value);
        }
        return list;
    }

    private static List<Integer> toValues(Iterable<Integer> iterable) {
        List<Integer> values = new ArrayList<>();
        for (int value : iterable) {
            values.add(value);
        }
        return values;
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
