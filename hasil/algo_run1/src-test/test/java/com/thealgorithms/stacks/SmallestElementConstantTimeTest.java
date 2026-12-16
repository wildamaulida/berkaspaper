package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class SmallestElementConstantTimeTest {
    @Test
    void tracksAndRestoresMinimumWhilePopping() {
        SmallestElementConstantTime stack = new SmallestElementConstantTime();
        assertThat(stack.getMinimumElement()).isNull();
        stack.push(4);
        stack.push(2);
        stack.push(3);

        assertThat(stack.getMinimumElement()).isEqualTo(2);
        stack.pop();
        assertThat(stack.getMinimumElement()).isEqualTo(2);
        stack.pop();
        assertThat(stack.getMinimumElement()).isEqualTo(4);
        stack.pop();
        assertThat(stack.getMinimumElement()).isNull();
    }

    @Test
    void rejectsPopFromEmptyStack() {
        assertThatExceptionOfType(NoSuchElementException.class)
            .isThrownBy(() -> new SmallestElementConstantTime().pop());
    }

    @Test
    @Tag("suspected-bug")
    void retainsMinimumWhenDuplicateMinimumIsPopped() {
        SmallestElementConstantTime stack = new SmallestElementConstantTime();
        stack.push(2);
        stack.push(2);
        stack.pop();

        assertThat(stack.getMinimumElement()).isEqualTo(2);
    }
}
