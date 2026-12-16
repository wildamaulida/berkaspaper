package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class SkipListTest {
    @Test
    void insertsSearchesGetsAndRemovesValuesInSortedOrder() {
        SkipList<Integer> list = new SkipList<>(16, new FixedHeightStrategy(2, 1));
        list.add(5);
        list.add(1);
        list.add(3);
        list.add(3);
        assertThat(list.size()).isEqualTo(4);
        assertThat(list.contains(1)).isTrue();
        assertThat(list.contains(3)).isTrue();
        assertThat(list.contains(4)).isFalse();
        assertThat(list.get(0)).isEqualTo(1);
        assertThat(list.get(1)).isEqualTo(3);
        assertThat(list.get(2)).isEqualTo(3);
        assertThat(list.get(3)).isEqualTo(5);
        assertThat(list.toString()).contains("[ ]").contains(" H ");

        list.remove(3);
        assertThat(list.size()).isEqualTo(3);
        assertThat(list.contains(3)).isTrue();
        assertThat(list.get(1)).isEqualTo(3);
        list.remove(99);
        assertThat(list.size()).isEqualTo(3);
        list.remove(1);
        list.remove(3);
        list.remove(5);
        assertThat(list.size()).isZero();
        assertThat(list.contains(1)).isFalse();
    }

    @Test
    void rejectsNullKeysAndValidatesBernoulliStrategyParameters() {
        SkipList<Integer> list = new SkipList<>(8, new FixedHeightStrategy(1, 0));
        assertThatThrownBy(() -> list.add(null)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> list.contains(null)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> list.remove(null)).isInstanceOf(NullPointerException.class);

        assertThatThrownBy(() -> new SkipList.BernoulliHeightStrategy(0.0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new SkipList.BernoulliHeightStrategy(1.0)).isInstanceOf(IllegalArgumentException.class);
        SkipList.BernoulliHeightStrategy half = new SkipList.BernoulliHeightStrategy();
        SkipList.BernoulliHeightStrategy quarter = new SkipList.BernoulliHeightStrategy(0.25);
        assertThat(half.height(16)).isEqualTo(4);
        assertThat(quarter.height(64)).isEqualTo(3);
        assertThat(quarter.nodeHeight(0)).isZero();
    }

    @Test
    @Tag("suspected-bug")
    void getRejectsAnIndexPastTheLastElement() {
        SkipList<Integer> list = new SkipList<>(4, new FixedHeightStrategy(1, 0));
        list.add(10);
        assertThatThrownBy(() -> list.get(1)).isInstanceOf(IndexOutOfBoundsException.class);
    }

    private static final class FixedHeightStrategy implements SkipList.HeightStrategy {
        private final int maxHeight;
        private final int nodeHeight;

        private FixedHeightStrategy(int maxHeight, int nodeHeight) {
            this.maxHeight = maxHeight;
            this.nodeHeight = nodeHeight;
        }

        @Override
        public int height(int expectedSize) {
            return maxHeight;
        }

        @Override
        public int nodeHeight(int heightCap) {
            return nodeHeight;
        }
    }
}
