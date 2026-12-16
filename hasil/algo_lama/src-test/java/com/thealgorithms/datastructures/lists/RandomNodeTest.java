package com.thealgorithms.datastructures.lists;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

final class RandomNodeTest {
    @Test
    void shouldReturnOnlyAvailableValueForSingleNode() {
        RandomNode.ListNode head = new RandomNode.ListNode(15);
        assertThat(new RandomNode(head).getRandom()).isEqualTo(15);
    }

    @Test
    void shouldReturnValuesFromOriginalListOnly() {
        RandomNode.ListNode head = new RandomNode.ListNode(15);
        head.next = new RandomNode.ListNode(25);
        head.next.next = new RandomNode.ListNode(4);
        RandomNode randomNode = new RandomNode(head);

        for (int i = 0; i < 100; i++) {
            assertThat(randomNode.getRandom()).isIn(15, 25, 4);
        }
    }

    @Test
    void shouldThrowWhenConstructedFromEmptyList() {
        RandomNode randomNode = new RandomNode(null);
        assertThatThrownBy(randomNode::getRandom).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void shouldRunDemonstrationEntryPoint() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            RandomNode.main(new String[0]);
        } finally {
            System.setOut(originalOut);
        }
        assertThat(output.toString()).contains("Random Node : ");
    }
}
