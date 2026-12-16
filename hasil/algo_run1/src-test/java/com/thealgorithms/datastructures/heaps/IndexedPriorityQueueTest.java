package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;

import java.util.Comparator;
import org.junit.jupiter.api.Test;

class IndexedPriorityQueueTest {
    @Test
    void ordersOffersPollsRemovesAndTracksSizeAndIdentity() {
        IndexedPriorityQueue<String> queue = new IndexedPriorityQueue<>(Comparator.comparingInt(String::length));
        String longValue = new String("long");
        String shortValue = new String("a");
        String sameTextDistinctObject = new String("a");
        assertThat(queue.peek()).isNull();
        assertThat(queue.poll()).isNull();
        assertThat(queue.isEmpty()).isTrue();

        assertThat(queue.offer(longValue)).isTrue();
        queue.offer(shortValue);
        queue.offer(sameTextDistinctObject);
        assertThat(queue.size()).isEqualTo(3);
        assertThat(queue.peek()).isSameAs(shortValue);
        assertThat(queue.contains(shortValue)).isTrue();
        assertThat(queue.contains(new String("a"))).isFalse();
        assertThat(queue.remove(longValue)).isTrue();
        assertThat(queue.remove(longValue)).isFalse();
        assertThat(queue.size()).isEqualTo(2);
        assertThat(queue.poll()).isSameAs(shortValue);
        assertThat(queue.poll()).isSameAs(sameTextDistinctObject);
        assertThat(queue.isEmpty()).isTrue();
    }

    @Test
    void updatesKeysInEitherDirectionAndRejectsAbsentElements() {
        IndexedPriorityQueue<Entry> queue = new IndexedPriorityQueue<>(Comparator.comparingInt(entry -> entry.priority));
        Entry first = new Entry("first", 1);
        Entry second = new Entry("second", 3);
        Entry third = new Entry("third", 5);
        queue.offer(first);
        queue.offer(second);
        queue.offer(third);

        queue.decreaseKey(third, entry -> entry.priority = 0);
        assertThat(queue.peek()).isSameAs(third);
        queue.increaseKey(third, entry -> entry.priority = 8);
        assertThat(queue.peek()).isSameAs(first);
        queue.changeKey(second, entry -> entry.priority = -1);
        assertThat(queue.peek()).isSameAs(second);
        assertThat(queue.poll()).isSameAs(second);
        assertThat(queue.poll()).isSameAs(first);
        assertThat(queue.poll()).isSameAs(third);

        assertThatIllegalArgumentException().isThrownBy(() -> queue.changeKey(first, entry -> entry.priority = 4));
        assertThatIllegalArgumentException().isThrownBy(() -> queue.decreaseKey(first, entry -> entry.priority = 4));
        assertThatIllegalArgumentException().isThrownBy(() -> queue.increaseKey(first, entry -> entry.priority = 4));
    }

    @Test
    void growsClearsAndValidatesCapacityAndNullOffers() {
        assertThatIllegalArgumentException().isThrownBy(() -> new IndexedPriorityQueue<>(0, null));
        IndexedPriorityQueue<Integer> queue = new IndexedPriorityQueue<>(1, null);
        assertThatNullPointerException().isThrownBy(() -> queue.offer(null));
        queue.offer(3);
        queue.offer(1);
        queue.offer(2);
        assertThat(queue.poll()).isEqualTo(1);
        queue.clear();
        assertThat(queue.size()).isZero();
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.contains(3)).isFalse();
        assertThat(queue.peek()).isNull();
    }

    private static final class Entry {
        private final String name;
        private int priority;

        private Entry(String name, int priority) {
            this.name = name;
            this.priority = priority;
        }
    }
}
