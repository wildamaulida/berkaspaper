package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MinStackUsingTwoStacksTest {
    @Test
    void tracksMinimumAndTopAcrossPushesAndPops() {
        MinStackUsingTwoStacks stack = new MinStackUsingTwoStacks();
        stack.push(4);
        stack.push(2);
        stack.push(3);

        assertThat(stack.top()).isEqualTo(3);
        assertThat(stack.getMin()).isEqualTo(2);
        stack.pop();
        assertThat(stack.top()).isEqualTo(2);
        stack.pop();
        assertThat(stack.getMin()).isEqualTo(4);
    }

    @Test
    void retainsMinimumWhenDuplicateMinimumIsPopped() {
        MinStackUsingTwoStacks stack = new MinStackUsingTwoStacks();
        stack.push(2);
        stack.push(2);
        stack.pop();

        assertThat(stack.getMin()).isEqualTo(2);
    }
}
