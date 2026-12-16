package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.junit.jupiter.api.Test;

class IndexedPriorityQueueTest {

    @Test
    void offersPollsRemovesAndGrowsAgainstSortedReference() {
        IndexedPriorityQueue<Integer> queue = new IndexedPriorityQueue<>(1, null);
        List<Integer> reference = new ArrayList<>();
        assertThat(queue.peek()).isNull();
        assertThat(queue.poll()).isNull();
        assertThat(queue.remove(100)).isFalse();
        assertThat(queue.contains(100)).isFalse();

        for (int value : List.of(7, 2, 9, 2, -1, 4, 8, 3)) {
            assertThat(queue.offer(value)).isTrue();
            reference.add(value);
            assertThat(queue.size()).isEqualTo(reference.size());
            assertThat(queue.peek()).isEqualTo(reference.stream().min(Integer::compareTo).orElseThrow());
        }
        assertThat(queue.remove(Integer.valueOf(4))).isTrue();
        reference.remove(Integer.valueOf(4));
        reference.sort(Comparator.naturalOrder());
        int remaining = reference.size();
        for (int expected : reference) {
            assertThat(queue.poll()).isEqualTo(expected);
            assertThat(queue.size()).isEqualTo(--remaining);
        }
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.peek()).isNull();
        assertThat(queue.poll()).isNull();
    }

    @Test
    void updatesAndRemovesDistinctEqualElementsByIdentity() {
        IndexedPriorityQueue<Item> queue = new IndexedPriorityQueue<>(Comparator.comparingInt(item -> item.priority));
        Item first = new Item("same", 7);
        Item second = new Item("same", 3);
        Item third = new Item("third", 5);
        queue.offer(first);
        queue.offer(second);
        queue.offer(third);
        assertThat(queue.contains(first)).isTrue();
        assertThat(queue.contains(second)).isTrue();
        assertThat(queue.peek()).isSameAs(second);

        queue.decreaseKey(first, item -> item.priority = 1);
        assertThat(queue.peek()).isSameAs(first);
        queue.increaseKey(first, item -> item.priority = 9);
        assertThat(queue.peek()).isSameAs(second);
        queue.changeKey(third, item -> item.priority = 0);
        assertThat(queue.peek()).isSameAs(third);

        assertThat(queue.remove(first)).isTrue();
        assertThat(queue.contains(first)).isFalse();
        assertThat(queue.poll()).isSameAs(third);
        assertThat(queue.poll()).isSameAs(second);
        assertThat(queue.isEmpty()).isTrue();
    }

    @Test
    void validatesCapacityElementsAndUpdates() {
        assertThatThrownBy(() -> new IndexedPriorityQueue<>(0, null)).isInstanceOf(IllegalArgumentException.class);
        IndexedPriorityQueue<Integer> queue = new IndexedPriorityQueue<>();
        assertThatThrownBy(() -> queue.offer(null)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> queue.changeKey(1, value -> { })).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> queue.decreaseKey(1, value -> { })).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> queue.increaseKey(1, value -> { })).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> {
            IndexedPriorityQueue<Object> naturalOrder = new IndexedPriorityQueue<>();
            naturalOrder.offer(new Object());
            naturalOrder.offer(new Object());
        }).isInstanceOf(ClassCastException.class);

        queue.offer(3);
        queue.offer(1);
        queue.clear();
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.size()).isZero();
        assertThat(queue.contains(3)).isFalse();
        assertThat(queue.peek()).isNull();
    }

    @Test
    void growsBeyondSmallCapacityAndRetainsSortedPolling() {
        IndexedPriorityQueue<Integer> queue = new IndexedPriorityQueue<>(1, null);
        List<Integer> expected = new ArrayList<>();
        for (int value = 99; value >= 0; value--) {
            queue.offer(value);
        }
        for (int value = 0; value < 100; value++) {
            expected.add(value);
        }

        List<Integer> actual = new ArrayList<>();
        while (!queue.isEmpty()) {
            actual.add(queue.poll());
        }

        assertThat(actual).containsExactlyElementsOf(expected);
    }

    @Test
    void changeKeySiftsDownWhenPriorityBecomesLower() {
        IndexedPriorityQueue<Item> queue = new IndexedPriorityQueue<>(Comparator.comparingInt(item -> item.priority));
        Item first = new Item("first", 1);
        Item second = new Item("second", 2);
        Item third = new Item("third", 3);
        Item fourth = new Item("fourth", 4);
        queue.offer(first);
        queue.offer(second);
        queue.offer(third);
        queue.offer(fourth);

        queue.changeKey(first, item -> item.priority = 10);

        assertThat(queue.poll()).isSameAs(second);
        assertThat(queue.poll()).isSameAs(third);
        assertThat(queue.poll()).isSameAs(fourth);
        assertThat(queue.poll()).isSameAs(first);
    }

    private static final class Item {
        private final String id;
        private int priority;

        private Item(String id, int priority) {
            this.id = id;
            this.priority = priority;
        }

        @Override
        public boolean equals(Object other) {
            return other instanceof Item item && id.equals(item.id);
        }

        @Override
        public int hashCode() {
            return id.hashCode();
        }
    }
}
