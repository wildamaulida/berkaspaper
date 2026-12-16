package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class NextSmallerElementTest {
    @Test
    void matchesBruteForceForCanonicalSortedAndNegativeArrays() {
        int[][] samples = {{2, 7, 3, 5, 4, 6, 8}, {}, {4}, {1, 2, 3}, {3, 2, 1}, {-3, -3, -5, 0}};
        for (int[] values : samples) {
            assertThat(NextSmallerElement.findNextSmallerElements(values)).containsExactly(bruteForce(values));
        }
    }

    @Test
    void rejectsNullWithDocumentedMessage() {
        assertThatIllegalArgumentException().isThrownBy(() -> NextSmallerElement.findNextSmallerElements(null))
            .withMessage("Input array cannot be null");
    }

    private static int[] bruteForce(int[] values) {
        int[] expected = new int[values.length];
        for (int i = 0; i < values.length; i++) {
            expected[i] = -1;
            for (int j = i - 1; j >= 0; j--) {
                if (values[j] < values[i]) {
                    expected[i] = values[j];
                    break;
                }
            }
        }
        return expected;
    }
}
