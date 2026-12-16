package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class NextGreaterElementTest {
    @Test
    void findsFirstGreaterValueToTheRightOrZero() {
        assertThat(NextGreaterElement.findNextGreaterElements(new int[] {2, 7, 3, 5, 4, 6, 8}))
            .containsExactly(7, 8, 5, 6, 6, 8, 0);
        assertThat(NextGreaterElement.findNextGreaterElements(new int[] {-2, -3, -1})).containsExactly(-1, -1, 0);
        assertThat(NextGreaterElement.findNextGreaterElements(new int[0])).isEmpty();
    }

    @Test
    void rejectsNullArray() {
        assertThatIllegalArgumentException().isThrownBy(() -> NextGreaterElement.findNextGreaterElements(null));
    }
}
