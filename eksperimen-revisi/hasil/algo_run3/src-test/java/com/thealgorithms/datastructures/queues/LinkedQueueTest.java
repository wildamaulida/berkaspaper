package com.thealgorithms.datastructures.queues;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LinkedQueueTest {

    @Test
    void preservesFifoOrderAndSupportsIndexedPeeks() {
        LinkedQueue<Integer> queue = new LinkedQueue<>();

        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.size()).isZero();
        assertThat(queue.toString()).isEqualTo("[]");
        assertThatThrownBy(queue::dequeue).isInstanceOf(NoSuchElementException.class);
        assertThatThrownBy(queue::peekFront).isInstanceOf(NoSuchElementException.class);
        assertThatThrownBy(queue::peekRear).isInstanceOf(NoSuchElementException.class);
        assertThatThrownBy(() -> queue.peek(1)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> queue.enqueue(null)).isInstanceOf(IllegalArgumentException.class);

        queue.enqueue(10);
        assertThat(queue.size()).isEqualTo(1);
        assertThat(queue.peekFront()).isEqualTo(10);
        assertThat(queue.peekRear()).isEqualTo(10);
        assertThat(queue.peek(1)).isEqualTo(10);
        queue.enqueue(20);
        assertThat(queue.size()).isEqualTo(2);
        queue.enqueue(30);
        assertThat(queue.size()).isEqualTo(3);
        assertThat(queue.peek(2)).isEqualTo(20);
        assertThat(queue.peek(3)).isEqualTo(30);
        assertThat(queue.toString()).isEqualTo("[10, 20, 30]");
        assertThatThrownBy(() -> queue.peek(0)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> queue.peek(4)).isInstanceOf(IndexOutOfBoundsException.class);

        assertThat(queue.dequeue()).isEqualTo(10);
        assertThat(queue.size()).isEqualTo(2);
        assertThat(queue.peekFront()).isEqualTo(20);
        assertThat(queue.peekRear()).isEqualTo(30);
        assertThat(queue.dequeue()).isEqualTo(20);
        assertThat(queue.size()).isEqualTo(1);
        assertThat(queue.dequeue()).isEqualTo(30);
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.size()).isZero();
        queue.enqueue(40);
        assertThat(queue.peekFront()).isEqualTo(40);
        assertThat(queue.peekRear()).isEqualTo(40);
    }

    @Test
    void iteratesInQueueOrderAndClearResetsContents() {
        LinkedQueue<String> queue = new LinkedQueue<>();
        queue.enqueue("a");
        queue.enqueue("b");
        queue.enqueue("c");

        Iterator<String> iterator = queue.iterator();
        assertThat(iterator.hasNext()).isTrue();
        assertThat(iterator.next()).isEqualTo("a");
        assertThat(iterator.next()).isEqualTo("b");
        assertThat(iterator.next()).isEqualTo("c");
        assertThat(iterator.hasNext()).isFalse();
        assertThatThrownBy(iterator::next).isInstanceOf(NoSuchElementException.class);
        assertThat(queue).containsExactly("a", "b", "c");

        queue.clear();
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.size()).isZero();
        assertThat(queue.toString()).isEqualTo("[]");
        queue.enqueue("after clear");
        assertThat(queue).containsExactly("after clear");
        assertThat(queue.dequeue()).isEqualTo("after clear");
        assertThat(queue).isEmpty();
    }
}
