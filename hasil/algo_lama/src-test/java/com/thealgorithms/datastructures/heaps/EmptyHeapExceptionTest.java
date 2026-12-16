package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

final class EmptyHeapExceptionTest {
    @Test
    void shouldPreserveMessageAndCauseAcrossConstructors() {
        EmptyHeapException withoutCause = new EmptyHeapException("empty");
        IllegalStateException cause = new IllegalStateException("cause");
        EmptyHeapException withCause = new EmptyHeapException("failed", cause);

        assertThat(withoutCause).hasMessage("empty").hasNoCause();
        assertThat(withCause).hasMessage("failed").hasCause(cause);
    }
}
