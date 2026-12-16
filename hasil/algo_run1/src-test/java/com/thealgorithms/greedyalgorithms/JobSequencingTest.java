package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class JobSequencingTest {
    @Test
    void schedulesJobsInDeadlineSlotsAndSkipsUnscheduledJobs() {
        ArrayList<JobSequencing.Job> jobs = new ArrayList<>();
        jobs.add(new JobSequencing.Job('A', 2, 100));
        jobs.add(new JobSequencing.Job('B', 1, 19));
        jobs.add(new JobSequencing.Job('C', 2, 27));

        assertThat(JobSequencing.findJobSequence(jobs, 3)).isEqualTo("Job Sequence: B -> A");
    }

    @Test
    @Tag("suspected-bug")
    void returnsThePrefixForAnEmptySchedule() {
        assertThat(JobSequencing.findJobSequence(new ArrayList<>(), 0)).isEqualTo("Job Sequence: ");
    }
}
