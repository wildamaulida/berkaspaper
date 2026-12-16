package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

final class BooleanAlgebraGatesTest {
    @Test
    void everyNestedGateMatchesBooleanOperatorsAcrossSmallInputLists() {
        BooleanAlgebraGates.ANDGate and = new BooleanAlgebraGates.ANDGate();
        BooleanAlgebraGates.ORGate or = new BooleanAlgebraGates.ORGate();
        BooleanAlgebraGates.NOTGate not = new BooleanAlgebraGates.NOTGate();
        BooleanAlgebraGates.XORGate xor = new BooleanAlgebraGates.XORGate();
        BooleanAlgebraGates.NANDGate nand = new BooleanAlgebraGates.NANDGate();
        BooleanAlgebraGates.NORGate nor = new BooleanAlgebraGates.NORGate();

        assertThat(not.evaluate(false)).isTrue();
        assertThat(not.evaluate(true)).isFalse();
        for (int length = 0; length <= 12; length++) {
            int combinations = 1 << length;
            for (int mask = 0; mask < combinations; mask++) {
                List<Boolean> inputs = new ArrayList<>();
                boolean expectedAnd = true;
                boolean expectedOr = false;
                boolean expectedXor = false;
                for (int bit = 0; bit < length; bit++) {
                    boolean input = (mask & (1 << bit)) != 0;
                    inputs.add(input);
                    expectedAnd &= input;
                    expectedOr |= input;
                    expectedXor ^= input;
                }
                assertThat(and.evaluate(inputs)).isEqualTo(expectedAnd);
                assertThat(or.evaluate(inputs)).isEqualTo(expectedOr);
                assertThat(xor.evaluate(inputs)).isEqualTo(expectedXor);
                assertThat(nand.evaluate(inputs)).isEqualTo(!expectedAnd);
                assertThat(nor.evaluate(inputs)).isEqualTo(!expectedOr);
            }
        }
    }
}
