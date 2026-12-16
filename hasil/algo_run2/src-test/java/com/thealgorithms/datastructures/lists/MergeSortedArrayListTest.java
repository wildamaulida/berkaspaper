package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class MergeSortedArrayListTest {
    @Test
    void mergesSortedInputsAndPreservesThemWhileAppendingToExistingOutput() {
        List<Integer> left = List.of(1, 3, 3, 9);
        List<Integer> right = List.of(2, 3, 8);
        List<Integer> merged = new ArrayList<>(List.of(-1));

        MergeSortedArrayList.merge(left, right, merged);

        assertThat(merged).containsExactly(-1, 1, 2, 3, 3, 3, 8, 9);
        assertThat(left).containsExactly(1, 3, 3, 9);
        assertThat(right).containsExactly(2, 3, 8);
    }

    @Test
    void mergesWhenEitherInputIsEmptyAndRejectsNullArguments() {
        List<Integer> result = new ArrayList<>();
        MergeSortedArrayList.merge(List.of(), List.of(4, 5), result);
        assertThat(result).containsExactly(4, 5);
        assertThatNullPointerException().isThrownBy(() -> MergeSortedArrayList.merge(null, List.of(), result));
        assertThatNullPointerException().isThrownBy(() -> MergeSortedArrayList.merge(List.of(), null, result));
        assertThatNullPointerException().isThrownBy(() -> MergeSortedArrayList.merge(List.of(), List.of(), null));
    }
}
