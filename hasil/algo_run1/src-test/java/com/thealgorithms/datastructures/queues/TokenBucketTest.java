package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class TokenBucketTest {
    @Test
    void allowsOnlyTheInitiallyAvailableTokens() {
        TokenBucket bucket = new TokenBucket(2, 1);

        assertThat(bucket.allowRequest()).isTrue();
        assertThat(bucket.allowRequest()).isTrue();
        assertThat(bucket.allowRequest()).isFalse();
    }

    @Test
    void refillsTokensOverTimeWithoutExceedingCapacity() throws InterruptedException {
        TokenBucket bucket = new TokenBucket(1, 1);
        assertThat(bucket.allowRequest()).isTrue();
        assertThat(bucket.allowRequest()).isFalse();

        Thread.sleep(1_100);
        assertThat(bucket.allowRequest()).isTrue();
        assertThat(bucket.allowRequest()).isFalse();
    }
}
