package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class SmallestElementConstantTimeTest {
    @Test
    void tracksMinimumAcrossPushAndPopOperations() {
        SmallestElementConstantTime stack = new SmallestElementConstantTime();
        assertThat(stack.getMinimumElement()).isNull();
        stack.push(5);
        stack.push(2);
        stack.push(8);
        assertThat(stack.getMinimumElement()).isEqualTo(2);
        stack.pop();
        assertThat(stack.getMinimumElement()).isEqualTo(2);
        stack.pop();
        assertThat(stack.getMinimumElement()).isEqualTo(5);
        stack.pop();
        assertThat(stack.getMinimumElement()).isNull();
    }

    @Tag("suspected-bug")
    @Test
    void retainsMinimumWhenOneOfSeveralEqualMinimumsIsRemoved() {
        SmallestElementConstantTime stack = new SmallestElementConstantTime();
        stack.push(5);
        stack.push(2);
        stack.push(2);
        stack.pop();
        assertThat(stack.getMinimumElement()).isEqualTo(2);
    }

    @Test
    void rejectsPopOnEmptyStack() {
        assertThatExceptionOfType(NoSuchElementException.class).isThrownBy(new SmallestElementConstantTime()::pop);
    }
}
