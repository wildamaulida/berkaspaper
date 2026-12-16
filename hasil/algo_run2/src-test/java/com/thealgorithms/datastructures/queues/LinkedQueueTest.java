package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

class LinkedQueueTest {

    @Test
    void enqueuesAndDequeuesInFifoOrderAndSupportsPeekingByPosition() {
        LinkedQueue<Integer> queue = new LinkedQueue<>();
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.size()).isZero();
        assertThat(queue).hasToString("[]");
        assertThatThrownBy(queue::dequeue).isInstanceOf(NoSuchElementException.class);
        assertThatThrownBy(queue::peekFront).isInstanceOf(NoSuchElementException.class);
        assertThatThrownBy(queue::peekRear).isInstanceOf(NoSuchElementException.class);

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        assertThat(queue.isEmpty()).isFalse();
        assertThat(queue.size()).isEqualTo(3);
        assertThat(queue.peekFront()).isEqualTo(10);
        assertThat(queue.peekRear()).isEqualTo(30);
        assertThat(queue.peek(1)).isEqualTo(10);
        assertThat(queue.peek(2)).isEqualTo(20);
        assertThat(queue.peek(3)).isEqualTo(30);
        assertThat(queue).hasToString("[10, 20, 30]");
        assertThatThrownBy(() -> queue.peek(0)).isInstanceOf(IndexOutOfBoundsException.class);
        assertThatThrownBy(() -> queue.peek(4)).isInstanceOf(IndexOutOfBoundsException.class);

        Iterator<Integer> iterator = queue.iterator();
        assertThat(iterator.hasNext()).isTrue();
        assertThat(iterator.next()).isEqualTo(10);
        assertThat(iterator.next()).isEqualTo(20);
        assertThat(iterator.next()).isEqualTo(30);
        assertThat(iterator.hasNext()).isFalse();
        assertThatThrownBy(iterator::next).isInstanceOf(NoSuchElementException.class);

        assertThat(queue.dequeue()).isEqualTo(10);
        assertThat(queue.dequeue()).isEqualTo(20);
        assertThat(queue.dequeue()).isEqualTo(30);
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.size()).isZero();
        queue.enqueue(40);
        assertThat(queue.peekFront()).isEqualTo(40);
        assertThat(queue.peekRear()).isEqualTo(40);
    }

    @Test
    void rejectsNullAndClearResetsQueue() {
        LinkedQueue<String> queue = new LinkedQueue<>();
        assertThatThrownBy(() -> queue.enqueue(null)).isInstanceOf(IllegalArgumentException.class);

        queue.enqueue("a");
        queue.enqueue("b");
        queue.clear();
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.size()).isZero();
        assertThat(queue).hasToString("[]");
        assertThatThrownBy(() -> queue.peek(1)).isInstanceOf(IndexOutOfBoundsException.class);
        queue.enqueue("after clear");
        assertThat(queue.dequeue()).isEqualTo("after clear");
    }
}
