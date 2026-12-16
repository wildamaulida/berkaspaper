package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class TokenBucketTest {

    @Test
    void allowsOnlyTheInitiallyAvailableTokensWhenRefillIsDisabled() {
        TokenBucket bucket = new TokenBucket(2, 0);

        assertThat(bucket.allowRequest()).isTrue();
        assertThat(bucket.allowRequest()).isTrue();
        assertThat(bucket.allowRequest()).isFalse();
        assertThat(bucket.allowRequest()).isFalse();
    }

    @Test
    void emptyBucketCannotAllowRequestsWithoutRefill() {
        TokenBucket bucket = new TokenBucket(0, 0);

        assertThat(bucket.allowRequest()).isFalse();
        assertThat(bucket.allowRequest()).isFalse();
    }
}
