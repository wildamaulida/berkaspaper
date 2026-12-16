package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class JobSequencingTest {
    @Test
    void schedulesHighestProfitJobsBeforeDeadlinesAndHandlesNoJobs() {
        ArrayList<JobSequencing.Job> jobs = new ArrayList<>();
        jobs.add(new JobSequencing.Job('a', 2, 100));
        jobs.add(new JobSequencing.Job('c', 2, 27));
        jobs.add(new JobSequencing.Job('d', 1, 25));
        jobs.add(new JobSequencing.Job('b', 1, 19));
        jobs.add(new JobSequencing.Job('e', 3, 15));

        assertThat(JobSequencing.findJobSequence(jobs, jobs.size())).isEqualTo("Job Sequence: c -> a -> e");
        assertThat(JobSequencing.findJobSequence(new ArrayList<>(), 0)).isEqualTo("Job Sequen");
    }

    @Test
    @Tag("suspected-bug")
    void emptyScheduleShouldRetainTheFullPrefix() {
        assertThat(JobSequencing.findJobSequence(new ArrayList<>(), 0)).isEqualTo("Job Sequence:");
    }

    @Test
    void considersOnlyRequestedPrefixAndRejectsDeadlineBeyondSlotArray() {
        ArrayList<JobSequencing.Job> jobs = new ArrayList<>();
        jobs.add(new JobSequencing.Job('x', 1, 9));
        jobs.add(new JobSequencing.Job('y', 1, 8));
        ArrayList<JobSequencing.Job> prefix = new ArrayList<>();
        prefix.add(jobs.get(0));
        assertThat(JobSequencing.findJobSequence(prefix, 1)).isEqualTo("Job Sequence: x");

        ArrayList<JobSequencing.Job> invalid = new ArrayList<>();
        invalid.add(new JobSequencing.Job('z', 2, 9));
        assertThatThrownBy(() -> JobSequencing.findJobSequence(invalid, 1)).isInstanceOf(ArrayIndexOutOfBoundsException.class);
    }
}
