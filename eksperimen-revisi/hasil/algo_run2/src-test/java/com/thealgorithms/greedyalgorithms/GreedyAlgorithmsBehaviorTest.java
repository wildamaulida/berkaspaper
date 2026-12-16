package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class GreedyAlgorithmsBehaviorTest {

    @Test
    void activitySelectionChoosesCompatibleActivitiesInFinishOrder() {
        assertThat(ActivitySelection.activitySelection(new int[] {1, 3, 0, 5, 8, 5}, new int[] {2, 4, 6, 7, 9, 9}))
            .containsExactly(0, 1, 3, 4);
    }

    @Test
    @Tag("suspected-bug")
    void activitySelectionReturnsAnEmptyListForNoActivities() {
        assertThat(ActivitySelection.activitySelection(new int[0], new int[0])).isEmpty();
    }

    @Test
    void bandwidthAllocationUsesBestValuePerUnitAndTakesAFinalFraction() {
        assertThat(BandwidthAllocation.maxValue(10, new int[] {3, 5, 7}, new int[] {10, 20, 30})).isEqualTo(42);
        assertThat(BandwidthAllocation.maxValue(0, new int[] {2}, new int[] {9})).isZero();
        assertThat(BandwidthAllocation.maxValue(5, new int[0], new int[0])).isZero();
    }

    @ParameterizedTest
    @CsvSource({
        "0,0,0,0,0", "0,0,1,1,0", "0,1,0,1,0", "0,1,1,0,1",
        "1,0,0,1,0", "1,0,1,0,1", "1,1,0,0,1", "1,1,1,1,1"
    })
    void binaryAdditionBitOperationsProduceSumAndCarry(char a, char b, char carry, char expectedSum, char expectedCarry) {
        BinaryAddition addition = new BinaryAddition();

        assertThat(addition.sum(a, b, carry)).isEqualTo(expectedSum);
        assertThat(addition.carry(a, b, carry)).isEqualTo(expectedCarry);
    }

    @Test
    void binaryAdditionPadsInputsAndPreservesFinalCarry() {
        BinaryAddition addition = new BinaryAddition();

        assertThat(addition.addBinary("1011", "110")).isEqualTo("10001");
        assertThat(addition.addBinary("0", "0")).isEqualTo("0");
        assertThat(addition.addBinary("111", "1")).isEqualTo("1000");
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -4})
    void coinChangeReturnsNoCoinsForNonPositiveAmounts(int amount) {
        assertThat(CoinChange.coinChangeProblem(amount)).isEmpty();
    }

    @Test
    void coinChangeReturnsGreedyDenominationsInDescendingOrder() {
        assertThat(CoinChange.coinChangeProblem(376)).containsExactly(100, 100, 100, 50, 20, 5, 1);
    }

    @Test
    void digitSeparationPreservesZeroesAndSupportsNegativeAndMinimumLongValues() {
        DigitSeparation separation = new DigitSeparation();

        assertThat(separation.digitSeparationReverseOrder(0)).containsExactly(0L);
        assertThat(separation.digitSeparationReverseOrder(-1205)).containsExactly(5L, 0L, 2L, 1L);
        assertThat(separation.digitSeparationForwardOrder(-1205)).containsExactly(1L, 2L, 0L, 5L);
        assertThat(separation.digitSeparationForwardOrder(Long.MIN_VALUE))
            .containsExactly(9L, 2L, 2L, 3L, 3L, 7L, 2L, 0L, 3L, 6L, 8L, 5L, 4L, 7L, 7L, 5L, 8L, 0L, 8L);
    }

    @Test
    void egyptianFractionBuildsExactUnitFractionSequences() {
        assertThat(EgyptianFraction.getEgyptianFraction(2, 3)).containsExactly("1/2", "1/6");
        assertThat(EgyptianFraction.getEgyptianFraction(3, 10)).containsExactly("1/4", "1/20");
        assertThat(EgyptianFraction.getEgyptianFraction(1, 4)).containsExactly("1/4");
        assertThat(EgyptianFraction.getEgyptianFraction(0, 7)).isEmpty();
    }

    @Test
    void fractionalKnapsackTakesWholeItemsThenTheBestRemainingFraction() {
        assertThat(FractionalKnapsack.fractionalKnapsack(new int[] {10, 20, 30}, new int[] {60, 100, 120}, 50))
            .isEqualTo(240);
        assertThat(FractionalKnapsack.fractionalKnapsack(new int[] {3}, new int[] {10}, 1)).isEqualTo(3);
        assertThat(FractionalKnapsack.fractionalKnapsack(new int[] {3}, new int[] {10}, 0)).isZero();
        assertThat(FractionalKnapsack.fractionalKnapsack(new int[0], new int[0], 10)).isZero();
    }

    @Test
    void galeShapleyProducesStableMatchesWhenAPreferredSuitorDisplacesAnother() {
        Map<String, LinkedList<String>> men = new LinkedHashMap<>();
        men.put("Alex", preferences("W1", "W2"));
        men.put("Blair", preferences("W1", "W2"));
        Map<String, LinkedList<String>> women = new HashMap<>();
        women.put("W1", preferences("Blair", "Alex"));
        women.put("W2", preferences("Alex", "Blair"));

        assertThat(GaleShapley.stableMatch(women, men))
            .containsExactlyInAnyOrderEntriesOf(Map.of("W1", "Blair", "W2", "Alex"));
    }

    @Test
    void galeShapleyKeepsTheCurrentFianceWhenAProposalIsLessPreferred() {
        Map<String, LinkedList<String>> men = new LinkedHashMap<>();
        men.put("Blair", preferences("W1", "W2"));
        men.put("Alex", preferences("W1", "W2"));
        Map<String, LinkedList<String>> women = new HashMap<>();
        women.put("W1", preferences("Blair", "Alex"));
        women.put("W2", preferences("Alex", "Blair"));

        assertThat(GaleShapley.stableMatch(women, men))
            .containsExactlyInAnyOrderEntriesOf(Map.of("W1", "Blair", "W2", "Alex"));
    }

    @Test
    void galeShapleyLeavesMenWithNoPreferencesUnmatched() {
        Map<String, LinkedList<String>> men = new HashMap<>();
        men.put("Alex", new LinkedList<>());
        men.put("Blair", null);

        assertThat(GaleShapley.stableMatch(new HashMap<>(), men)).isEmpty();
    }

    @Test
    void galeShapleyKeepsAnExistingEngagementWhenTheWomanHasNoPreferenceList() {
        Map<String, LinkedList<String>> men = new LinkedHashMap<>();
        men.put("Alex", preferences("W1"));
        men.put("Blair", preferences("W1"));

        assertThat(GaleShapley.stableMatch(new HashMap<>(), men)).containsEntry("W1", "Alex");
    }

    @Test
    void jobSequencingPlacesProfitableJobsInLatestAvailableSlots() {
        ArrayList<JobSequencing.Job> jobs = new ArrayList<>(List.of(
            new JobSequencing.Job('a', 2, 100),
            new JobSequencing.Job('c', 2, 27),
            new JobSequencing.Job('d', 1, 25),
            new JobSequencing.Job('b', 1, 19),
            new JobSequencing.Job('e', 3, 15)));

        assertThat(JobSequencing.findJobSequence(jobs, jobs.size())).isEqualTo("Job Sequence: c -> a -> e");
    }

    @Test
    void jobProfitComparisonSortsHigherProfitsFirst() {
        JobSequencing.Job highProfit = new JobSequencing.Job('h', 1, 50);
        JobSequencing.Job lowProfit = new JobSequencing.Job('l', 1, 25);

        assertThat(highProfit.compareTo(lowProfit)).isNegative();
        assertThat(lowProfit.compareTo(highProfit)).isPositive();
        assertThat(highProfit.compareTo(new JobSequencing.Job('x', 1, 50))).isZero();
    }

    @Test
    void kCentersReturnsZeroWhenEveryPointAlreadyHasTheSameLocation() {
        assertThat(KCenters.findKCenters(lineDistances(3, 3, 3, 3), 2)).isZero();
    }

    @Test
    @Tag("suspected-bug")
    void kCentersReturnsTheRadiusForSeveralGreedyCenterChoices() {
        assertThat(KCenters.findKCenters(lineDistances(0, 2, 5, 9), 4)).isZero();
    }

    @Test
    @Tag("suspected-bug")
    void oneKCenterIncludesTheInitialCentersZeroDistanceInItsRadius() {
        assertThat(KCenters.findKCenters(lineDistances(0, 2, 5, 9), 1)).isEqualTo(9);
    }

    @Test
    @Tag("suspected-bug")
    void multipleKCentersExcludeAlreadySelectedCentersFromTheRadius() {
        assertThat(KCenters.findKCenters(lineDistances(0, 2, 5, 9), 2)).isEqualTo(4);
    }

    @Test
    void mergeIntervalsSortsAndMergesOverlappingOrTouchingIntervals() {
        int[][] merged = MergeIntervals.merge(new int[][] {{8, 10}, {1, 3}, {2, 6}, {6, 7}, {15, 18}});

        assertThat(Arrays.deepToString(merged)).isEqualTo("[[1, 7], [8, 10], [15, 18]]");
        assertThat(MergeIntervals.merge(new int[0][])).isEmpty();
        assertThat(Arrays.deepToString(MergeIntervals.merge(new int[][] {{4, 5}}))).isEqualTo("[[4, 5]]");
    }

    @Test
    void minimizingLatenessSchedulesByDeadlineAndReportsEachJobState() {
        MinimizingLateness.Job first = MinimizingLateness.Job.of("first", 3, 4);
        MinimizingLateness.Job second = MinimizingLateness.Job.of("second", 2, 2);
        MinimizingLateness.Job third = MinimizingLateness.Job.of("third", 1, 6);
        MinimizingLateness.Job[] jobs = {first, second, third};

        MinimizingLateness.calculateLateness(jobs);

        assertThat(jobs).containsExactly(second, first, third);
        assertThat(second.toString()).isEqualTo("second, startTime: 0, endTime: 2, lateness: 0");
        assertThat(first.toString()).isEqualTo("first, startTime: 2, endTime: 5, lateness: 1");
        assertThat(third.toString()).isEqualTo("third, startTime: 5, endTime: 6, lateness: 0");
    }

    @Test
    void minimumWaitingTimeReturnsExactTotalAndSortsQueries() {
        int[] queries = {3, 2, 1};

        assertThat(MinimumWaitingTime.minimumWaitingTime(queries)).isEqualTo(4);
        assertThat(queries).containsExactly(1, 2, 3);
        assertThat(MinimumWaitingTime.minimumWaitingTime(new int[0])).isZero();
        assertThat(MinimumWaitingTime.minimumWaitingTime(new int[] {7})).isZero();
        assertThat(MinimumWaitingTime.minimumWaitingTime(new int[] {5, 1})).isEqualTo(1);
    }

    @Test
    void optimalFileMergingAccumulatesTheCostsOfTheSmallestPairMerges() {
        assertThat(OptimalFileMerging.minMergeCost(new int[] {4, 3, 2, 6})).isEqualTo(29);
        assertThat(OptimalFileMerging.minMergeCost(new int[0])).isZero();
        assertThat(OptimalFileMerging.minMergeCost(new int[] {7})).isZero();
    }

    @Test
    void stockProfitUsesOneBuyAndOneLaterSellAndHandlesNoProfitBoundaries() {
        assertThat(StockProfitCalculator.maxProfit(new int[] {7, 1, 5, 3, 6, 4})).isEqualTo(5);
        assertThat(StockProfitCalculator.maxProfit(new int[] {9, 7, 4, 2})).isZero();
        assertThat(StockProfitCalculator.maxProfit(new int[] {8})).isZero();
        assertThat(StockProfitCalculator.maxProfit(new int[0])).isZero();
        assertThat(StockProfitCalculator.maxProfit(null)).isZero();
    }

    private static LinkedList<String> preferences(String... names) {
        return new LinkedList<>(Arrays.asList(names));
    }

    private static int[][] lineDistances(int... points) {
        int[][] distances = new int[points.length][points.length];
        for (int i = 0; i < points.length; i++) {
            for (int j = 0; j < points.length; j++) {
                distances[i][j] = Math.abs(points[i] - points[j]);
            }
        }
        return distances;
    }
}
