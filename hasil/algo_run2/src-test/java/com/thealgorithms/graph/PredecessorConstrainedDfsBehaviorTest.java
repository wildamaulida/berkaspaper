package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PredecessorConstrainedDfsBehaviorTest {

    @Test
    void defersChildUntilAllParentsHaveBeenVisited() {
        Map<String, List<String>> successors = Map.of("a", List.of("c", "b"), "b", List.of("c"), "c", List.of());

        assertThat(PredecessorConstrainedDfs.dfsRecursiveOrder(successors, "a"))
            .extracting(PredecessorConstrainedDfs.TraversalEvent::toString)
            .containsExactly(
                "VISIT(a, order=0)",
                "SKIP(c, ⛔ Skipping c: not all parents are visited yet.)",
                "VISIT(b, order=1)",
                "VISIT(c, order=2)");
    }

    @Test
    void handlesMissingAndNullStartsAndExplicitPredecessors() {
        assertThat(PredecessorConstrainedDfs.dfsRecursiveOrder(Map.of("a", List.of()), "missing")).isEmpty();
        assertThat(PredecessorConstrainedDfs.dfsRecursiveOrder(Map.of("a", List.of()), (String) null)).isEmpty();
        assertThatThrownBy(() -> PredecessorConstrainedDfs.dfsRecursiveOrder(null, "a"))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> PredecessorConstrainedDfs.dfsRecursiveOrder(Map.of(), (Map<String, List<String>>) null, "a"))
            .isInstanceOf(IllegalArgumentException.class);

        assertThat(PredecessorConstrainedDfs.dfsRecursiveOrder(
                Map.of("a", List.of("b"), "b", List.of()), Map.of("b", List.of("a")), "a"))
            .extracting(PredecessorConstrainedDfs.TraversalEvent::node)
            .containsExactly("a", "b");
    }

    @Test
    void visitsAStartFoundOnlyAsANeighborAndDistinguishesVisitAndSkipEvents() {
        var events = PredecessorConstrainedDfs.dfsRecursiveOrder(Map.of("parent", List.of("child")), "child");

        assertThat(events).hasSize(1);
        assertThat(events.getFirst().node()).isEqualTo("child");
        assertThat(events.getFirst().isVisit()).isTrue();
        assertThat(events.getFirst().isSkip()).isFalse();

        var skipped = PredecessorConstrainedDfs.TraversalEvent.skip("child", "waiting");
        assertThat(skipped.isSkip()).isTrue();
        assertThat(skipped.isVisit()).isFalse();
    }
}
