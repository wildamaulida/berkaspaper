package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import java.util.EmptyStackException;
import org.junit.jupiter.api.Test;

class MinStackUsingSingleStackTest {
    @Test
    void tracksTopAndMinimumAsValuesArePushedAndPopped() {
        MinStackUsingSingleStack stack = new MinStackUsingSingleStack();
        stack.push(4);
        stack.push(2);
        stack.push(3);

        assertThat(stack.top()).isEqualTo(3);
        assertThat(stack.getMin()).isEqualTo(2);
        stack.pop();
        assertThat(stack.top()).isEqualTo(2);
        assertThat(stack.getMin()).isEqualTo(2);
    }

    @Test
    void rejectsTopAndMinimumQueriesOnEmptyStack() {
        MinStackUsingSingleStack stack = new MinStackUsingSingleStack();
        assertThatExceptionOfType(EmptyStackException.class).isThrownBy(stack::top);
        assertThatExceptionOfType(EmptyStackException.class).isThrownBy(stack::getMin);
        stack.pop();
        assertThatExceptionOfType(EmptyStackException.class).isThrownBy(stack::top);
    }
}
