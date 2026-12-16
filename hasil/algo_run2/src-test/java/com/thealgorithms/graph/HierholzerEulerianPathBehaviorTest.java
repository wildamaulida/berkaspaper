package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class HierholzerEulerianPathBehaviorTest {

    @Test
    void returnsDirectedEulerTrailAndCircuit() {
        HierholzerEulerianPath.Graph trail = new HierholzerEulerianPath.Graph(3);
        trail.addEdge(0, 1);
        trail.addEdge(1, 0);
        trail.addEdge(0, 2);
        assertThat(new HierholzerEulerianPath(trail).findEulerianPath()).containsExactly(0, 1, 0, 2);

        HierholzerEulerianPath.Graph cycle = new HierholzerEulerianPath.Graph(2);
        cycle.addEdge(0, 1);
        cycle.addEdge(1, 0);
        assertThat(new HierholzerEulerianPath(cycle).findEulerianPath()).containsExactly(0, 1, 0);
    }

    @Test
    void handlesEmptyEdgelessDisconnectedAndDegreeInvalidGraphs() {
        assertThat(new HierholzerEulerianPath(new HierholzerEulerianPath.Graph(0)).findEulerianPath()).isEmpty();
        assertThat(new HierholzerEulerianPath(new HierholzerEulerianPath.Graph(2)).findEulerianPath()).containsExactly(0);

        HierholzerEulerianPath.Graph disconnected = new HierholzerEulerianPath.Graph(4);
        disconnected.addEdge(0, 1);
        disconnected.addEdge(1, 0);
        disconnected.addEdge(2, 3);
        disconnected.addEdge(3, 2);
        assertThat(new HierholzerEulerianPath(disconnected).findEulerianPath()).isEmpty();

        HierholzerEulerianPath.Graph multipleStarts = new HierholzerEulerianPath.Graph(4);
        multipleStarts.addEdge(0, 1);
        multipleStarts.addEdge(2, 3);
        assertThat(new HierholzerEulerianPath(multipleStarts).findEulerianPath()).isEmpty();

        HierholzerEulerianPath.Graph invalidDegrees = new HierholzerEulerianPath.Graph(3);
        invalidDegrees.addEdge(0, 1);
        invalidDegrees.addEdge(0, 2);
        assertThat(new HierholzerEulerianPath(invalidDegrees).findEulerianPath()).isEmpty();
    }
}
