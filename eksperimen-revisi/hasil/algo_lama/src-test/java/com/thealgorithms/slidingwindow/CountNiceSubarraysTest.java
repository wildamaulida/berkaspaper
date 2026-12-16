package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Random;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class CountNiceSubarraysTest {
    @Test
    void countsCanonicalOddCountsAndPreservesInput() {
        int[] values = {1, 1, 2, 1, 1};
        int[] original = values.clone();
        assertThat(CountNiceSubarrays.countNiceSubarrays(values, 3)).isEqualTo(2);
        assertThat(values).containsExactly(original);
        assertThat(CountNiceSubarrays.countNiceSubarrays(new int[] {-2, 4, 7, 0}, 1)).isEqualTo(6);
        assertThat(CountNiceSubarrays.countNiceSubarrays(new int[] {2, 4}, 1)).isZero();
        assertThat(CountNiceSubarrays.countNiceSubarrays(new int[0], 1)).isZero();
    }

    @Test
    void seededPositiveOddCountsMatchBruteForce() {
        Random random = new Random(42);
        for (int trial = 0; trial < 100; trial++) {
            int[] values = new int[random.nextInt(11)];
            for (int i = 0; i < values.length; i++) {
                values[i] = random.nextInt(20) - 10;
            }
            int k = 1 + random.nextInt(5);
            assertThat(CountNiceSubarrays.countNiceSubarrays(values, k)).isEqualTo(bruteForce(values, k));
        }
    }

    @Test
    @Tag("suspected-bug")
    void zeroOddCountShouldCountEveryAllEvenSubarray() {
        assertThat(CountNiceSubarrays.countNiceSubarrays(new int[] {2, 4}, 0)).isEqualTo(3);
    }

    @Test
    void nullArrayThrowsExactNullPointerException() {
        assertThatThrownBy(() -> CountNiceSubarrays.countNiceSubarrays(null, 1)).isInstanceOf(NullPointerException.class);
    }

    private static int bruteForce(int[] values, int k) {
        int total = 0;
        for (int start = 0; start < values.length; start++) {
            int odds = 0;
            for (int end = start; end < values.length; end++) {
                odds += values[end] & 1;
                if (odds == k) {
                    total++;
                }
            }
        }
        return total;
    }
}
