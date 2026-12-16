package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class MergeSortedArrayListTest {
    @Test
    void mergesSortedInputsAndAppendsToExistingOutput() {
        List<Integer> first = new ArrayList<>(List.of(1, 4, 4));
        List<Integer> second = List.of(2, 3, 7);
        List<Integer> output = new ArrayList<>(List.of(-1));

        MergeSortedArrayList.merge(first, second, output);

        assertThat(output).containsExactly(-1, 1, 2, 3, 4, 4, 7);
        assertThat(first).containsExactly(1, 4, 4);
        assertThat(second).containsExactly(2, 3, 7);
    }

    @Test
    void handlesEitherEmptyInputAndRejectsNullArguments() {
        List<Integer> output = new ArrayList<>();
        MergeSortedArrayList.merge(List.of(), List.of(1, 2), output);
        assertThat(output).containsExactly(1, 2);
        output.clear();
        MergeSortedArrayList.merge(List.of(3), List.of(), output);
        assertThat(output).containsExactly(3);

        assertThatThrownBy(() -> MergeSortedArrayList.merge(null, List.of(), output)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> MergeSortedArrayList.merge(List.of(), null, output)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> MergeSortedArrayList.merge(List.of(), List.of(), null)).isInstanceOf(NullPointerException.class);
    }
}
