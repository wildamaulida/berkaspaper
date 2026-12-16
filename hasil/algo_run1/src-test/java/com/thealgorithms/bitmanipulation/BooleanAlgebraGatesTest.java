package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class BooleanAlgebraGatesTest {
    @Test
    void evaluatesUnaryAndMultiInputGatesIncludingEmptyInput() {
        BooleanAlgebraGates.ANDGate and = new BooleanAlgebraGates.ANDGate();
        BooleanAlgebraGates.ORGate or = new BooleanAlgebraGates.ORGate();
        BooleanAlgebraGates.NOTGate not = new BooleanAlgebraGates.NOTGate();
        BooleanAlgebraGates.XORGate xor = new BooleanAlgebraGates.XORGate();
        BooleanAlgebraGates.NANDGate nand = new BooleanAlgebraGates.NANDGate();
        BooleanAlgebraGates.NORGate nor = new BooleanAlgebraGates.NORGate();

        assertThat(and.evaluate(List.of(true, true))).isTrue();
        assertThat(and.evaluate(List.of(true, false))).isFalse();
        assertThat(and.evaluate(List.of())).isTrue();
        assertThat(or.evaluate(List.of(false, true))).isTrue();
        assertThat(or.evaluate(List.of(false, false))).isFalse();
        assertThat(or.evaluate(List.of())).isFalse();
        assertThat(not.evaluate(true)).isFalse();
        assertThat(not.evaluate(false)).isTrue();
        assertThat(xor.evaluate(List.of(true, false, true))).isFalse();
        assertThat(xor.evaluate(List.of(true, false))).isTrue();
        assertThat(nand.evaluate(List.of(true, true))).isFalse();
        assertThat(nand.evaluate(List.of(true, false))).isTrue();
        assertThat(nor.evaluate(List.of(false, false))).isTrue();
        assertThat(nor.evaluate(List.of(false, true))).isFalse();
    }
}
