package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.Random;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class ActivitySelectionTest {
    @Test
    void selectsMaximumCompatibleSetAndPreservesInputs() {
        int[] starts = {1, 3, 0, 5, 8, 5};
        int[] ends = {2, 4, 6, 7, 9, 9};
        int[] originalStarts = starts.clone();
        int[] originalEnds = ends.clone();
        ArrayList<Integer> selected = ActivitySelection.activitySelection(starts, ends);

        assertThat(selected).containsExactly(0, 1, 3, 4);
        assertThat(selected.size()).isEqualTo(bruteForceMaximum(starts, ends));
        assertThat(starts).containsExactly(originalStarts);
        assertThat(ends).containsExactly(originalEnds);
    }

    @Test
    void matchesBruteForceForSeededSmallSchedules() {
        Random random = new Random(42);
        for (int trial = 0; trial < 80; trial++) {
            int size = 1 + random.nextInt(8);
            int[] starts = new int[size];
            int[] ends = new int[size];
            for (int i = 0; i < size; i++) {
                starts[i] = random.nextInt(12) - 4;
                ends[i] = starts[i] + 1 + random.nextInt(5);
            }
            int expected = bruteForceMaximum(starts, ends);
            assertThat(ActivitySelection.activitySelection(starts, ends)).hasSize(expected);
        }
    }

    @Test
    @Tag("suspected-bug")
    void emptyScheduleShouldReturnNoActivities() {
        assertThat(ActivitySelection.activitySelection(new int[0], new int[0])).isEmpty();
    }

    @Test
    void mismatchedArraysExposeExactIndexException() {
        assertThatThrownBy(() -> ActivitySelection.activitySelection(new int[] {1, 2}, new int[] {3}))
            .isInstanceOf(ArrayIndexOutOfBoundsException.class);
    }

    private static int bruteForceMaximum(int[] starts, int[] ends) {
        int maximum = 0;
        for (int mask = 0; mask < 1 << starts.length; mask++) {
            int count = 0;
            boolean compatible = true;
            for (int left = 0; left < starts.length && compatible; left++) {
                if ((mask & (1 << left)) == 0) {
                    continue;
                }
                count++;
                for (int right = left + 1; right < starts.length; right++) {
                    if ((mask & (1 << right)) != 0 && starts[left] < ends[right] && starts[right] < ends[left]) {
                        compatible = false;
                        break;
                    }
                }
            }
            if (compatible) {
                maximum = Math.max(maximum, count);
            }
        }
        return maximum;
    }
}
