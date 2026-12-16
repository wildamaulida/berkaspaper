package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class JobSequencingTest {

    @Test
    void comparesJobsByDescendingProfit() {
        JobSequencing.Job higherProfit = new JobSequencing.Job('a', 1, 20);
        JobSequencing.Job lowerProfit = new JobSequencing.Job('b', 1, 10);
        JobSequencing.Job tiedProfit = new JobSequencing.Job('c', 1, 20);

        assertThat(higherProfit.compareTo(lowerProfit)).isNegative();
        assertThat(lowerProfit.compareTo(higherProfit)).isPositive();
        assertThat(higherProfit.compareTo(tiedProfit)).isZero();
    }

    @Test
    void placesHighestProfitJobsInAvailableDeadlineSlots() {
        ArrayList<JobSequencing.Job> jobs = new ArrayList<>(List.of(
            new JobSequencing.Job('a', 1, 20),
            new JobSequencing.Job('b', 2, 15),
            new JobSequencing.Job('c', 2, 10),
            new JobSequencing.Job('d', 1, 5)));

        assertThat(JobSequencing.findJobSequence(jobs, 4)).isEqualTo("Job Sequence: a -> b");
    }

    @Test
    void omitsJobsWithoutAValidAvailableSlot() {
        ArrayList<JobSequencing.Job> jobs = new ArrayList<>(List.of(
            new JobSequencing.Job('a', 1, 30),
            new JobSequencing.Job('b', 0, 20)));

        assertThat(JobSequencing.findJobSequence(jobs, 2)).isEqualTo("Job Sequence: a");
    }

    @Test
    @org.junit.jupiter.api.Tag("suspected-bug")
    void emptyJobListHasOnlyTheSequenceLabel() {
        assertThat(JobSequencing.findJobSequence(new ArrayList<>(), 0)).isEqualTo("Job Sequence:");
    }
}
