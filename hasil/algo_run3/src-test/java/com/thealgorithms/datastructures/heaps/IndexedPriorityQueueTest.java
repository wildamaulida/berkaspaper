package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Comparator;
import org.junit.jupiter.api.Test;

class IndexedPriorityQueueTest {
    @Test
    void offersPollsRemovesAndGrowsWhileTrackingIdentity() {
        IndexedPriorityQueue<Integer> queue = new IndexedPriorityQueue<>(1, null);
        Integer first = Integer.valueOf(300);
        Integer equalButDistinct = Integer.valueOf(300);
        assertThat(queue.peek()).isNull();
        assertThat(queue.poll()).isNull();
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.offer(8)).isTrue();
        assertThat(queue.size()).isEqualTo(1);
        queue.offer(3);
        assertThat(queue.size()).isEqualTo(2);
        queue.offer(5);
        assertThat(queue.size()).isEqualTo(3);
        queue.offer(first);
        assertThat(queue.size()).isEqualTo(4);
        queue.offer(equalButDistinct);
        assertThat(queue.size()).isEqualTo(5);
        assertThat(queue.peek()).isEqualTo(3);
        assertThat(queue.contains(first)).isTrue();
        assertThat(queue.contains(equalButDistinct)).isTrue();
        assertThat(queue.remove(Integer.valueOf(301))).isFalse();
        assertThat(queue.remove(first)).isTrue();
        assertThat(queue.contains(first)).isFalse();
        assertThat(queue.size()).isEqualTo(4);
        assertThat(queue.poll()).isEqualTo(3);
        assertThat(queue.size()).isEqualTo(3);
        assertThat(queue.poll()).isEqualTo(5);
        assertThat(queue.size()).isEqualTo(2);
        assertThat(queue.poll()).isEqualTo(8);
        assertThat(queue.size()).isEqualTo(1);
        assertThat(queue.poll()).isSameAs(equalButDistinct);
        assertThat(queue.size()).isZero();
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.remove(equalButDistinct)).isFalse();
    }

    @Test
    void clearsAndValidatesCapacityAndElements() {
        assertThatThrownBy(() -> new IndexedPriorityQueue<>(0, null)).isInstanceOf(IllegalArgumentException.class);
        IndexedPriorityQueue<Integer> queue = new IndexedPriorityQueue<>();
        assertThatThrownBy(() -> queue.offer(null)).isInstanceOf(NullPointerException.class);
        queue.offer(4);
        queue.offer(2);
        queue.clear();
        assertThat(queue.size()).isZero();
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.peek()).isNull();
        assertThat(queue.poll()).isNull();
        assertThat(queue.contains(4)).isFalse();
    }

    @Test
    void changesKeysInBothDirectionsAndRejectsUntrackedElements() {
        IndexedPriorityQueue<MutableKey> queue = new IndexedPriorityQueue<>(Comparator.comparingInt(entry -> entry.key));
        MutableKey middle = new MutableKey(5);
        MutableKey low = new MutableKey(2);
        MutableKey high = new MutableKey(9);
        queue.offer(middle);
        queue.offer(low);
        queue.offer(high);
        assertThat(queue.peek()).isSameAs(low);

        queue.decreaseKey(high, entry -> entry.key = 1);
        assertThat(queue.peek()).isSameAs(high);
        queue.increaseKey(high, entry -> entry.key = 7);
        assertThat(queue.peek()).isSameAs(low);
        queue.changeKey(middle, entry -> entry.key = 0);
        assertThat(queue.peek()).isSameAs(middle);
        queue.changeKey(middle, entry -> entry.key = 8);
        assertThat(queue.peek()).isSameAs(low);
        assertThat(queue.poll()).isSameAs(low);
        assertThat(queue.poll()).isSameAs(high);
        assertThat(queue.poll()).isSameAs(middle);

        MutableKey absent = new MutableKey(4);
        assertThatThrownBy(() -> queue.changeKey(absent, entry -> entry.key = 1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> queue.decreaseKey(absent, entry -> entry.key = 1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> queue.increaseKey(absent, entry -> entry.key = 1)).isInstanceOf(IllegalArgumentException.class);
    }

    private static final class MutableKey {
        private int key;

        private MutableKey(int key) {
            this.key = key;
        }
    }
}
