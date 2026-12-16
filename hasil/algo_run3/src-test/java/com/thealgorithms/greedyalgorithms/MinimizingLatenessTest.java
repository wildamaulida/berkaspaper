package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MinimizingLatenessTest {

    @Test
    void ordersJobsByDeadlineAndComputesCompletionTimesAndLateness() {
        MinimizingLateness.Job first = MinimizingLateness.Job.of("later", 3, 4);
        MinimizingLateness.Job second = MinimizingLateness.Job.of("earlier", 2, 2);
        MinimizingLateness.Job third = MinimizingLateness.Job.of("last", 1, 6);

        MinimizingLateness.calculateLateness(first, second, third);

        assertThat(new MinimizingLateness.Job[] {second, first, third})
            .extracting(job -> job.startTime, job -> job.lateness)
            .containsExactly(
                org.assertj.core.groups.Tuple.tuple(0, 0),
                org.assertj.core.groups.Tuple.tuple(2, 1),
                org.assertj.core.groups.Tuple.tuple(5, 0));
        assertThat(first.toString()).isEqualTo("later, startTime: 2, endTime: 5, lateness: 1");
    }

    @Test
    void preservesInputOrderForEqualDeadlinesAndAcceptsNoJobs() {
        MinimizingLateness.Job first = new MinimizingLateness.Job("first", 1, 2);
        MinimizingLateness.Job second = new MinimizingLateness.Job("second", 1, 2);

        MinimizingLateness.calculateLateness(first, second);
        MinimizingLateness.calculateLateness();

        assertThat(first.startTime).isZero();
        assertThat(second.startTime).isEqualTo(1);
        assertThat(first.lateness).isZero();
        assertThat(second.lateness).isZero();
    }
}
