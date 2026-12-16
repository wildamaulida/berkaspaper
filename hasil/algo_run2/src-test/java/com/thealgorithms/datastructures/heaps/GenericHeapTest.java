package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class GenericHeapTest {

    @Test
    void extractsDuplicatesInDescendingOrderAndTracksEmptyState() {
        GenericHeap<Integer> heap = new GenericHeap<>();
        assertThat(heap.isEmpty()).isTrue();
        assertThat(heap.size()).isZero();
        assertThatThrownBy(heap::get).isInstanceOf(IllegalStateException.class);
        assertThatThrownBy(heap::remove).isInstanceOf(IllegalStateException.class);

        List<Integer> expected = new ArrayList<>();
        for (int value : List.of(4, 9, 1, 9, -2, 5, 5)) {
            heap.add(value);
            expected.add(value);
            expected.sort(Collections.reverseOrder());
            assertThat(heap.get()).isEqualTo(expected.get(0));
            assertThat(heap.size()).isEqualTo(expected.size());
        }
        int remaining = expected.size();
        for (int value : expected) {
            assertThat(heap.remove()).isEqualTo(value);
            assertThat(heap.size()).isEqualTo(--remaining);
        }
        assertThat(heap.isEmpty()).isTrue();
    }

    @Test
    void updatesPriorityForAStableItemAndRejectsInvalidItems() {
        GenericHeap<PriorityItem> heap = new GenericHeap<>();
        PriorityItem first = new PriorityItem("first", 3);
        PriorityItem second = new PriorityItem("second", 7);
        PriorityItem third = new PriorityItem("third", 5);
        heap.add(first);
        heap.add(second);
        heap.add(third);

        first.priority = 10;
        heap.updatePriority(first);
        assertThat(heap.get()).isSameAs(first);
        assertThat(heap.remove()).isSameAs(first);
        assertThat(heap.get()).isSameAs(second);
        assertThatThrownBy(() -> heap.updatePriority(first)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> heap.add(null)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @Tag("suspected-bug")
    void updatePriorityMovesADecreasedRootDown() {
        GenericHeap<PriorityItem> heap = new GenericHeap<>();
        PriorityItem root = new PriorityItem("root", 10);
        PriorityItem child = new PriorityItem("child", 5);
        heap.add(root);
        heap.add(child);

        root.priority = 1;
        heap.updatePriority(root);

        assertThat(heap.get()).isSameAs(child);
    }

    private static final class PriorityItem implements Comparable<PriorityItem> {
        private final String id;
        private int priority;

        private PriorityItem(String id, int priority) {
            this.id = id;
            this.priority = priority;
        }

        @Override
        public int compareTo(PriorityItem other) {
            return Integer.compare(priority, other.priority);
        }

        @Override
        public boolean equals(Object other) {
            return other instanceof PriorityItem item && id.equals(item.id);
        }

        @Override
        public int hashCode() {
            return id.hashCode();
        }
    }
}
