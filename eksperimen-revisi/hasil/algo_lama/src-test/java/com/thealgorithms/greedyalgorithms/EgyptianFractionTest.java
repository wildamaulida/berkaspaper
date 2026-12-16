package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class EgyptianFractionTest {
    @Test
    void decomposesCanonicalProperAndImproperFractions() {
        assertThat(EgyptianFraction.getEgyptianFraction(2, 3)).containsExactly("1/2", "1/6");
        assertThat(EgyptianFraction.getEgyptianFraction(3, 10)).containsExactly("1/4", "1/20");
        assertThat(EgyptianFraction.getEgyptianFraction(0, 9)).isEmpty();
        assertThat(EgyptianFraction.getEgyptianFraction(1, 4)).containsExactly("1/4");
        assertThat(EgyptianFraction.getEgyptianFraction(5, 3)).containsExactly("1/1", "1/2", "1/6");
    }

    @Test
    void outputUnitFractionsExactlyReconstructInput() {
        for (int denominator = 2; denominator <= 20; denominator++) {
            for (int numerator = 1; numerator < denominator; numerator++) {
                List<String> units = EgyptianFraction.getEgyptianFraction(numerator, denominator);
                long commonDenominator = units.stream().mapToLong(unit -> Long.parseLong(unit.substring(2))).reduce(1, EgyptianFractionTest::lcm);
                long reconstructedNumerator = units.stream()
                    .mapToLong(unit -> commonDenominator / Long.parseLong(unit.substring(2))).sum();
                assertThat(reconstructedNumerator * denominator).isEqualTo((long) numerator * commonDenominator);
            }
        }
    }

    private static long lcm(long first, long second) {
        return first / gcd(first, second) * second;
    }

    private static long gcd(long first, long second) {
        return second == 0 ? first : gcd(second, first % second);
    }
}
