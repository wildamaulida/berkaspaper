package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class MergeSortedArrayListTest {
    @Test
    void mergesSortedInputsAndPreservesThem() {
        List<Integer> left = new ArrayList<>(Arrays.asList(1, 3, 5));
        List<Integer> right = new ArrayList<>(Arrays.asList(1, 2, 6, 8));
        List<Integer> result = new ArrayList<>(List.of(-1));

        MergeSortedArrayList.merge(left, right, result);

        assertThat(result).containsExactly(-1, 1, 1, 2, 3, 5, 6, 8);
        assertThat(left).containsExactly(1, 3, 5);
        assertThat(right).containsExactly(1, 2, 6, 8);
    }

    @Test
    void mergesWhenEitherInputIsEmptyAndRejectsNullArguments() {
        List<Integer> result = new ArrayList<>();
        MergeSortedArrayList.merge(List.of(), List.of(2, 4), result);
        assertThat(result).containsExactly(2, 4);
        List<Integer> leftOnly = new ArrayList<>();
        MergeSortedArrayList.merge(List.of(1, 3), List.of(), leftOnly);
        assertThat(leftOnly).containsExactly(1, 3);
        List<Integer> empty = new ArrayList<>();
        MergeSortedArrayList.merge(List.of(), List.of(), empty);
        assertThat(empty).isEmpty();
        assertThatThrownBy(() -> MergeSortedArrayList.merge(null, List.of(), result))
            .isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> MergeSortedArrayList.merge(List.of(), null, result))
            .isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> MergeSortedArrayList.merge(List.of(), List.of(), null))
            .isInstanceOf(NullPointerException.class);
    }
}
