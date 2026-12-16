package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class HierholzerEulerianPathTest {
    @Test
    void returnsEulerianTrailAndCircuitUsingEveryEdge() {
        HierholzerEulerianPath.Graph trailGraph = new HierholzerEulerianPath.Graph(3);
        trailGraph.addEdge(0, 1);
        trailGraph.addEdge(1, 0);
        trailGraph.addEdge(0, 2);
        List<Integer> trail = new HierholzerEulerianPath(trailGraph).findEulerianPath();
        assertThat(trail).containsExactly(0, 1, 0, 2);

        HierholzerEulerianPath.Graph circuitGraph = new HierholzerEulerianPath.Graph(3);
        circuitGraph.addEdge(0, 1);
        circuitGraph.addEdge(1, 2);
        circuitGraph.addEdge(2, 0);
        assertThat(new HierholzerEulerianPath(circuitGraph).findEulerianPath())
            .containsExactly(0, 1, 2, 0);
        assertThat(trailGraph.getEdges(0)).containsExactly(1, 2);
    }

    @Test
    void returnsEmptyForDisconnectedOrInvalidDegreeGraphsAndSingletonWhenEdgeless() {
        assertThat(new HierholzerEulerianPath(new HierholzerEulerianPath.Graph(0)).findEulerianPath()).isEmpty();
        assertThat(new HierholzerEulerianPath(new HierholzerEulerianPath.Graph(2)).findEulerianPath())
            .containsExactly(0);

        HierholzerEulerianPath.Graph disconnected = new HierholzerEulerianPath.Graph(4);
        disconnected.addEdge(0, 1);
        disconnected.addEdge(2, 3);
        assertThat(new HierholzerEulerianPath(disconnected).findEulerianPath()).isEmpty();

        HierholzerEulerianPath.Graph invalidDegree = new HierholzerEulerianPath.Graph(3);
        invalidDegree.addEdge(0, 1);
        invalidDegree.addEdge(0, 2);
        assertThat(new HierholzerEulerianPath(invalidDegree).findEulerianPath()).isEmpty();
    }
}
