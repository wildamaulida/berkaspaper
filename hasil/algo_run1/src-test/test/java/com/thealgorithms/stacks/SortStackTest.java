package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.Stack;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class SortStackTest {
    @Test
    void sortsStackAscendingWithLargestElementOnTop() {
        Stack<Integer> stack = new Stack<>();
        stack.push(3);
        stack.push(1);
        stack.push(4);
        stack.push(2);

        SortStack.sortStack(stack);

        assertThat(stack).containsExactly(1, 2, 3, 4);
        assertThat(stack.peek()).isEqualTo(4);
    }

    @Test
    void handlesEmptyAndAlreadySortedStacks() {
        Stack<Integer> empty = new Stack<>();
        SortStack.sortStack(empty);
        assertThat(empty).isEmpty();

        Stack<Integer> sorted = new Stack<>();
        sorted.push(-1);
        sorted.push(0);
        sorted.push(2);
        SortStack.sortStack(sorted);
        assertThat(sorted).containsExactly(-1, 0, 2);
    }

    @Test
    @Tag("suspected-bug")
    void rejectsNullElementsWithDocumentedException() {
        Stack<Integer> stack = new Stack<>();
        stack.push(null);

        assertThatIllegalArgumentException().isThrownBy(() -> SortStack.sortStack(stack));
    }
}
