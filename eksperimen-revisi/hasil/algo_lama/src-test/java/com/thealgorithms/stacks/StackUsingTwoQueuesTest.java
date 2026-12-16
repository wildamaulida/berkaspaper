package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayDeque;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

class StackUsingTwoQueuesTest {
    @Test
    void matchesDequeModelAcrossPushPeekAndPopOperations() {
        StackUsingTwoQueues stack = new StackUsingTwoQueues();
        ArrayDeque<Integer> reference = new ArrayDeque<>();
        for (int value : new int[] {-2, 0, 7, -5}) {
            stack.push(value);
            reference.push(value);
            assertThat(stack.peek()).isEqualTo(value);
            assertThat(stack.size()).isEqualTo(reference.size());
        }
        while (!reference.isEmpty()) {
            int expected = reference.pop();
            assertThat(stack.pop()).isEqualTo(expected);
        }
        assertThat(stack.isEmpty()).isTrue();
        assertThat(stack.peek()).isNull();
        assertThat(stack.size()).isZero();
    }

    @Test
    void emptyPopThrowsAndPeekReturnsNull() {
        StackUsingTwoQueues stack = new StackUsingTwoQueues();
        assertThat(stack.peek()).isNull();
        assertThatThrownBy(stack::pop).isInstanceOf(NoSuchElementException.class).hasMessage("Stack is empty");
    }
}
