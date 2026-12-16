package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ActivitySelectionTest {
    @Test
    void selectsTheMaximumCompatibleActivitiesByEndTime() {
        assertThat(ActivitySelection.activitySelection(new int[] {1, 3, 0, 5, 8, 5}, new int[] {2, 4, 6, 7, 9, 9}))
            .containsExactly(0, 1, 3, 4);
    }

    @Test
    void acceptsActivitiesStartingWhenAnotherEndsAndSingleActivity() {
        assertThat(ActivitySelection.activitySelection(new int[] {4}, new int[] {5})).containsExactly(0);
        assertThat(ActivitySelection.activitySelection(new int[] {1, 2}, new int[] {2, 3})).containsExactly(0, 1);
    }
}
