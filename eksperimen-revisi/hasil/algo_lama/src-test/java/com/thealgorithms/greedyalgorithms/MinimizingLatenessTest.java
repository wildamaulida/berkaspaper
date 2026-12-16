package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Random;
import org.junit.jupiter.api.Test;

class MinimizingLatenessTest {
    @Test
    void calculatesStartTimesAndNonNegativeLatenessInDeadlineOrder() {
        MinimizingLateness.Job first = MinimizingLateness.Job.of("first", 3, 4);
        MinimizingLateness.Job second = MinimizingLateness.Job.of("second", 2, 5);
        MinimizingLateness.Job third = MinimizingLateness.Job.of("third", 1, 10);

        MinimizingLateness.calculateLateness(first, second, third);

        assertThat(first.startTime).isZero();
        assertThat(first.lateness).isZero();
        assertThat(second.startTime).isEqualTo(3);
        assertThat(second.lateness).isZero();
        assertThat(third.startTime).isEqualTo(5);
        assertThat(third.lateness).isZero();
        assertThat(third.toString()).isEqualTo("third, startTime: 5, endTime: 6, lateness: 0");
    }

    @Test
    void stableRandomInstancesMatchEarliestDeadlineScheduleOracle() {
        Random random = new Random(42);
        for (int trial = 0; trial < 50; trial++) {
            MinimizingLateness.Job[] jobs = new MinimizingLateness.Job[1 + random.nextInt(7)];
            int[] processing = new int[jobs.length];
            int[] deadlines = new int[jobs.length];
            for (int i = 0; i < jobs.length; i++) {
                processing[i] = random.nextInt(6);
                deadlines[i] = random.nextInt(20);
                jobs[i] = MinimizingLateness.Job.of("job" + i, processing[i], deadlines[i]);
            }
            MinimizingLateness.calculateLateness(jobs);
            int time = 0;
            for (MinimizingLateness.Job job : jobs) {
                assertThat(job.startTime).isEqualTo(time);
                time += job.processingTime;
                assertThat(job.lateness).isEqualTo(Math.max(0, time - job.deadline));
            }
        }
    }

    @Test
    void emptyAndSingletonSchedulesAreSupported() {
        MinimizingLateness.calculateLateness();
        MinimizingLateness.Job only = MinimizingLateness.Job.of("only", 4, 2);
        MinimizingLateness.calculateLateness(only);
        assertThat(only.startTime).isZero();
        assertThat(only.lateness).isEqualTo(2);
    }
}
