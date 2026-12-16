package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class SmallestElementConstantTimeTest {
    @Test
    void tracksMinimumAcrossPushesAndPopsIncludingNegativeValues() {
        SmallestElementConstantTime stack = new SmallestElementConstantTime();
        assertThat(stack.getMinimumElement()).isNull();
        stack.push(8);
        stack.push(-3);
        stack.push(4);
        assertThat(stack.getMinimumElement()).isEqualTo(-3);
        stack.pop();
        stack.pop();
        assertThat(stack.getMinimumElement()).isEqualTo(8);
    }

    @Test
    void poppingEmptyStackThrowsExactException() {
        SmallestElementConstantTime stack = new SmallestElementConstantTime();
        assertThatThrownBy(stack::pop).isInstanceOf(NoSuchElementException.class).hasMessage("Stack is empty");
    }

    @Test
    @Tag("suspected-bug")
    void retainsMinimumWhenEqualMinimumRemainsAfterPop() {
        SmallestElementConstantTime stack = new SmallestElementConstantTime();
        stack.push(-4);
        stack.push(-4);
        stack.pop();
        assertThat(stack.getMinimumElement()).isEqualTo(-4);
    }
}
