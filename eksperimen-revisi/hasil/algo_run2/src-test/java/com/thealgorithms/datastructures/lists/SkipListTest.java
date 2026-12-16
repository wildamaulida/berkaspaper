package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class SkipListTest {
    @Test
    void maintainsSortedIndexedContentsAndUpdatesAfterRemovalsWithDeterministicHeights() {
        SkipList<Integer> list = new SkipList<>(8, new FixedHeightStrategy());
        assertThat(list.size()).isZero();
        list.add(5);
        list.add(1);
        list.add(3);
        list.add(3);
        assertThat(list.size()).isEqualTo(4);
        assertThat(list.contains(1)).isTrue();
        assertThat(list.contains(4)).isFalse();
        assertThat(list.get(0)).isEqualTo(1);
        assertThat(list.get(1)).isEqualTo(3);
        assertThat(list.get(2)).isEqualTo(3);
        assertThat(list.get(3)).isEqualTo(5);
        assertThat(list.toString().replace("\r\n", "\n")).isEqualTo(
            "[ ] [ ] [ ] [ ] [ ] \n[ ] [ ] [ ] [ ] [ ] \n[ ] [ ] [ ] [ ] [ ] \n H   0   1   2   3\n");

        list.remove(3);
        assertThat(list.size()).isEqualTo(3);
        assertThat(list.get(0)).isEqualTo(1);
        assertThat(list.get(1)).isEqualTo(3);
        assertThat(list.get(2)).isEqualTo(5);
        list.remove(99);
        assertThat(list.size()).isEqualTo(3);
        list.remove(1);
        list.remove(3);
        list.remove(5);
        assertThat(list.size()).isZero();
        assertThat(list.contains(5)).isFalse();
    }

    @Test
    void rejectsNullElementsAndAllowsEmptyIndexedAccessToBeReported() {
        SkipList<Integer> list = new SkipList<>(2, new FixedHeightStrategy());
        assertThatNullPointerException().isThrownBy(() -> list.add(null));
        assertThatNullPointerException().isThrownBy(() -> list.contains(null));
        assertThatNullPointerException().isThrownBy(() -> list.remove(null));
    }

    @Test
    void bernoulliStrategyComputesCapacityAndRejectsInvalidProbabilities() {
        SkipList.BernoulliHeightStrategy strategy = new SkipList.BernoulliHeightStrategy(0.5);
        assertThat(strategy.height(16)).isEqualTo(4);
        assertThat(new SkipList.BernoulliHeightStrategy(0.25).height(16)).isEqualTo(2);
        assertThatThrownBy(() -> new SkipList.BernoulliHeightStrategy(0.0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new SkipList.BernoulliHeightStrategy(1.0)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @org.junit.jupiter.api.Tag("suspected-bug")
    void lookupOutsideTheIndexedRangeShouldBeRejected() {
        SkipList<Integer> list = new SkipList<>(4, new FixedHeightStrategy());
        list.add(5);
        assertThatThrownBy(() -> list.get(1)).isInstanceOf(IndexOutOfBoundsException.class);
    }

    private static final class FixedHeightStrategy implements SkipList.HeightStrategy {
        @Override
        public int height(int expectedSize) {
            return 2;
        }

        @Override
        public int nodeHeight(int heightCap) {
            return heightCap;
        }
    }
}
