package com.thealgorithms.bitmanipulation;

import java.util.stream.IntStream;

final class BitManipulationTestSupport {
    private BitManipulationTestSupport() {
    }

    static int[] smallIntDomain() {
        return IntStream.concat(
            IntStream.rangeClosed(0, 4095),
            IntStream.concat(IntStream.rangeClosed(-32, -1), IntStream.of(Integer.MIN_VALUE, Integer.MAX_VALUE))
        ).toArray();
    }

}
