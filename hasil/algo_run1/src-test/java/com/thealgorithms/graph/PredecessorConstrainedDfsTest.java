package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PredecessorConstrainedDfsTest {
    @Test
    void emitsSkipThenVisitsChildAfterItsParents() {
        Map<String, List<String>> successors = new LinkedHashMap<>();
        successors.put("A", List.of("C", "B"));
        successors.put("B", List.of("C"));
        successors.put("C", List.of());

        List<PredecessorConstrainedDfs.TraversalEvent<String>> events =
            PredecessorConstrainedDfs.dfsRecursiveOrder(successors, "A");
        assertThat(events).containsExactly(
            PredecessorConstrainedDfs.TraversalEvent.visit("A", 0),
            PredecessorConstrainedDfs.TraversalEvent.skip("C", "⛔ Skipping C: not all parents are visited yet."),
            PredecessorConstrainedDfs.TraversalEvent.visit("B", 1),
            PredecessorConstrainedDfs.TraversalEvent.visit("C", 2));
        assertThat(events.get(1).isSkip()).isTrue();
        assertThat(events.get(3).isVisit()).isTrue();
        assertThat(events.get(0).toString()).isEqualTo("VISIT(A, order=0)");
    }

    @Test
    void supportsExplicitPredecessorsAndMissingStarts() {
        Map<String, List<String>> successors = Map.of("A", List.of("B"), "B", List.of());
        assertThat(PredecessorConstrainedDfs.dfsRecursiveOrder(successors, Map.of("B", List.of()), "A"))
            .containsExactly(PredecessorConstrainedDfs.TraversalEvent.visit("A", 0),
                PredecessorConstrainedDfs.TraversalEvent.visit("B", 1));
        assertThat(PredecessorConstrainedDfs.dfsRecursiveOrder(successors, "absent")).isEmpty();
        assertThat(PredecessorConstrainedDfs.dfsRecursiveOrder(successors, (String) null)).isEmpty();
    }

    @Test
    void rejectsNullMaps() {
        assertThatIllegalArgumentException()
            .isThrownBy(() -> PredecessorConstrainedDfs.dfsRecursiveOrder(null, "A"));
        assertThatIllegalArgumentException()
            .isThrownBy(() -> PredecessorConstrainedDfs.dfsRecursiveOrder(Map.of(), null, "A"));
    }
}
