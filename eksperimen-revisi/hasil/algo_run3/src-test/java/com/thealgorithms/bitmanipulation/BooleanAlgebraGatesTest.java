package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class BooleanAlgebraGatesTest {
    @Test
    void evaluatesAndGateIncludingEmptyInputs() {
        BooleanAlgebraGates.ANDGate gate = new BooleanAlgebraGates.ANDGate();
        assertThat(gate.evaluate(List.of(true, true, true))).isTrue();
        assertThat(gate.evaluate(List.of(true, false, true))).isFalse();
        assertThat(gate.evaluate(List.of())).isTrue();
    }

    @Test
    void evaluatesOrGateIncludingEmptyInputs() {
        BooleanAlgebraGates.ORGate gate = new BooleanAlgebraGates.ORGate();
        assertThat(gate.evaluate(List.of(false, true, false))).isTrue();
        assertThat(gate.evaluate(List.of(false, false))).isFalse();
        assertThat(gate.evaluate(List.of())).isFalse();
    }

    @Test
    void evaluatesUnaryNotGate() {
        BooleanAlgebraGates.NOTGate gate = new BooleanAlgebraGates.NOTGate();
        assertThat(gate.evaluate(true)).isFalse();
        assertThat(gate.evaluate(false)).isTrue();
    }

    @Test
    void evaluatesXorForOddAndEvenTrueCounts() {
        BooleanAlgebraGates.XORGate gate = new BooleanAlgebraGates.XORGate();
        assertThat(gate.evaluate(List.of(true, false, true))).isFalse();
        assertThat(gate.evaluate(List.of(true, false, false))).isTrue();
        assertThat(gate.evaluate(List.of())).isFalse();
    }

    @Test
    void evaluatesNandAndNorAsNegatedAndAndOr() {
        BooleanAlgebraGates.NANDGate nand = new BooleanAlgebraGates.NANDGate();
        BooleanAlgebraGates.NORGate nor = new BooleanAlgebraGates.NORGate();
        assertThat(nand.evaluate(List.of(true, true))).isFalse();
        assertThat(nand.evaluate(List.of(true, false))).isTrue();
        assertThat(nor.evaluate(List.of(false, false))).isTrue();
        assertThat(nor.evaluate(List.of(false, true))).isFalse();
        assertThat(nand.evaluate(List.of())).isFalse();
        assertThat(nor.evaluate(List.of())).isTrue();
    }
}
