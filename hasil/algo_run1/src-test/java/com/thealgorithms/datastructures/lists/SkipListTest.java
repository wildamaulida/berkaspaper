package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.lang.reflect.Field;
import java.util.Random;
import org.junit.jupiter.api.Test;

class SkipListTest {
    @Test
    void addsSearchesIndexesAndRemovesWithDeterministicNodeHeights() {
        SkipList<Integer> list = new SkipList<>(8, new FixedHeightStrategy());
        list.add(5);
        list.add(1);
        list.add(3);
        list.add(3);

        assertThat(list.size()).isEqualTo(4);
        assertThat(list.contains(1)).isTrue();
        assertThat(list.contains(2)).isFalse();
        assertThat(list.get(0)).isEqualTo(1);
        assertThat(list.get(2)).isEqualTo(3);
        assertThat(list.get(3)).isEqualTo(5);
        assertThat(list.toString()).contains("[ ]");

        list.remove(3);
        assertThat(list.size()).isEqualTo(3);
        assertThat(list.contains(3)).isTrue();
        assertThat(list.get(0)).isEqualTo(1);
        assertThat(list.get(1)).isEqualTo(3);
        assertThat(list.get(2)).isEqualTo(5);
        list.remove(3);
        list.remove(99);
        assertThat(list.size()).isEqualTo(2);
        assertThat(list.contains(3)).isFalse();
        assertThat(list.get(0)).isEqualTo(1);
        assertThat(list.get(1)).isEqualTo(5);
    }

    @Test
    void toStringShowsDeterministicLayerOrder() {
        SkipList<Integer> list = new SkipList<>(8, new SequenceHeightStrategy(0, 2, 1));
        list.add(2);
        list.add(1);
        list.add(3);

        assertThat(list.toString()).isEqualTo(
            "[ ] [ ] --- --- \n[ ] [ ] --- [ ] \n[ ] [ ] [ ] [ ] " + System.lineSeparator()
                + " H   0   1   2" + System.lineSeparator()
        );
        assertThat(list.contains(2)).isTrue();
        list.remove(2);
        assertThat(list.size()).isEqualTo(2);
        assertThat(list.get(0)).isEqualTo(1);
        assertThat(list.get(1)).isEqualTo(3);
    }

    @Test
    void supportsSingleElementWhenMaximumHeightIsZero() {
        SkipList<Integer> list = new SkipList<>(1, new FixedHeightStrategy(0));
        list.add(5);

        assertThat(list.size()).isEqualTo(1);
        assertThat(list.contains(5)).isTrue();
        assertThat(list.get(0)).isEqualTo(5);

        list.remove(5);

        assertThat(list.size()).isZero();
        assertThat(list.contains(5)).isFalse();
    }

    @Test
    void rejectsNullValuesAndInvalidProbabilities() {
        SkipList<Integer> list = new SkipList<>(4, new FixedHeightStrategy());
        assertThatThrownBy(() -> list.add(null)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> list.contains(null)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> list.remove(null)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> new SkipList.BernoulliHeightStrategy(0))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new SkipList.BernoulliHeightStrategy(1))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void defaultStrategyComputesMaximumHeightForExpectedSize() {
        SkipList.BernoulliHeightStrategy strategy = new SkipList.BernoulliHeightStrategy();
        assertThat(strategy.height(1)).isZero();
        assertThat(strategy.height(100)).isEqualTo(7);
        SkipList<Integer> defaultList = new SkipList<>();
        assertThat(defaultList.size()).isZero();
        assertThat(defaultList.contains(1)).isFalse();
    }

    @Test
    void bernoulliStrategyRespectsSeededHeightBoundaries() throws ReflectiveOperationException {
        SkipList.BernoulliHeightStrategy strategy = new SkipList.BernoulliHeightStrategy();
        Random random = bernoulliRandom(strategy);

        random.setSeed(2L);
        assertThat(strategy.nodeHeight(0)).isZero();
        random.setSeed(0L);
        assertThat(strategy.nodeHeight(0)).isZero();
        random.setSeed(0L);
        assertThat(strategy.nodeHeight(2)).isEqualTo(1);
        random.setSeed(63L);
        assertThat(strategy.nodeHeight(2)).isZero();
        random.setSeed(0L);
        assertThat(strategy.nodeHeight(1)).isZero();
        random.setSeed(1L);
        assertThat(strategy.nodeHeight(2)).isEqualTo(1);
    }

    private static Random bernoulliRandom(SkipList.BernoulliHeightStrategy strategy)
        throws ReflectiveOperationException {
        Field randomField = strategy.getClass().getDeclaredField("RANDOM");
        randomField.setAccessible(true);
        return Random.class.cast(randomField.get(null));
    }

    private static final class FixedHeightStrategy implements SkipList.HeightStrategy {
        private final int fixedHeight;

        private FixedHeightStrategy() {
            this(2);
        }

        private FixedHeightStrategy(int fixedHeight) {
            this.fixedHeight = fixedHeight;
        }

        @Override
        public int height(int expectedSize) {
            return fixedHeight;
        }

        @Override
        public int nodeHeight(int heightCap) {
            return heightCap;
        }
    }

    private static final class SequenceHeightStrategy implements SkipList.HeightStrategy {
        private final int[] nodeHeights;
        private int nextHeight;

        private SequenceHeightStrategy(int... nodeHeights) {
            this.nodeHeights = nodeHeights;
        }

        @Override
        public int height(int expectedSize) {
            return 2;
        }

        @Override
        public int nodeHeight(int heightCap) {
            return nodeHeights[nextHeight++];
        }
    }
}
