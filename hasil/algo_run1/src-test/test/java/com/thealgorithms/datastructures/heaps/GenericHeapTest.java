package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatIllegalStateException;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class GenericHeapTest {
    @Test
    void addsAndRemovesMaximumsAndReportsState() {
        GenericHeap<Integer> heap = new GenericHeap<>();
        assertThat(heap.isEmpty()).isTrue();
        assertThatIllegalStateException().isThrownBy(heap::get).withMessage("Heap is empty");
        assertThatIllegalStateException().isThrownBy(heap::remove).withMessage("Heap is empty");
        heap.add(3);
        heap.add(1);
        heap.add(8);
        heap.add(8);
        assertThat(heap.size()).isEqualTo(4);
        assertThat(heap.get()).isEqualTo(8);
        assertThat(heap.remove()).isEqualTo(8);
        assertThat(heap.remove()).isEqualTo(8);
        assertThat(heap.remove()).isEqualTo(3);
        assertThat(heap.remove()).isEqualTo(1);
        assertThat(heap.isEmpty()).isTrue();
    }

    @Test
    void rejectsNullAndUnknownItemsWhenUpdatingPriority() {
        GenericHeap<Integer> heap = new GenericHeap<>();
        assertThatIllegalArgumentException().isThrownBy(() -> heap.add(null));
        assertThatIllegalArgumentException().isThrownBy(() -> heap.updatePriority(1));
        heap.add(2);
        assertThatIllegalArgumentException().isThrownBy(() -> heap.updatePriority(9));
    }

    @Test
    @Tag("suspected-bug")
    void updatePriorityShouldRestoreHeapAfterAnItemsPriorityDecreases() {
        GenericHeap<MutablePriority> heap = new GenericHeap<>();
        MutablePriority top = new MutablePriority("top", 10);
        MutablePriority next = new MutablePriority("next", 8);
        MutablePriority last = new MutablePriority("last", 9);
        heap.add(top);
        heap.add(next);
        heap.add(last);

        top.priority = 1;
        heap.updatePriority(top);

        assertThat(heap.get()).isSameAs(last);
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
        public boolean equals(Object other) {
            return other instanceof MutablePriority item && id.equals(item.id);
        }

        @Override
        public int hashCode() {
            return id.hashCode();
        }
    }
}
