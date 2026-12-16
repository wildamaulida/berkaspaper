package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import org.junit.jupiter.api.Test;

final class MergeSortedArrayListTest {
    @Test
    void shouldMergeSortedListsWithoutModifyingInputs() {
        List<Integer> first = Arrays.asList(1, 3, 5);
        List<Integer> second = Arrays.asList(2, 4, 6, 8);
        Collection<Integer> result = new ArrayList<>();

        MergeSortedArrayList.merge(first, second, result);

        assertThat(result).containsExactly(1, 2, 3, 4, 5, 6, 8);
        assertThat(first).containsExactly(1, 3, 5);
        assertThat(second).containsExactly(2, 4, 6, 8);
    }

    @Test
    void shouldHandleEmptyAndDuplicateValues() {
        Collection<Integer> result = new ArrayList<>();
        MergeSortedArrayList.merge(List.of(), List.of(2, 2), result);
        assertThat(result).containsExactly(2, 2);

        result.clear();
        MergeSortedArrayList.merge(List.of(-2, 0), List.of(-2, 1), result);
        assertThat(result).containsExactly(-2, -2, 0, 1);
    }

    @Test
    void shouldRejectNullArguments() {
        assertThatThrownBy(() -> MergeSortedArrayList.merge(null, List.of(), new ArrayList<Integer>()))
            .isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> MergeSortedArrayList.merge(List.of(), null, new ArrayList<Integer>()))
            .isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> MergeSortedArrayList.merge(List.of(), List.of(), null))
            .isInstanceOf(NullPointerException.class);
    }

    @Test
    void shouldAppendRemainingElementsFromEitherInput() {
        Collection<Integer> result = new ArrayList<>();

        MergeSortedArrayList.merge(List.of(1), List.of(2, 3, 4), result);

        assertThat(result).containsExactly(1, 2, 3, 4);
        result.clear();
        MergeSortedArrayList.merge(List.of(2, 3, 4), List.of(1), result);
        assertThat(result).containsExactly(1, 2, 3, 4);
    }
}
