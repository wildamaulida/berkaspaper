package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(3)
class PredecessorConstrainedDfsTest {
    @Test
    void recordsEarlySkipThenVisitsChildAfterItsOtherParent() {
        Map<String, List<String>> successors = Map.of(
            "root", List.of("left", "right"),
            "left", List.of("join"),
            "right", List.of("join"),
            "join", List.of());
        List<PredecessorConstrainedDfs.TraversalEvent<String>> events =
            PredecessorConstrainedDfs.dfsRecursiveOrder(successors, "root");

        assertThat(events).extracting(PredecessorConstrainedDfs.TraversalEvent::toString)
            .containsExactly(
                "VISIT(root, order=0)",
                "VISIT(left, order=1)",
                "SKIP(join, ⛔ Skipping join: not all parents are visited yet.)",
                "VISIT(right, order=2)",
                "VISIT(join, order=3)");
        assertThat(events.get(2).isSkip()).isTrue();
        assertThat(events.get(3).isVisit()).isTrue();
    }

    @Test
    void handlesMissingAndNullStartsAndExplicitPredecessors() {
        assertThat(PredecessorConstrainedDfs.dfsRecursiveOrder(Map.of(), "missing")).isEmpty();
        assertThat(PredecessorConstrainedDfs.dfsRecursiveOrder(Map.of(), (String) null)).isEmpty();
        assertThat(PredecessorConstrainedDfs.dfsRecursiveOrder(
            Map.of("a", List.of("b"), "b", List.of()),
            Map.of("a", List.of(), "b", List.of("a")),
            "a")).extracting(PredecessorConstrainedDfs.TraversalEvent::node)
            .containsExactly("a", "b");
        assertThatIllegalArgumentException().isThrownBy(
            () -> PredecessorConstrainedDfs.dfsRecursiveOrder(null, "a"))
            .withMessage("successors must not be null");
    }

    @Test
    void traversalEventFactoriesAndNullContractsAreExact() {
        var visit = PredecessorConstrainedDfs.TraversalEvent.visit("node", 4);
        var skip = PredecessorConstrainedDfs.TraversalEvent.skip("node", "blocked");
        assertThat(visit).isEqualTo(new PredecessorConstrainedDfs.TraversalEvent<>("node", 4, null));
        assertThat(visit.toString()).isEqualTo("VISIT(node, order=4)");
        assertThat(skip.toString()).isEqualTo("SKIP(node, blocked)");
        assertThatThrownBy(() ->
            new PredecessorConstrainedDfs.TraversalEvent<>(null, 0, null))
            .isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> PredecessorConstrainedDfs.TraversalEvent.skip("node", null))
            .isInstanceOf(NullPointerException.class);
    }
}
