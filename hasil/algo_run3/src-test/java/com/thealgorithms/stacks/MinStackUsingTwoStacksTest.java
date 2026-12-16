package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import java.util.EmptyStackException;
import org.junit.jupiter.api.Test;

class MinStackUsingTwoStacksTest {
    @Test
    void tracksDuplicateMinimumsUntilTheirLastOccurrenceIsRemoved() {
        MinStackUsingTwoStacks stack = new MinStackUsingTwoStacks();
        stack.push(5);
        stack.push(2);
        stack.push(2);
        stack.push(7);
        assertThat(stack.top()).isEqualTo(7);
        assertThat(stack.getMin()).isEqualTo(2);
        stack.pop();
        stack.pop();
        assertThat(stack.getMin()).isEqualTo(2);
        stack.pop();
        assertThat(stack.getMin()).isEqualTo(5);
    }

    @Test
    void exposesEmptyStackExceptionsForQueriesAndPop() {
        MinStackUsingTwoStacks stack = new MinStackUsingTwoStacks();
        assertThatExceptionOfType(EmptyStackException.class).isThrownBy(stack::top);
        assertThatExceptionOfType(EmptyStackException.class).isThrownBy(stack::getMin);
        assertThatExceptionOfType(EmptyStackException.class).isThrownBy(stack::pop);
    }
}
