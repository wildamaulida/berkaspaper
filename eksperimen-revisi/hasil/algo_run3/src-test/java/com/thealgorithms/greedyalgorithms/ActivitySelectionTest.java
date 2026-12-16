package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class ActivitySelectionTest {

    @Test
    void selectsMaximumCompatibleActivitiesByFinishingTime() {
        assertThat(ActivitySelection.activitySelection(new int[] {1, 3, 0, 5, 8, 5}, new int[] {2, 4, 6, 7, 9, 9}))
            .containsExactly(0, 1, 3, 4);
    }

    @Test
    void allowsBackToBackAndZeroLengthActivities() {
        assertThat(ActivitySelection.activitySelection(new int[] {3, 0, 2}, new int[] {3, 2, 3})).containsExactly(1, 0);
    }

    @Test
    @Tag("suspected-bug")
    void emptyInputHasNoSelectedActivities() {
        assertThat(ActivitySelection.activitySelection(new int[0], new int[0])).isEmpty();
    }
}
