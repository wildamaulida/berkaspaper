package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class FibonacciHeapTest {

    @Test
    void insertsFindsMinimumAndDeletesMinimumUntilEmpty() {
        FibonacciHeap heap = new FibonacciHeap();
        assertThat(heap.empty()).isTrue();
        assertThat(heap.findMin()).isNull();
        assertThat(heap.size()).isZero();
        assertThat(heap.countersRep()).isEmpty();
        heap.deleteMin();
        assertThat(heap.size()).isZero();

        List<Integer> input = List.of(12, 4, 9, 1, 7, 3, 10, 4);
        int inserted = 0;
        int runningMinimum = Integer.MAX_VALUE;
        for (int value : input) {
            heap.insert(value);
            runningMinimum = Math.min(runningMinimum, value);
            inserted++;
            assertThat(heap.findMin().getKey()).isEqualTo(runningMinimum);
            assertThat(heap.size()).isEqualTo(inserted);
            assertThat(heap.size()).isGreaterThanOrEqualTo(1);
            assertThat(heap.empty()).isFalse();
        }

        int[] ranks = heap.countersRep();
        assertThat(Arrays.stream(ranks).sum()).isPositive();
        assertThat(FibonacciHeap.totalLinks()).isGreaterThanOrEqualTo(0);
        assertThat(FibonacciHeap.totalCuts()).isGreaterThanOrEqualTo(0);
        int remaining = input.size();
        for (int value : input.stream().sorted().toList()) {
            assertThat(heap.findMin().getKey()).isEqualTo(value);
            heap.deleteMin();
            assertThat(heap.size()).isEqualTo(--remaining);
        }
        assertThat(heap.empty()).isTrue();
        assertThat(heap.findMin()).isNull();
        assertThat(heap.potential()).isZero();
    }

    @Test
    void meldsHeapsAndDeletesAnAddressableNode() {
        FibonacciHeap first = new FibonacciHeap();
        FibonacciHeap second = new FibonacciHeap(6);
        FibonacciHeap.HeapNode removable = second.insert(11);
        second.insert(2);
        first.insert(8);
        first.meld(second);

        assertThat(first.size()).isEqualTo(4);
        assertThat(first.findMin().getKey()).isEqualTo(2);
        first.deleteMin();
        first.delete(removable);
        assertThat(first.size()).isEqualTo(2);
        assertThat(first.findMin().getKey()).isEqualTo(6);
        assertThat(first.countersRep()).isNotEmpty();

        FibonacciHeap moved = new FibonacciHeap();
        moved.meld(first);
        assertThat(moved.size()).isEqualTo(2);
        assertThat(moved.findMin().getKey()).isEqualTo(6);
        moved.deleteMin();
        assertThat(moved.findMin().getKey()).isEqualTo(8);
        moved.deleteMin();
        assertThat(moved.empty()).isTrue();
    }

    @Test
    void emptyMeldAndSingletonDeletionMaintainState() {
        FibonacciHeap heap = new FibonacciHeap(5);
        FibonacciHeap empty = new FibonacciHeap();
        heap.meld(empty);
        assertThat(heap.size()).isEqualTo(1);
        assertThat(heap.potential()).isEqualTo(1);
        heap.deleteMin();
        assertThat(heap.size()).isZero();
        assertThat(heap.potential()).isZero();
        assertThat(heap.empty()).isTrue();
    }

    @Test
    void deletesAConsolidatedChildAndPreservesSortedExtraction() {
        FibonacciHeap heap = new FibonacciHeap();
        FibonacciHeap.HeapNode[] nodes = new FibonacciHeap.HeapNode[16];
        for (int key = 0; key < nodes.length; key++) {
            nodes[key] = heap.insert(key);
        }
        heap.deleteMin();
        int cutsBefore = FibonacciHeap.totalCuts();

        heap.delete(nodes[15]);

        assertThat(heap.size()).isEqualTo(14);
        assertThat(FibonacciHeap.totalCuts()).isGreaterThan(cutsBefore);
        int expected = 1;
        while (!heap.empty()) {
            assertThat(heap.findMin().getKey()).isEqualTo(expected++);
            heap.deleteMin();
        }
        assertThat(expected).isEqualTo(15);
    }

    @Test
    void deletingANonMinimumRootUpdatesWhichElementIsRemoved() {
        FibonacciHeap heap = new FibonacciHeap();
        FibonacciHeap.HeapNode nonMinimum = heap.insert(5);
        heap.insert(1);

        heap.delete(nonMinimum);

        assertThat(heap.size()).isEqualTo(1);
        assertThat(heap.findMin().getKey()).isEqualTo(1);
    }

    @Test
    void deletingManyConsolidatedNodesLeavesAnEmptyHeap() {
        FibonacciHeap heap = new FibonacciHeap();
        FibonacciHeap.HeapNode[] nodes = new FibonacciHeap.HeapNode[32];
        for (int key = 0; key < nodes.length; key++) {
            nodes[key] = heap.insert(key);
        }
        heap.deleteMin();

        for (int key = 1; key < nodes.length; key++) {
            heap.delete(nodes[key]);
        }

        assertThat(heap.empty()).isTrue();
        assertThat(heap.size()).isZero();
    }

    @Test
    void deletingTwoChildrenExercisesTheMarkedParentCascade() throws ReflectiveOperationException {
        FibonacciHeap heap = new FibonacciHeap();
        FibonacciHeap.HeapNode[] nodes = new FibonacciHeap.HeapNode[32];
        for (int key = 0; key < nodes.length; key++) {
            nodes[key] = heap.insert(key);
        }
        heap.deleteMin();

        Field parentField = FibonacciHeap.HeapNode.class.getDeclaredField("parent");
        Field markedField = FibonacciHeap.HeapNode.class.getDeclaredField("marked");
        parentField.setAccessible(true);
        markedField.setAccessible(true);
        Object selectedParent = null;
        FibonacciHeap.HeapNode firstChild = null;
        FibonacciHeap.HeapNode secondChild = null;
        for (FibonacciHeap.HeapNode candidate : nodes) {
            Object candidateParent = parentField.get(candidate);
            if (candidateParent == null || parentField.get(candidateParent) == null) {
                continue;
            }
            for (FibonacciHeap.HeapNode sibling : nodes) {
                if (sibling != candidate && parentField.get(sibling) == candidateParent) {
                    selectedParent = candidateParent;
                    firstChild = candidate;
                    secondChild = sibling;
                    break;
                }
            }
            if (firstChild != null) {
                break;
            }
        }
        assertThat(firstChild).isNotNull();
        assertThat(secondChild).isNotNull();

        int cutsBefore = FibonacciHeap.totalCuts();
        heap.delete(firstChild);
        assertThat(markedField.getBoolean(selectedParent)).isTrue();
        assertThat(parentField.get(selectedParent)).isNotNull();
        int cutsAfterFirstDelete = FibonacciHeap.totalCuts();

        heap.delete(secondChild);

        assertThat(FibonacciHeap.totalCuts()).isGreaterThan(cutsAfterFirstDelete);
        assertThat(heap.size()).isEqualTo(29);
        assertThat(cutsAfterFirstDelete).isGreaterThan(cutsBefore);
    }
}
