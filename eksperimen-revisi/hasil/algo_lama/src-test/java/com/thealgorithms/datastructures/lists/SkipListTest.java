package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

final class SkipListTest {
    @Test
    void shouldAddGetContainRemoveAndMaintainSize() {
        SkipList<Integer> list = new SkipList<>(16, new FixedHeightStrategy());
        list.add(3);
        list.add(1);
        list.add(2);

        assertThat(list.size()).isEqualTo(3);
        assertThat(list.get(0)).isEqualTo(1);
        assertThat(list.get(1)).isEqualTo(2);
        assertThat(list.get(2)).isEqualTo(3);
        assertThat(list.contains(2)).isTrue();
        assertThat(list.contains(9)).isFalse();

        list.remove(2);
        assertThat(list.size()).isEqualTo(2);
        assertThat(list.contains(2)).isFalse();
        list.remove(99);
        assertThat(list.size()).isEqualTo(2);
        list.remove(0);
        list.remove(3);
        assertThat(list.size()).isEqualTo(1);
    }

    @Test
    void shouldRejectNullProbabilityAndOutOfRangeCapacity() {
        SkipList<Integer> list = new SkipList<>();
        assertThatThrownBy(() -> list.add(null)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> list.contains(null)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> list.remove(null)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> new SkipList.BernoulliHeightStrategy(0.0))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new SkipList.BernoulliHeightStrategy(1.0))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void shouldRenderEmptyAndLayeredLists() {
        SkipList<Integer> list = new SkipList<>(16, new FixedHeightStrategy());
        assertThat(list.toString()).contains("[ ]").contains("H");
        list.add(3);
        list.add(1);
        list.add(2);

        String rendered = list.toString();
        assertThat(rendered).contains("---").contains("  0   1   2");
    }

    @Test
    void shouldCoverValidBernoulliHeightStrategy() {
        SkipList.BernoulliHeightStrategy strategy = new SkipList.BernoulliHeightStrategy(0.5);
        assertThat(strategy.height(16)).isEqualTo(4);
        for (int attempt = 0; attempt < 1000; attempt++) {
            assertThat(strategy.nodeHeight(3)).isBetween(0, 2);
        }
    }

    private static final class FixedHeightStrategy implements SkipList.HeightStrategy {
        @Override
        public int height(int expectedSize) {
            return 2;
        }

        @Override
        public int nodeHeight(int heightCap) {
            return 1;
        }
    }
}
