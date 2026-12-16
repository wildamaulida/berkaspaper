package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

class GreatestElementConstantTimeTest {
    @Test
    void tracksMaximumWhilePushingAndPoppingDuplicates() {
        GreatestElementConstantTime stack = new GreatestElementConstantTime();
        assertThat(stack.getMaximumElement()).isNull();
        stack.push(4);
        stack.push(9);
        stack.push(9);
        stack.push(-2);
        assertThat(stack.getMaximumElement()).isEqualTo(9);
        stack.pop();
        assertThat(stack.getMaximumElement()).isEqualTo(9);
        stack.pop();
        assertThat(stack.getMaximumElement()).isEqualTo(4);
        stack.pop();
        stack.pop();
        assertThat(stack.getMaximumElement()).isNull();
    }

    @Test
    void rejectsPopOnEmptyStack() {
        GreatestElementConstantTime stack = new GreatestElementConstantTime();
        assertThatExceptionOfType(NoSuchElementException.class).isThrownBy(stack::pop);
    }
}
