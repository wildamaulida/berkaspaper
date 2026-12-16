package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Stack;
import org.junit.jupiter.api.Test;

class SortStackTest {
    @Test
    void sortsInAscendingOrderWithLargestElementOnTop() {
        Stack<Integer> stack = new Stack<>();
        stack.push(3);
        stack.push(1);
        stack.push(2);
        stack.push(2);
        SortStack.sortStack(stack);
        assertThat(stack).containsExactly(1, 2, 2, 3);
        assertThat(stack.peek()).isEqualTo(3);
    }

    @Test
    void leavesEmptyAndSingleElementStacksUnchanged() {
        Stack<Integer> empty = new Stack<>();
        SortStack.sortStack(empty);
        assertThat(empty).isEmpty();

        Stack<Integer> single = new Stack<>();
        single.push(4);
        SortStack.sortStack(single);
        assertThat(single).containsExactly(4);
    }
}
