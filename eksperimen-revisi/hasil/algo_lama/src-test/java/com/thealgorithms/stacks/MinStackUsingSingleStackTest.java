package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.EmptyStackException;
import org.junit.jupiter.api.Test;

class MinStackUsingSingleStackTest {
    @Test
    void tracksTopAndMinimumThroughNegativeValuesAndPops() {
        MinStackUsingSingleStack stack = new MinStackUsingSingleStack();
        stack.push(3);
        stack.push(-2);
        stack.push(-2);
        stack.push(8);
        assertThat(stack.top()).isEqualTo(8);
        assertThat(stack.getMin()).isEqualTo(-2);
        stack.pop();
        stack.pop();
        assertThat(stack.getMin()).isEqualTo(-2);
        assertThat(stack.top()).isEqualTo(-2);
        stack.pop();
        assertThat(stack.getMin()).isEqualTo(3);
    }

    @Test
    void emptyPopIsNoOpButTopAndMinimumThrow() {
        MinStackUsingSingleStack stack = new MinStackUsingSingleStack();
        stack.pop();
        assertThatThrownBy(stack::top).isInstanceOf(EmptyStackException.class);
        assertThatThrownBy(stack::getMin).isInstanceOf(EmptyStackException.class);
    }
}
