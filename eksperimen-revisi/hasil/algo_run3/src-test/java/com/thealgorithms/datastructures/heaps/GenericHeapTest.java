package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class GenericHeapTest {
    @Test
    void addsPeeksAndRemovesInDescendingPriorityOrder() {
        GenericHeap<Integer> heap = new GenericHeap<>();
        assertThat(heap.isEmpty()).isTrue();
        assertThat(heap.size()).isZero();
        assertThatThrownBy(heap::get).isInstanceOf(IllegalStateException.class);
        assertThatThrownBy(heap::remove).isInstanceOf(IllegalStateException.class);

        int max = Integer.MIN_VALUE;
        int expectedSize = 0;
        for (int value : new int[] {3, 9, 1, 7, 9, -2}) {
            heap.add(value);
            expectedSize++;
            max = Math.max(max, value);
            assertThat(heap.size()).isEqualTo(expectedSize);
            assertThat(heap.get()).isEqualTo(max);
        }
        assertThat(heap.size()).isEqualTo(6);
        assertThat(heap.remove()).isEqualTo(9);
        assertThat(heap.size()).isEqualTo(5);
        assertThat(heap.remove()).isEqualTo(9);
        assertThat(heap.size()).isEqualTo(4);
        assertThat(heap.remove()).isEqualTo(7);
        assertThat(heap.size()).isEqualTo(3);
        assertThat(heap.remove()).isEqualTo(3);
        assertThat(heap.size()).isEqualTo(2);
        assertThat(heap.remove()).isEqualTo(1);
        assertThat(heap.size()).isEqualTo(1);
        assertThat(heap.remove()).isEqualTo(-2);
        assertThat(heap.size()).isZero();
        assertThat(heap.isEmpty()).isTrue();
        assertThat(heap.size()).isZero();
    }

    @Test
    void updatesAnExistingPriorityAndRejectsMissingOrNullItems() {
        GenericHeap<MutablePriority> heap = new GenericHeap<>();
        MutablePriority low = new MutablePriority("low", 1);
        MutablePriority high = new MutablePriority("high", 5);
        heap.add(low);
        heap.add(high);
        low.priority = 10;

        heap.updatePriority(low);

        assertThat(heap.get()).isSameAs(low);
        assertThat(heap.size()).isEqualTo(2);
        assertThatThrownBy(() -> heap.updatePriority(new MutablePriority("missing", 2))).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> heap.add(null)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @Tag("suspected-bug")
    void updatePriorityMovesAnItemDownWhenItsPriorityWasReduced() {
        GenericHeap<MutablePriority> heap = new GenericHeap<>();
        MutablePriority root = new MutablePriority("root", 10);
        MutablePriority child = new MutablePriority("child", 8);
        MutablePriority leaf = new MutablePriority("leaf", 6);
        heap.add(root);
        heap.add(child);
        heap.add(leaf);
        root.priority = 1;

        heap.updatePriority(root);

        assertThat(heap.get()).isSameAs(child);
        assertThat(heap.size()).isEqualTo(3);
    }

    private static final class MutablePriority implements Comparable<MutablePriority> {
        private final String id;
        private int priority;

        private MutablePriority(String id, int priority) {
            this.id = id;
            this.priority = priority;
        }

        @Override
        public int compareTo(MutablePriority other) {
            return Integer.compare(priority, other.priority);
        }

        @Override
        public String toString() {
            return id + ":" + priority;
        }
    }
}
