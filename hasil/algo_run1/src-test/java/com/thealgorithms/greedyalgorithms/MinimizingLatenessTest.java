package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MinimizingLatenessTest {
    @Test
    void schedulesByDeadlineAndCalculatesStartTimesAndLateness() {
        MinimizingLateness.Job longJob = MinimizingLateness.Job.of("long", 3, 4);
        MinimizingLateness.Job shortJob = MinimizingLateness.Job.of("short", 2, 2);
        MinimizingLateness.Job lastJob = MinimizingLateness.Job.of("last", 1, 8);

        MinimizingLateness.calculateLateness(longJob, lastJob, shortJob);

        assertThat(shortJob.toString()).isEqualTo("short, startTime: 0, endTime: 2, lateness: 0");
        assertThat(longJob.toString()).isEqualTo("long, startTime: 2, endTime: 5, lateness: 1");
        assertThat(lastJob.toString()).isEqualTo("last, startTime: 5, endTime: 6, lateness: 0");
    }

    @Test
    void leavesAnEmptyScheduleWithoutJobsToUpdate() {
        MinimizingLateness.calculateLateness();
    }
}
