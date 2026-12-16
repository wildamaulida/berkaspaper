package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import java.util.EmptyStackException;
import org.junit.jupiter.api.Test;

class MinStackUsingSingleStackTest {
    @Test
    void maintainsTopAndMinimumAsValuesAreRemoved() {
        MinStackUsingSingleStack stack = new MinStackUsingSingleStack();
        stack.push(3);
        stack.push(1);
        stack.push(1);
        stack.push(5);
        assertThat(stack.top()).isEqualTo(5);
        assertThat(stack.getMin()).isEqualTo(1);
        stack.pop();
        stack.pop();
        assertThat(stack.top()).isEqualTo(1);
        assertThat(stack.getMin()).isEqualTo(1);
        stack.pop();
        assertThat(stack.getMin()).isEqualTo(3);
    }

    @Test
    void supportsExtremeValuesAndEmptyStackBehavior() {
        MinStackUsingSingleStack stack = new MinStackUsingSingleStack();
        stack.pop();
        assertThatExceptionOfType(EmptyStackException.class).isThrownBy(stack::top);
        assertThatExceptionOfType(EmptyStackException.class).isThrownBy(stack::getMin);
        stack.push(Integer.MAX_VALUE);
        stack.push(Integer.MIN_VALUE);
        assertThat(stack.getMin()).isEqualTo(Integer.MIN_VALUE);
    }
}
