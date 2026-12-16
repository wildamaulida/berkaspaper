package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

class StackUsingTwoQueuesTest {
    @Test
    void maintainsLifoOrderAndReportsSize() {
        StackUsingTwoQueues stack = new StackUsingTwoQueues();
        assertThat(stack.isEmpty()).isTrue();
        assertThat(stack.peek()).isNull();
        stack.push(1);
        stack.push(2);
        assertThat(stack.size()).isEqualTo(2);
        assertThat(stack.peek()).isEqualTo(2);
        assertThat(stack.pop()).isEqualTo(2);
        assertThat(stack.pop()).isEqualTo(1);
        assertThat(stack.isEmpty()).isTrue();
        assertThat(stack.size()).isZero();
    }

    @Test
    void rejectsPopOnEmptyStack() {
        assertThatExceptionOfType(NoSuchElementException.class).isThrownBy(new StackUsingTwoQueues()::pop);
    }
}
