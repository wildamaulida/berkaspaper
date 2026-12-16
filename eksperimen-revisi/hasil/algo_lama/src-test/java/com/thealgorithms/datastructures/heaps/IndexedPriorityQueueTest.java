package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import org.junit.jupiter.api.Test;

final class IndexedPriorityQueueTest {
    private static final Comparator<Item> ORDER = Comparator.comparingInt(item -> item.priority);

    @Test
    void shouldMatchPriorityQueueAcrossOfferPollAndRemoveOperations() {
        IndexedPriorityQueue<Item> queue = new IndexedPriorityQueue<>(1, ORDER);
        PriorityQueue<Item> model = new PriorityQueue<>(ORDER);
        List<Item> items = new ArrayList<>();
        for (int priority : new int[] {7, -2, 9, 0, -2, 5, Integer.MAX_VALUE, Integer.MIN_VALUE}) {
            Item item = new Item(priority);
            items.add(item);
            assertThat(queue.offer(item)).isTrue();
            model.offer(item);
            assertThat(queue.size()).isEqualTo(model.size());
            assertThat(queue.peek()).isSameAs(model.peek());
        }

        Item removed = items.get(2);
        assertThat(queue.contains(removed)).isTrue();
        assertThat(queue.remove(removed)).isTrue();
        assertThat(model.remove(removed)).isTrue();
        assertThat(queue.remove(new Item(123))).isFalse();
        while (!model.isEmpty()) {
            assertThat(queue.poll()).isSameAs(model.remove());
        }
        assertThat(queue.poll()).isNull();
        assertThat(queue.peek()).isNull();
        assertThat(queue.isEmpty()).isTrue();
    }

    @Test
    void shouldRestoreOrderForChangeDecreaseAndIncreaseKey() {
        IndexedPriorityQueue<Item> queue = new IndexedPriorityQueue<>(ORDER);
        Item first = new Item(4);
        Item second = new Item(8);
        Item third = new Item(12);
        queue.offer(first);
        queue.offer(second);
        queue.offer(third);

        queue.decreaseKey(third, item -> item.priority = -1);
        assertThat(queue.peek()).isSameAs(third);
        queue.increaseKey(third, item -> item.priority = 20);
        assertThat(queue.peek()).isSameAs(first);
        queue.changeKey(second, item -> item.priority = -2);
        assertThat(queue.peek()).isSameAs(second);
        assertThat(queue.poll()).isSameAs(second);
        assertThat(queue.poll()).isSameAs(first);
        assertThat(queue.poll()).isSameAs(third);
    }

    @Test
    void shouldRetainDistinctIdentityHandlesForEqualValuesAndClearCompletely() {
        IndexedPriorityQueue<String> queue = new IndexedPriorityQueue<>(String.CASE_INSENSITIVE_ORDER);
        String first = new String("same");
        String second = new String("same");
        queue.offer(first);
        queue.offer(second);

        assertThat(queue.size()).isEqualTo(2);
        assertThat(queue.contains(first)).isTrue();
        assertThat(queue.contains(second)).isTrue();
        assertThat(queue.remove(first)).isTrue();
        assertThat(queue.contains(first)).isFalse();
        assertThat(queue.contains(second)).isTrue();
        queue.clear();
        assertThat(queue.size()).isZero();
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.peek()).isNull();
        assertThat(queue.contains(second)).isFalse();
    }

    @Test
    void shouldValidateCapacityElementsAndKeyUpdatesExactly() {
        assertThatThrownBy(() -> new IndexedPriorityQueue<>(0, ORDER))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("initialCapacity < 1");

        IndexedPriorityQueue<Item> queue = new IndexedPriorityQueue<>(ORDER);
        assertThatThrownBy(() -> queue.offer(null))
            .isInstanceOf(NullPointerException.class)
            .hasMessage("element is null");
        Item outside = new Item(1);
        assertThatThrownBy(() -> queue.changeKey(outside, item -> item.priority = 0))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Element not in queue");
        assertThatThrownBy(() -> queue.decreaseKey(outside, item -> item.priority = 0))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Element not in queue");
        assertThatThrownBy(() -> queue.increaseKey(outside, item -> item.priority = 0))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Element not in queue");
    }

    @Test
    void shouldUseNaturalOrderingWhenNoComparatorIsProvided() {
        IndexedPriorityQueue<Integer> queue = new IndexedPriorityQueue<>();
        queue.offer(3);
        queue.offer(-1);
        queue.offer(2);

        assertThat(queue.poll()).isEqualTo(-1);
        assertThat(queue.poll()).isEqualTo(2);
        assertThat(queue.poll()).isEqualTo(3);
    }

    private static final class Item {
        private int priority;

        private Item(int priority) {
            this.priority = priority;
        }
    }
}
