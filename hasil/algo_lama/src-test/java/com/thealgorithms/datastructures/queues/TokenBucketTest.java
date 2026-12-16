package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;

import java.lang.reflect.Field;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;

final class TokenBucketTest {
    @Test
    void shouldAllowExactlyTheInitialCapacity() throws ReflectiveOperationException {
        TokenBucket bucket = new TokenBucket(3, 2);
        resetLastRefill(bucket);

        assertThat(bucket.allowRequest()).isTrue();
        resetLastRefill(bucket);
        assertThat(bucket.allowRequest()).isTrue();
        resetLastRefill(bucket);
        assertThat(bucket.allowRequest()).isTrue();
        resetLastRefill(bucket);
        assertThat(bucket.allowRequest()).isFalse();
    }

    @Test
    void shouldRefillByWholeSecondsAndCapAtMaximumWithoutWaiting() throws ReflectiveOperationException {
        TokenBucket bucket = new TokenBucket(2, 3);
        resetLastRefill(bucket);
        assertThat(bucket.allowRequest()).isTrue();
        resetLastRefill(bucket);
        assertThat(bucket.allowRequest()).isTrue();
        resetLastRefill(bucket);
        assertThat(bucket.allowRequest()).isFalse();

        setLastRefill(bucket, System.nanoTime() - TimeUnit.SECONDS.toNanos(10));
        assertThat(bucket.allowRequest()).isTrue();
        resetLastRefill(bucket);
        assertThat(bucket.allowRequest()).isTrue();
        resetLastRefill(bucket);
        assertThat(bucket.allowRequest()).isFalse();
    }

    private static void resetLastRefill(TokenBucket bucket) throws ReflectiveOperationException {
        setLastRefill(bucket, System.nanoTime());
    }

    private static void setLastRefill(TokenBucket bucket, long value) throws ReflectiveOperationException {
        Field lastRefill = TokenBucket.class.getDeclaredField("lastRefill");
        lastRefill.setAccessible(true);
        lastRefill.setLong(bucket, value);
    }
}
