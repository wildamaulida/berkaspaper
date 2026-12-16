package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;

import org.junit.jupiter.api.Test;

class CountingInversionsBehaviorTest {

    @Test
    void countsEmptySingletonSortedAndDuplicateInputs() {
        assertThat(CountingInversions.countInversions(new int[0])).isZero();
        assertThat(CountingInversions.countInversions(new int[] {9})).isZero();

        int[] sorted = {-2, 0, 0, 7};
        assertThat(CountingInversions.countInversions(sorted)).isZero();
        assertThat(sorted).containsExactly(-2, 0, 0, 7);

        int[] duplicates = {2, 1, 1};
        assertThat(CountingInversions.countInversions(duplicates)).isEqualTo(2);
        assertThat(duplicates).containsExactly(1, 1, 2);
    }

    @Test
    void countsCrossInversionsAndSortsTheInput() {
        int[] values = {2, 4, 1, 3, 5};
        assertThat(CountingInversions.countInversions(values)).isEqualTo(3);
        assertThat(values).containsExactly(1, 2, 3, 4, 5);

        assertThat(CountingInversions.countInversions(new int[] {5, 4, 3, 2, 1})).isEqualTo(10);
    }

    @Test
    void reportsNullInputAsInvalid() {
        assertThatNullPointerException().isThrownBy(() -> CountingInversions.countInversions(null));
    }

    @Test
    void inversionCountUsesJavaIntOverflowForLargeReverseOrder() {
        int size = 65_536;
        int[] descending = new int[size];
        for (int i = 0; i < size; i++) {
            descending[i] = size - i;
        }

        assertThat(CountingInversions.countInversions(descending)).isEqualTo((int) ((long) size * (size - 1) / 2));
        assertThat(descending[0]).isEqualTo(1);
        assertThat(descending[size - 1]).isEqualTo(size);
    }
}
