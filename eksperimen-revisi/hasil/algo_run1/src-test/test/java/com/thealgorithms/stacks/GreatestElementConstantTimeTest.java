package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class GreatestElementConstantTimeTest {
    @Test
    void tracksAndRestoresMaximumWhilePopping() {
        GreatestElementConstantTime stack = new GreatestElementConstantTime();
        assertThat(stack.getMaximumElement()).isNull();
        stack.push(4);
        stack.push(9);
        stack.push(2);

        assertThat(stack.getMaximumElement()).isEqualTo(9);
        stack.pop();
        assertThat(stack.getMaximumElement()).isEqualTo(9);
        stack.pop();
        assertThat(stack.getMaximumElement()).isEqualTo(4);
        stack.pop();
        assertThat(stack.getMaximumElement()).isNull();
    }

    @Test
    void rejectsPopFromEmptyStack() {
        assertThatExceptionOfType(NoSuchElementException.class)
            .isThrownBy(() -> new GreatestElementConstantTime().pop());
    }

    @Test
    @Tag("suspected-bug")
    void retainsMaximumWhenDuplicateMaximumIsPopped() {
        GreatestElementConstantTime stack = new GreatestElementConstantTime();
        stack.push(5);
        stack.push(5);
        stack.pop();

        assertThat(stack.getMaximumElement()).isEqualTo(5);
    }
}
