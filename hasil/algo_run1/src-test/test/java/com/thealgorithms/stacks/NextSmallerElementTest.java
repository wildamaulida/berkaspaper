package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class NextSmallerElementTest {
    @Test
    void returnsNearestStrictlySmallerValueToLeftOrMinusOne() {
        assertThat(NextSmallerElement.findNextSmallerElements(new int[] {2, 7, 3, 5, 4, 6, 8}))
            .containsExactly(-1, 2, 2, 3, 3, 4, 6);
        assertThat(NextSmallerElement.findNextSmallerElements(new int[] {3, 3, 1}))
            .containsExactly(-1, -1, -1);
    }

    @Test
    void handlesEmptyAndNullArrays() {
        assertThat(NextSmallerElement.findNextSmallerElements(new int[0])).isEmpty();
        assertThatIllegalArgumentException().isThrownBy(() -> NextSmallerElement.findNextSmallerElements(null));
    }
}
