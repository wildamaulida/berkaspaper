package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Stack;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class SortStackTest {
    @Test
    void sortsAscendingWithLargestAtTopForUnsortedAndBoundaryStacks() {
        Stack<Integer> stack = new Stack<>();
        for (int value : new int[] {3, -1, 4, 4, 0}) {
            stack.push(value);
        }
        SortStack.sortStack(stack);
        assertThat(stack).containsExactly(-1, 0, 3, 4, 4);
        assertThat(stack.peek()).isEqualTo(4);

        Stack<Integer> empty = new Stack<>();
        SortStack.sortStack(empty);
        assertThat(empty).isEmpty();
        Stack<Integer> singleton = new Stack<>();
        singleton.push(-9);
        SortStack.sortStack(singleton);
        assertThat(singleton).containsExactly(-9);
    }

    @Test
    @Tag("suspected-bug")
    void rejectsNullElementsWithDocumentedException() {
        Stack<Integer> stack = new Stack<>();
        stack.push(null);
        assertThatThrownBy(() -> SortStack.sortStack(stack)).isInstanceOf(IllegalArgumentException.class);
    }
}
