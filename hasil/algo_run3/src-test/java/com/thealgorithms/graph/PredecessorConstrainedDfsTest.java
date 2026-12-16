package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PredecessorConstrainedDfsTest {
    @Test
    void defersChildUntilAllItsParentsWereVisited() {
        Map<String, List<String>> successors = Map.of(
            "root", List.of("left", "right"),
            "left", List.of("join"),
            "right", List.of("join"),
            "join", List.of());
        List<PredecessorConstrainedDfs.TraversalEvent<String>> events =
            PredecessorConstrainedDfs.dfsRecursiveOrder(successors, "root");

        assertThat(events.stream().filter(PredecessorConstrainedDfs.TraversalEvent::isVisit)
            .map(PredecessorConstrainedDfs.TraversalEvent::node).toList())
            .containsExactly("root", "left", "right", "join");
        assertThat(events.stream().filter(PredecessorConstrainedDfs.TraversalEvent::isSkip)
            .map(PredecessorConstrainedDfs.TraversalEvent::node).toList()).containsExactly("join");
        assertThat(events.getFirst().order()).isZero();
        assertThat(events).isUnmodifiable();
    }

    @Test
    void handlesExplicitPredecessorsNullAndMissingStart() {
        assertThat(PredecessorConstrainedDfs.dfsRecursiveOrder(Map.of(), "absent")).isEmpty();
        assertThat(PredecessorConstrainedDfs.dfsRecursiveOrder(Map.of(), (String) null)).isEmpty();
        assertThatThrownBy(() -> PredecessorConstrainedDfs.dfsRecursiveOrder(null, "x"))
            .isInstanceOf(IllegalArgumentException.class);
        assertThat(PredecessorConstrainedDfs.dfsRecursiveOrder(
            Map.of("a", List.of("b")), Map.of("a", List.of(), "b", List.of("a")), "a"))
            .extracting(PredecessorConstrainedDfs.TraversalEvent::node).containsExactly("a", "b");
    }
}
