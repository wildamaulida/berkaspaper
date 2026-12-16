package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.Test;

class RandomNodeTest {
    @Test
    void everySampleIsAValueFromTheConstructedList() {
        RandomNode.ListNode head = new RandomNode.ListNode(11);
        head.next = new RandomNode.ListNode(22);
        head.next.next = new RandomNode.ListNode(33);
        RandomNode sampler = new RandomNode(head);

        for (int i = 0; i < 30; i++) {
            assertThat(sampler.getRandom()).isIn(11, 22, 33);
        }
    }

    @Test
    void emptyListCannotProduceARandomValue() {
        RandomNode sampler = new RandomNode(null);
        assertThatThrownBy(sampler::getRandom).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void exampleProgramPrintsAValueFromItsInput() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try {
            System.setOut(new PrintStream(output));
            RandomNode.main(new String[0]);
        } finally {
            System.setOut(original);
        }

        assertThat(output.toString()).matches("Random Node : (15|25|4|1|78|63)" + System.lineSeparator());
    }
}
