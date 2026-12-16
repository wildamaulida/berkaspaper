package com.thealgorithms.datastructures.queues;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class TokenBucketTest {

    @Test
    void permitsRequestsUpToItsInitiallyAvailableTokens() {
        TokenBucket bucket = new TokenBucket(2, 1);

        assertThat(bucket.allowRequest()).isTrue();
        assertThat(bucket.allowRequest()).isTrue();
    }

    @Test
    void deniesRequestsWhenBucketHasNoCapacity() {
        TokenBucket bucket = new TokenBucket(0, 1);

        assertThat(bucket.allowRequest()).isFalse();
        assertThat(bucket.allowRequest()).isFalse();
    }
}
