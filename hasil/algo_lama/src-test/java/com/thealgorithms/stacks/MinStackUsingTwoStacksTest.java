package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.EmptyStackException;
import org.junit.jupiter.api.Test;

class MinStackUsingTwoStacksTest {
    @Test
    void tracksDuplicateMinimumAndRestoresPreviousMinimum() {
        MinStackUsingTwoStacks stack = new MinStackUsingTwoStacks();
        stack.push(4);
        stack.push(-3);
        stack.push(-3);
        stack.push(2);
        assertThat(stack.top()).isEqualTo(2);
        assertThat(stack.getMin()).isEqualTo(-3);
        stack.pop();
        stack.pop();
        assertThat(stack.getMin()).isEqualTo(-3);
        stack.pop();
        assertThat(stack.getMin()).isEqualTo(4);
    }

    @Test
    void emptyOperationsThrowStackExceptions() {
        MinStackUsingTwoStacks stack = new MinStackUsingTwoStacks();
        assertThatThrownBy(stack::pop).isInstanceOf(EmptyStackException.class);
        assertThatThrownBy(stack::top).isInstanceOf(EmptyStackException.class);
        assertThatThrownBy(stack::getMin).isInstanceOf(EmptyStackException.class);
    }
}
