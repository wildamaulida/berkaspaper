package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class GreatestElementConstantTimeTest {
    @Test
    void tracksMaximumAcrossPushesAndPopsIncludingNegativeValues() {
        GreatestElementConstantTime stack = new GreatestElementConstantTime();
        assertThat(stack.getMaximumElement()).isNull();
        stack.push(-8);
        assertThat(stack.getMaximumElement()).isEqualTo(-8);
        stack.push(-3);
        stack.push(-10);
        assertThat(stack.getMaximumElement()).isEqualTo(-3);
        stack.pop();
        assertThat(stack.getMaximumElement()).isEqualTo(-3);
        stack.pop();
        assertThat(stack.getMaximumElement()).isEqualTo(-8);
    }

    @Test
    void poppingEmptyStackThrowsExactException() {
        GreatestElementConstantTime stack = new GreatestElementConstantTime();
        assertThatThrownBy(stack::pop).isInstanceOf(NoSuchElementException.class).hasMessage("Stack is empty");
    }

    @Test
    @Tag("suspected-bug")
    void retainsMaximumWhenEqualMaximumRemainsAfterPop() {
        GreatestElementConstantTime stack = new GreatestElementConstantTime();
        stack.push(5);
        stack.push(5);
        stack.pop();
        assertThat(stack.getMaximumElement()).isEqualTo(5);
    }
}
