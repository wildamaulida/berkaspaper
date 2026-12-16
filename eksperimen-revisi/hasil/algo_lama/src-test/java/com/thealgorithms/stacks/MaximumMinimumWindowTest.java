package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class MaximumMinimumWindowTest {
    @Test
    void matchesBruteForceForCanonicalSortedAndBoundaryInputs() {
        int[][] samples = {{10, 20, 30, 50, 10, 70, 30}, {}, {4}, {1, 2, 3, 4}, {4, 3, 2, 1}};
        for (int[] values : samples) {
            assertThat(calculateQuietly(values, values.length)).containsExactly(bruteForceMaxOfMin(values));
        }
        assertThat(calculateQuietly(new int[] {10, 20, 30, 50, 10, 70, 30}, 7))
            .containsExactly(0, 70, 30, 20, 10, 10, 10, 10);
    }

    @Test
    @Tag("suspected-bug")
    void handlesNegativeValuesInWindowResults() {
        int[] values = {-5, -2, -8};
        assertThat(calculateQuietly(values, values.length)).containsExactly(bruteForceMaxOfMin(values));
    }

    @Test
    void mainPrintsTheCanonicalResultAndRestoresStandardOutputAfterItsAssertionFailure() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            assertThatThrownBy(() -> MaximumMinimumWindow.main(new String[0])).isInstanceOf(AssertionError.class);
        } finally {
            System.setOut(originalOut);
        }
        assertThat(output.toString(StandardCharsets.UTF_8)).isEqualTo("70 30 20 10 10 10 10 ");
        assertThat(System.out).isSameAs(originalOut);
    }

    private static int[] calculateQuietly(int[] values, int n) {
        PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(new ByteArrayOutputStream()));
            return MaximumMinimumWindow.calculateMaxOfMin(values, n);
        } finally {
            System.setOut(originalOut);
        }
    }

    private static int[] bruteForceMaxOfMin(int[] values) {
        int[] expected = new int[values.length + 1];
        for (int window = 1; window <= values.length; window++) {
            int maximumOfMinimums = Integer.MIN_VALUE;
            for (int start = 0; start + window <= values.length; start++) {
                int minimum = Integer.MAX_VALUE;
                for (int i = start; i < start + window; i++) {
                    minimum = Math.min(minimum, values[i]);
                }
                maximumOfMinimums = Math.max(maximumOfMinimums, minimum);
            }
            expected[window] = maximumOfMinimums;
        }
        return expected;
    }
}
