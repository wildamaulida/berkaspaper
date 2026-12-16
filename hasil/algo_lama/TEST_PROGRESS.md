# TEST_PROGRESS

## Batch 9 - com.thealgorithms.datastructures.queues

- Status: COMPLETED WITH SUSPECTED-BUG CONTRACTS
- Source classes: 11 (every source file read before test authoring)
- Mirrored JUnit 6 / AssertJ test classes: 11
- Test methods: 27 authored; 25 executed, 2 `suspected-bug` contracts excluded by the existing Surefire configuration
- Maven run (`mvn test jacoco:report checkstyle:check`): 421 tests, 0 failures, 0 errors, 0 skipped
- JaCoCo queues package: instructions 1,683/1,700 (99.00%), branches 161/166 (96.99%), lines 394/400 (98.50%), methods 78/79 (98.73%), classes 14/14 (100%; includes nested deque/linked queue nodes and iterator)
- Checkstyle: 0 violations
- Tests use JDK ArrayDeque, LinkedList, and PriorityQueue reference models; cover exact exception contracts, captured/restored `Deque.main` output, latch-coordinated blocking without sleeps, and deterministic `TokenBucket` refill control through `lastRefill` reflection.
- Suspected production bugs characterized without source changes:
  - `QueueByTwoStacks.toString` drains elements from `enqueueStk` and formats the pending elements in reverse order.
  - `CircularQueue.deleteQueue` nulls the backing array, so a later enqueue on the same instance throws `NullPointerException` (reuse contract is tagged as suspected-bug).
- No `src/main` sources or build configuration were modified.

## Batch 8 - com.thealgorithms.backtracking

- Status: COMPLETED WITH SUSPECTED-BUG CONTRACTS
- Source classes: 19 (every source file read before test authoring)
- Mirrored JUnit 6 / AssertJ test classes: 19
- Test methods: 42 total; 37 executed, 5 `suspected-bug` contracts excluded by the existing Surefire configuration
- Maven run (`mvn test jacoco:report checkstyle:check`): 396 tests, 0 failures, 0 errors, 0 skipped
- JaCoCo backtracking package: instructions 2,422/2,903 (83.43%), branches 321/422 (76.07%), lines 394/474 (83.12%), methods 61/72 (84.72%), classes 20/20 (100%; includes package-private `Node`)
- Checkstyle: 0 violations
- Tests cover known solution counts, validate returned paths/boards/combinations, assert uniqueness, include deterministic seeded small cases, use `@Timeout` for recursive algorithms, and verify exact exception types/messages.
- Suspected production/documentation bugs characterized without source changes:
  - `AllPathsFromSourceToTarget.allPathsFromSourceToTarget` keeps paths in a static list, so later calls include paths from earlier calls.
  - `CombinationSum` returns duplicate combinations when candidate values repeat.
  - `CrosswordSolver.solveCrossword` reports success once the grid has no blanks even if required words remain unplaced.
  - `KnightsTour.solve` does not mark its starting square, allowing the reported tour to revisit it and omit another square.
  - `SudokuSolver.solveSudoku` returns true for a completed board that violates Sudoku constraints.
  - `RatInAMaze`'s documented sample includes `DDRDRR`, which is not a valid route in its stated maze; the implementation returns the single valid route `DRDDRR`.
- No `src/main` sources or build configuration were modified.

## Batch 7 - com.thealgorithms.stacks

- Status: COMPLETED WITH SUSPECTED-BUG CONTRACTS
- Source classes: 25 (all source files read before test authoring)
- Mirrored JUnit 6 / AssertJ test classes: 25
- Test methods: 55 total; 48 executed, 7 `suspected-bug` contracts excluded by the existing Surefire configuration
- Maven run (`mvn test jacoco:report checkstyle:check`): 359 tests, 0 failures, 0 errors, 0 skipped
- JaCoCo stacks package: instructions 2,454/2,485 (98.75%), branches 315/334 (94.31%), lines 454/463 (98.06%), methods 70/71 (98.59%), classes 25/25 (100%)
- Checkstyle: 0 violations
- Tests include canonical and brute-force comparisons, empty/single/sorted/negative/radix-boundary cases, exact exception contracts, scanner-tokenized postfix input, and captured/restored `System.out` for `MaximumMinimumWindow.main`.
- Suspected production bugs characterized without source changes:
  - `CelebrityFinder.findCelebrity` throws `EmptyStackException` for an empty party rather than returning `-1`.
  - `GreatestElementConstantTime` and `SmallestElementConstantTime` lose the tracked extremum after popping one of duplicate extrema.
  - `InfixToPostfix` and `InfixToPrefix` do not convert chained exponentiation with standard right associativity.
  - `MaximumMinimumWindow.calculateMaxOfMin` returns zero for negative-only window minima; its `main` also throws `AssertionError` because it compares an `n`-element expected array with the `n+1`-element result.
  - `SortStack.sortStack` throws `NullPointerException` for a null element instead of the documented `IllegalArgumentException`.
- No `src/main` sources or build configuration were modified.

## Batch 6 - com.thealgorithms.graph

- Status: COMPLETED WITH SUSPECTED-BUG CHARACTERIZATION
- Source classes: 19 (all source files read before test authoring)
- Mirrored test classes: 19, including coverage of the public nested `Graph`, `Edge`,
  `Result`, and `TraversalEvent` types and indirect exercises of private helper classes
- Test methods: 52 total; 51 executed and 1 `suspected-bug` contract excluded by Surefire
- Maven run (`mvn test jacoco:report checkstyle:check`): 311 tests, 0 failures, 0 errors,
  0 skipped
- JaCoCo graph package: instructions 5,587/5,870 (95.18%), branches 750/864 (86.81%),
  lines 1,133/1,205 (94.02%), methods 101/103 (98.06%)
- Checkstyle: 0 violations
- Tests cover canonical, empty/singleton, disconnected, self-loop, parallel-edge, and
  zero/negative-weight cases where supported, plus seeded reference comparisons for max
  flow, matching, assignment, min-cut, SCCs, TSP, and 0-1 BFS.
- Suspected bug characterized without production changes:
  - `TarjanBridges.findBridges` reports parallel edges between two vertices as bridges because
    its DFS ignores every edge back to the parent vertex. The failing regression contract is
    tagged `suspected-bug` and excluded by the existing Surefire configuration.
- No `src/main` sources or build configuration were modified.

## Batch 3 - com.thealgorithms.conversions

- Status: COMPLETED WITH SUSPECTED-BUG CONTRACTS
- Source classes: 35 (all source files read before test authoring)
- Mirrored test classes: 35
- Test methods: 75 total; 72 executed and 3 `suspected-bug` contracts excluded by Surefire
- Maven run (`mvn test jacoco:report checkstyle:check`): 166 tests, 0 failures, 0 errors, 0 skipped
- JaCoCo conversions package: instructions 5,446/6,240 (87.28%), branches 443/574 (77.18%), lines 905/977 (92.63%), methods 125/129 (96.90%)
- Checkstyle: 0 violations
- Main-method stream handling: captured and restored `System.in` and `System.out` in a `finally` block
- Suspected bugs characterized without production changes:
  - `AnyBaseToDecimal.convertToDecimal` accepts radix 1 for the digit `0`, despite its documented invalid-radix exception contract.
  - `IPv6Converter.ipv6ToIpv4` rejects the mapped address emitted by `ipv4ToIpv6`; the JDK resolves that mapped literal as a 4-byte `Inet4Address`.
  - `RgbHsvConversion.hsvToRgb` accepts `NaN` hue despite the documented 0 to 360 range.
- Surefire continues excluding `suspected-bug` tests via the existing `excludedGroups` setting.
- No production sources or build configuration were modified.

## Batch 4 - com.thealgorithms.datastructures.heaps

- Status: COMPLETED WITH PRODUCTION-BUG CHARACTERIZATIONS
- Source classes: 13 (all source files read before test authoring)
- Mirrored test classes: 13
- Test methods: 46
- Maven run (`mvn test jacoco:report checkstyle:check`): 232 tests, 4 failures, 0 errors, 0 skipped; all four failures characterize heap-package bugs
- JaCoCo heaps package: instructions 3,087/3,294 (93.72%), branches 303/352 (86.08%), lines 640/691 (92.62%), methods 124/130 (95.38%)
- Checkstyle: 0 violations
- Tests cover PriorityQueue-model behavior, nested Fibonacci heap nodes, constructor and capacity boundaries, exact exception messages, empty-heap behavior, and printing.
- Production bugs characterized without `src/main` changes:
  - `KthElementFinder.findKthSmallest` comparator subtraction overflows for extreme `int` values.
  - `MedianFinder` max-heap comparator subtraction and even-count median addition overflow for extreme `int` values.
  - `MinPriorityQueue.heapSort` stops early because its loop bound shrinks while deleting.
- The requested Maven command stopped at test failures; `mvn jacoco:report` and `mvn checkstyle:check` were run separately and succeeded.
- No production sources or build configuration were modified.

## Batch 1 - com.thealgorithms.datastructures.lists

- Status: COMPLETED WITH PRODUCTION-BUG CHARACTERIZATIONS
- Source classes: 23
- Mirrored test classes: 23
- Batch test methods: 53
- Maven run: 67 tests, 4 failures, 0 errors, 0 skipped, 34.185 s
- JaCoCo lists package: instructions 2925/3941 (74.22%), branches 365/512 (71.29%), lines 819/1069 (76.61%), methods 135/156 (86.54%), classes 39/39 (100%)
- Checkstyle: 0 violations
- Production bugs characterized (no src/main edits):
  - MergeSortedSinglyLinkedList mutates/reuses input nodes despite Javadoc stating it does not modify inputs.
  - LinkOperations state desynchronizes from DoublyLinkedList after insertHead/insertTail, causing loss of the first inserted head.
- Remaining failures: 4 (2 mirrored contract tests for each bug pair).

## Batch 2 - com.thealgorithms.divideandconquer

- Status: COMPLETED WITH PRODUCTION-BUG CHARACTERIZATIONS
- Source classes: 7
- Mirrored test classes: 7
- Test invocations: 29 (27 executed; 2 suspected-bug contract tests excluded by Surefire)
- Maven run (`mvn test jacoco:report checkstyle:check`): 94 tests, 0 failures, 0 errors, 0 skipped
- JaCoCo divideandconquer package: instructions 1946/1980 (98.28%), branches 155/164 (94.51%), lines 330/336 (98.21%), methods 38/39 (97.44%), classes 10/10 (100%)
- Checkstyle: 0 violations
- Production bugs characterized (no src/main edits):
  - MedianOfTwoSortedArrays documents rejecting unsorted inputs but returns a median (2.0 for [3, 1] and []) instead.
  - MedianOfTwoSortedArrays averages two `int` partition values before conversion, overflowing for extreme values (returns -1.0 for two `Integer.MAX_VALUE` values).

## Batch 5 - com.thealgorithms.geometry

- Status: COMPLETED WITH SUSPECTED-BUG CONTRACTS
- Source classes: 11 (all source files read before test authoring)
- Mirrored test classes: 11 (including `BentleyOttmann.Segment` and `WusLine.Pixel`)
- Test methods: 32 total; 27 executed and 5 `suspected-bug` contracts excluded by Surefire
- Maven run (`mvn test jacoco:report checkstyle:check`): 260 tests, 0 failures, 0 errors, 0 skipped
- JaCoCo geometry package: instructions 3,027/3,273 (92.48%), branches 263/340 (77.35%), lines 491/532 (92.29%), methods 61/63 (96.83%), classes 18/18 (100%)
- Checkstyle: 0 violations
- Tests cover analytic distances/intersections, epsilon `1e-9`, raster paths, collinear/duplicate/degenerate geometry, endpoint boundaries, CW/CCW orientation, nulls, and reachable exceptions.
- Suspected bugs characterized without production changes:
  - `BentleyOttmann.findIntersections` reports both overlap boundaries for partially overlapping segments, despite its documented overlap behavior.
  - `ConvexHull.convexHullBruteForce` omits a square's upper-left hull vertex on a boundary/interior/duplicate input.
  - `GrahamScan` throws `EmptyStackException` for a square with interior/duplicate points and retains the wrong endpoint for all-collinear input.
  - `WusLine.drawLine` emits an extra adjacent pixel for a zero-length segment.
- No `src/main` sources or build configuration were modified.

## Langkah 0 - Inventaris class

| Class | File sumber | File test | Status | Test terakhir | Keputusan |
|---|---|---|---|---|---|
| AllPathsFromSourceToTarget | src/main/java/com/thealgorithms/backtracking/AllPathsFromSourceToTarget.java | src/test/java/com/thealgorithms/backtracking/AllPathsFromSourceToTargetTest.java | Selesai | Batch 8 | Uji path, keunikan, kasus seeded, dan akumulasi state statis |
| ArrayCombination | src/main/java/com/thealgorithms/backtracking/ArrayCombination.java | src/test/java/com/thealgorithms/backtracking/ArrayCombinationTest.java | Selesai | Batch 8 | Jumlah binomial, validasi setiap kombinasi, seeded cases, exact exceptions |
| Combination | src/main/java/com/thealgorithms/backtracking/Combination.java | src/test/java/com/thealgorithms/backtracking/CombinationTest.java | Selesai | Batch 8 | Kombinasi unik, input tak berubah, dan exact exception |
| CombinationSum | src/main/java/com/thealgorithms/backtracking/CombinationSum.java | src/test/java/com/thealgorithms/backtracking/CombinationSumTest.java | Selesai | Batch 8 | Solusi kanonis, seeded differential, duplikat kandidat |
| CrosswordSolver | src/main/java/com/thealgorithms/backtracking/CrosswordSolver.java | src/test/java/com/thealgorithms/backtracking/CrosswordSolverTest.java | Selesai | Batch 8 | Penempatan, rollback, dan kontrak kata yang belum terpasang |
| FloodFill | src/main/java/com/thealgorithms/backtracking/FloodFill.java | src/test/java/com/thealgorithms/backtracking/FloodFillTest.java | Selesai | Batch 8 | Konektivitas 8 arah, no-op, batas, dan akses pixel |
| KnightsTour | src/main/java/com/thealgorithms/backtracking/KnightsTour.java | src/test/java/com/thealgorithms/backtracking/KnightsTourTest.java | Selesai | Batch 8 | Inisialisasi papan dan kontrak validitas setiap langkah tour |
| MazeRecursion | src/main/java/com/thealgorithms/backtracking/MazeRecursion.java | src/test/java/com/thealgorithms/backtracking/MazeRecursionTest.java | Selesai | Batch 8 | Dua strategi, rute, kegagalan, dan exact validation exceptions |
| MColoring | src/main/java/com/thealgorithms/backtracking/MColoring.java | src/test/java/com/thealgorithms/backtracking/MColoringTest.java | Selesai | Batch 8 | Path, triangle, disconnected graph, dan single vertex |
| NQueens | src/main/java/com/thealgorithms/backtracking/NQueens.java | src/test/java/com/thealgorithms/backtracking/NQueensTest.java | Selesai | Batch 8 | Counts n=0..5 dan validasi/keunikan setiap papan |
| ParenthesesGenerator | src/main/java/com/thealgorithms/backtracking/ParenthesesGenerator.java | src/test/java/com/thealgorithms/backtracking/ParenthesesGeneratorTest.java | Selesai | Batch 8 | Counts Catalan, keseimbangan, keunikan, exact exception |
| Permutation | src/main/java/com/thealgorithms/backtracking/Permutation.java | src/test/java/com/thealgorithms/backtracking/PermutationTest.java | Selesai | Batch 8 | Factorial counts, validasi multiset, input tak berubah |
| PowerSum | src/main/java/com/thealgorithms/backtracking/PowerSum.java | src/test/java/com/thealgorithms/backtracking/PowerSumTest.java | Selesai | Batch 8 | Counts known untuk pangkat unik dan zero conventions |
| RatInAMaze | src/main/java/com/thealgorithms/backtracking/RatInAMaze.java | src/test/java/com/thealgorithms/backtracking/RatInAMazeTest.java | Selesai | Batch 8 | Path count, validasi tiap langkah, blocked/trivial, exact exceptions |
| SubsequenceFinder | src/main/java/com/thealgorithms/backtracking/SubsequenceFinder.java | src/test/java/com/thealgorithms/backtracking/SubsequenceFinderTest.java | Selesai | Batch 8 | Delapan subsequence unik, urutan, dan input kosong |
| SudokuSolver | src/main/java/com/thealgorithms/backtracking/SudokuSolver.java | src/test/java/com/thealgorithms/backtracking/SudokuSolverTest.java | Selesai | Batch 8 | Solusi divalidasi per baris/kolom/box, clues, invalid/unsolvable |
| UniquePermutation | src/main/java/com/thealgorithms/backtracking/UniquePermutation.java | src/test/java/com/thealgorithms/backtracking/UniquePermutationTest.java | Selesai | Batch 8 | Counts unik untuk karakter berulang, input null/kosong |
| WordPatternMatcher | src/main/java/com/thealgorithms/backtracking/WordPatternMatcher.java | src/test/java/com/thealgorithms/backtracking/WordPatternMatcherTest.java | Selesai | Batch 8 | Mapping bijektif, ketidakcocokan, backtracking, empty cases |
| WordSearch | src/main/java/com/thealgorithms/backtracking/WordSearch.java | src/test/java/com/thealgorithms/backtracking/WordSearchTest.java | Selesai | Batch 8 | Contoh known, no cell reuse, serta pemulihan papan |
| BcdConversion | src/main/java/com/thealgorithms/bitmanipulation/BcdConversion.java | src/test/java/com/thealgorithms/bitmanipulation/BcdConversionTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| BinaryPalindromeCheck | src/main/java/com/thealgorithms/bitmanipulation/BinaryPalindromeCheck.java | src/test/java/com/thealgorithms/bitmanipulation/BinaryPalindromeCheckTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| BitRotate | src/main/java/com/thealgorithms/bitmanipulation/BitRotate.java | src/test/java/com/thealgorithms/bitmanipulation/BitRotateTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| BitSwap | src/main/java/com/thealgorithms/bitmanipulation/BitSwap.java | src/test/java/com/thealgorithms/bitmanipulation/BitSwapTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| BitwiseGCD | src/main/java/com/thealgorithms/bitmanipulation/BitwiseGCD.java | src/test/java/com/thealgorithms/bitmanipulation/BitwiseGCDTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| BooleanAlgebraGates | src/main/java/com/thealgorithms/bitmanipulation/BooleanAlgebraGates.java | src/test/java/com/thealgorithms/bitmanipulation/BooleanAlgebraGatesTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| ClearLeftmostSetBit | src/main/java/com/thealgorithms/bitmanipulation/ClearLeftmostSetBit.java | src/test/java/com/thealgorithms/bitmanipulation/ClearLeftmostSetBitTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| CountBitsFlip | src/main/java/com/thealgorithms/bitmanipulation/CountBitsFlip.java | src/test/java/com/thealgorithms/bitmanipulation/CountBitsFlipTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| CountLeadingZeros | src/main/java/com/thealgorithms/bitmanipulation/CountLeadingZeros.java | src/test/java/com/thealgorithms/bitmanipulation/CountLeadingZerosTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| CountSetBits | src/main/java/com/thealgorithms/bitmanipulation/CountSetBits.java | src/test/java/com/thealgorithms/bitmanipulation/CountSetBitsTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| FindNthBit | src/main/java/com/thealgorithms/bitmanipulation/FindNthBit.java | src/test/java/com/thealgorithms/bitmanipulation/FindNthBitTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| FirstDifferentBit | src/main/java/com/thealgorithms/bitmanipulation/FirstDifferentBit.java | src/test/java/com/thealgorithms/bitmanipulation/FirstDifferentBitTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| GenerateSubsets | src/main/java/com/thealgorithms/bitmanipulation/GenerateSubsets.java | src/test/java/com/thealgorithms/bitmanipulation/GenerateSubsetsTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| GrayCodeConversion | src/main/java/com/thealgorithms/bitmanipulation/GrayCodeConversion.java | src/test/java/com/thealgorithms/bitmanipulation/GrayCodeConversionTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| HammingDistance | src/main/java/com/thealgorithms/bitmanipulation/HammingDistance.java | src/test/java/com/thealgorithms/bitmanipulation/HammingDistanceTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| HigherLowerPowerOfTwo | src/main/java/com/thealgorithms/bitmanipulation/HigherLowerPowerOfTwo.java | src/test/java/com/thealgorithms/bitmanipulation/HigherLowerPowerOfTwoTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| HighestSetBit | src/main/java/com/thealgorithms/bitmanipulation/HighestSetBit.java | src/test/java/com/thealgorithms/bitmanipulation/HighestSetBitTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| IndexOfRightMostSetBit | src/main/java/com/thealgorithms/bitmanipulation/IndexOfRightMostSetBit.java | src/test/java/com/thealgorithms/bitmanipulation/IndexOfRightMostSetBitTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| IsEven | src/main/java/com/thealgorithms/bitmanipulation/IsEven.java | src/test/java/com/thealgorithms/bitmanipulation/IsEvenTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| IsPowerTwo | src/main/java/com/thealgorithms/bitmanipulation/IsPowerTwo.java | src/test/java/com/thealgorithms/bitmanipulation/IsPowerTwoTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| LowestSetBit | src/main/java/com/thealgorithms/bitmanipulation/LowestSetBit.java | src/test/java/com/thealgorithms/bitmanipulation/LowestSetBitTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| ModuloPowerOfTwo | src/main/java/com/thealgorithms/bitmanipulation/ModuloPowerOfTwo.java | src/test/java/com/thealgorithms/bitmanipulation/ModuloPowerOfTwoTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| NextHigherSameBitCount | src/main/java/com/thealgorithms/bitmanipulation/NextHigherSameBitCount.java | src/test/java/com/thealgorithms/bitmanipulation/NextHigherSameBitCountTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| NonRepeatingNumberFinder | src/main/java/com/thealgorithms/bitmanipulation/NonRepeatingNumberFinder.java | src/test/java/com/thealgorithms/bitmanipulation/NonRepeatingNumberFinderTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| NumberAppearingOddTimes | src/main/java/com/thealgorithms/bitmanipulation/NumberAppearingOddTimes.java | src/test/java/com/thealgorithms/bitmanipulation/NumberAppearingOddTimesTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| NumbersDifferentSigns | src/main/java/com/thealgorithms/bitmanipulation/NumbersDifferentSigns.java | src/test/java/com/thealgorithms/bitmanipulation/NumbersDifferentSignsTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| OneBitDifference | src/main/java/com/thealgorithms/bitmanipulation/OneBitDifference.java | src/test/java/com/thealgorithms/bitmanipulation/OneBitDifferenceTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| OnesComplement | src/main/java/com/thealgorithms/bitmanipulation/OnesComplement.java | src/test/java/com/thealgorithms/bitmanipulation/OnesComplementTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| ParityCheck | src/main/java/com/thealgorithms/bitmanipulation/ParityCheck.java | src/test/java/com/thealgorithms/bitmanipulation/ParityCheckTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| ReverseBits | src/main/java/com/thealgorithms/bitmanipulation/ReverseBits.java | src/test/java/com/thealgorithms/bitmanipulation/ReverseBitsTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| SingleBitOperations | src/main/java/com/thealgorithms/bitmanipulation/SingleBitOperations.java | src/test/java/com/thealgorithms/bitmanipulation/SingleBitOperationsTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| SingleElement | src/main/java/com/thealgorithms/bitmanipulation/SingleElement.java | src/test/java/com/thealgorithms/bitmanipulation/SingleElementTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| SwapAdjacentBits | src/main/java/com/thealgorithms/bitmanipulation/SwapAdjacentBits.java | src/test/java/com/thealgorithms/bitmanipulation/SwapAdjacentBitsTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| TwosComplement | src/main/java/com/thealgorithms/bitmanipulation/TwosComplement.java | src/test/java/com/thealgorithms/bitmanipulation/TwosComplementTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| Xs3Conversion | src/main/java/com/thealgorithms/bitmanipulation/Xs3Conversion.java | src/test/java/com/thealgorithms/bitmanipulation/Xs3ConversionTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| AffineConverter | src/main/java/com/thealgorithms/conversions/AffineConverter.java | src/test/java/com/thealgorithms/conversions/AffineConverterTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| AnyBaseToAnyBase | src/main/java/com/thealgorithms/conversions/AnyBaseToAnyBase.java | src/test/java/com/thealgorithms/conversions/AnyBaseToAnyBaseTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| AnyBaseToDecimal | src/main/java/com/thealgorithms/conversions/AnyBaseToDecimal.java | src/test/java/com/thealgorithms/conversions/AnyBaseToDecimalTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| AnytoAny | src/main/java/com/thealgorithms/conversions/AnytoAny.java | src/test/java/com/thealgorithms/conversions/AnytoAnyTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| Base64 | src/main/java/com/thealgorithms/conversions/Base64.java | src/test/java/com/thealgorithms/conversions/Base64Test.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| BinaryToDecimal | src/main/java/com/thealgorithms/conversions/BinaryToDecimal.java | src/test/java/com/thealgorithms/conversions/BinaryToDecimalTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| BinaryToHexadecimal | src/main/java/com/thealgorithms/conversions/BinaryToHexadecimal.java | src/test/java/com/thealgorithms/conversions/BinaryToHexadecimalTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| BinaryToOctal | src/main/java/com/thealgorithms/conversions/BinaryToOctal.java | src/test/java/com/thealgorithms/conversions/BinaryToOctalTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| CoordinateConverter | src/main/java/com/thealgorithms/conversions/CoordinateConverter.java | src/test/java/com/thealgorithms/conversions/CoordinateConverterTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| DecimalToAnyBase | src/main/java/com/thealgorithms/conversions/DecimalToAnyBase.java | src/test/java/com/thealgorithms/conversions/DecimalToAnyBaseTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| DecimalToBinary | src/main/java/com/thealgorithms/conversions/DecimalToBinary.java | src/test/java/com/thealgorithms/conversions/DecimalToBinaryTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| DecimalToHexadecimal | src/main/java/com/thealgorithms/conversions/DecimalToHexadecimal.java | src/test/java/com/thealgorithms/conversions/DecimalToHexadecimalTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| DecimalToOctal | src/main/java/com/thealgorithms/conversions/DecimalToOctal.java | src/test/java/com/thealgorithms/conversions/DecimalToOctalTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| EndianConverter | src/main/java/com/thealgorithms/conversions/EndianConverter.java | src/test/java/com/thealgorithms/conversions/EndianConverterTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| HexaDecimalToBinary | src/main/java/com/thealgorithms/conversions/HexaDecimalToBinary.java | src/test/java/com/thealgorithms/conversions/HexaDecimalToBinaryTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| HexaDecimalToDecimal | src/main/java/com/thealgorithms/conversions/HexaDecimalToDecimal.java | src/test/java/com/thealgorithms/conversions/HexaDecimalToDecimalTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| HexToOct | src/main/java/com/thealgorithms/conversions/HexToOct.java | src/test/java/com/thealgorithms/conversions/HexToOctTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| IntegerToEnglish | src/main/java/com/thealgorithms/conversions/IntegerToEnglish.java | src/test/java/com/thealgorithms/conversions/IntegerToEnglishTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| IntegerToRoman | src/main/java/com/thealgorithms/conversions/IntegerToRoman.java | src/test/java/com/thealgorithms/conversions/IntegerToRomanTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| IPConverter | src/main/java/com/thealgorithms/conversions/IPConverter.java | src/test/java/com/thealgorithms/conversions/IPConverterTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| IPv6Converter | src/main/java/com/thealgorithms/conversions/IPv6Converter.java | src/test/java/com/thealgorithms/conversions/IPv6ConverterTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| MorseCodeConverter | src/main/java/com/thealgorithms/conversions/MorseCodeConverter.java | src/test/java/com/thealgorithms/conversions/MorseCodeConverterTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| NumberToWords | src/main/java/com/thealgorithms/conversions/NumberToWords.java | src/test/java/com/thealgorithms/conversions/NumberToWordsTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| OctalToBinary | src/main/java/com/thealgorithms/conversions/OctalToBinary.java | src/test/java/com/thealgorithms/conversions/OctalToBinaryTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| OctalToDecimal | src/main/java/com/thealgorithms/conversions/OctalToDecimal.java | src/test/java/com/thealgorithms/conversions/OctalToDecimalTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| OctalToHexadecimal | src/main/java/com/thealgorithms/conversions/OctalToHexadecimal.java | src/test/java/com/thealgorithms/conversions/OctalToHexadecimalTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| PhoneticAlphabetConverter | src/main/java/com/thealgorithms/conversions/PhoneticAlphabetConverter.java | src/test/java/com/thealgorithms/conversions/PhoneticAlphabetConverterTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| RgbHsvConversion | src/main/java/com/thealgorithms/conversions/RgbHsvConversion.java | src/test/java/com/thealgorithms/conversions/RgbHsvConversionTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| RomanToInteger | src/main/java/com/thealgorithms/conversions/RomanToInteger.java | src/test/java/com/thealgorithms/conversions/RomanToIntegerTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| TemperatureConverter | src/main/java/com/thealgorithms/conversions/TemperatureConverter.java | src/test/java/com/thealgorithms/conversions/TemperatureConverterTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| TimeConverter | src/main/java/com/thealgorithms/conversions/TimeConverter.java | src/test/java/com/thealgorithms/conversions/TimeConverterTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| TurkishToLatinConversion | src/main/java/com/thealgorithms/conversions/TurkishToLatinConversion.java | src/test/java/com/thealgorithms/conversions/TurkishToLatinConversionTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| UnitConversions | src/main/java/com/thealgorithms/conversions/UnitConversions.java | src/test/java/com/thealgorithms/conversions/UnitConversionsTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| UnitsConverter | src/main/java/com/thealgorithms/conversions/UnitsConverter.java | src/test/java/com/thealgorithms/conversions/UnitsConverterTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| WordsToNumber | src/main/java/com/thealgorithms/conversions/WordsToNumber.java | src/test/java/com/thealgorithms/conversions/WordsToNumberTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| EmptyHeapException | src/main/java/com/thealgorithms/datastructures/heaps/EmptyHeapException.java | src/test/java/com/thealgorithms/datastructures/heaps/EmptyHeapExceptionTest.java | Selesai | 2026-12-10 | 1 test: message/cause constructors |
| FibonacciHeap | src/main/java/com/thealgorithms/datastructures/heaps/FibonacciHeap.java | src/test/java/com/thealgorithms/datastructures/heaps/FibonacciHeapTest.java | Selesai | 2026-12-10 | 4 tests: model extraction, nested node delete, meld, counters |
| GenericHeap | src/main/java/com/thealgorithms/datastructures/heaps/GenericHeap.java | src/test/java/com/thealgorithms/datastructures/heaps/GenericHeapTest.java | Selesai | 2026-12-10 | 4 tests: PriorityQueue model, updates, boundaries |
| Heap | src/main/java/com/thealgorithms/datastructures/heaps/Heap.java | src/test/java/com/thealgorithms/datastructures/heaps/HeapTest.java | Selesai | 2026-12-10 | 1 test: common min/max heap contract |
| HeapElement | src/main/java/com/thealgorithms/datastructures/heaps/HeapElement.java | src/test/java/com/thealgorithms/datastructures/heaps/HeapElementTest.java | Selesai | 2026-12-10 | 3 tests: constructors, equality/hash/string, null info |
| IndexedPriorityQueue | src/main/java/com/thealgorithms/datastructures/heaps/IndexedPriorityQueue.java | src/test/java/com/thealgorithms/datastructures/heaps/IndexedPriorityQueueTest.java | Selesai | 2026-12-10 | 5 tests: model operations, key updates, identity handles, validation |
| KthElementFinder | src/main/java/com/thealgorithms/datastructures/heaps/KthElementFinder.java | src/test/java/com/thealgorithms/datastructures/heaps/KthElementFinderTest.java | Bug production | 2026-12-10 | 3 tests; 1 failure: smallest-value comparator overflows on integer extremes |
| LeftistHeap | src/main/java/com/thealgorithms/datastructures/heaps/LeftistHeap.java | src/test/java/com/thealgorithms/datastructures/heaps/LeftistHeapTest.java | Selesai | 2026-12-10 | 3 tests: model extraction, merge, clear/empty |
| MaxHeap | src/main/java/com/thealgorithms/datastructures/heaps/MaxHeap.java | src/test/java/com/thealgorithms/datastructures/heaps/MaxHeapTest.java | Selesai | 2026-12-10 | 4 tests: model heapify/extraction, deletion, boundaries |
| MedianFinder | src/main/java/com/thealgorithms/datastructures/heaps/MedianFinder.java | src/test/java/com/thealgorithms/datastructures/heaps/MedianFinderTest.java | Bug production | 2026-12-10 | 3 tests; 2 failures: comparator and average overflow at integer extremes |
| MergeKSortedArrays | src/main/java/com/thealgorithms/datastructures/heaps/MergeKSortedArrays.java | src/test/java/com/thealgorithms/datastructures/heaps/MergeKSortedArraysTest.java | Selesai | 2026-12-10 | 4 tests: merge order, duplicates, empty/null boundaries |
| MinHeap | src/main/java/com/thealgorithms/datastructures/heaps/MinHeap.java | src/test/java/com/thealgorithms/datastructures/heaps/MinHeapTest.java | Selesai | 2026-12-10 | 7 tests: model extraction, heapify, deletion, exact errors |
| MinPriorityQueue | src/main/java/com/thealgorithms/datastructures/heaps/MinPriorityQueue.java | src/test/java/com/thealgorithms/datastructures/heaps/MinPriorityQueueTest.java | Bug production | 2026-12-10 | 4 tests; 1 failure: heapSort leaves values because deletion loop stops early |
| CircleLinkedList | src/main/java/com/thealgorithms/datastructures/lists/CircleLinkedList.java | src/test/java/com/thealgorithms/datastructures/lists/CircleLinkedListTest.java | Selesai | 2026-12-10 | 2 test: append/remove and boundary/null |
| CircularDoublyLinkedList | src/main/java/com/thealgorithms/datastructures/lists/CircularDoublyLinkedList.java | src/test/java/com/thealgorithms/datastructures/lists/CircularDoublyLinkedListTest.java | Selesai | 2026-12-10 | 2 test: append/remove and boundary/null |
| CountSinglyLinkedListRecursion | src/main/java/com/thealgorithms/datastructures/lists/CountSinglyLinkedListRecursion.java | src/test/java/com/thealgorithms/datastructures/lists/CountSinglyLinkedListRecursionTest.java | Selesai | 2026-12-10 | 2 test: recursive count and mutations |
| CreateAndDetectLoop | src/main/java/com/thealgorithms/datastructures/lists/CreateAndDetectLoop.java | src/test/java/com/thealgorithms/datastructures/lists/CreateAndDetectLoopTest.java | Selesai | 2026-12-10 | 2 test: loop detection and invalid positions |
| CursorLinkedList | src/main/java/com/thealgorithms/datastructures/lists/CursorLinkedList.java | src/test/java/com/thealgorithms/datastructures/lists/CursorLinkedListTest.java | Selesai | 2026-12-10 | 2 test: append/index/remove and null handling |
| DoublyLinkedList | src/main/java/com/thealgorithms/datastructures/lists/DoublyLinkedList.java | src/test/java/com/thealgorithms/datastructures/lists/DoublyLinkedListTest.java | Bug produksi diduga | 2026-12-10 | 4 test; 2 karakterisasi gagal untuk desinkronisasi LinkOperations |
| FlattenMultilevelLinkedList | src/main/java/com/thealgorithms/datastructures/lists/FlattenMultilevelLinkedList.java | src/test/java/com/thealgorithms/datastructures/lists/FlattenMultilevelLinkedListTest.java | Selesai | 2026-12-10 | 2 test: empty/single and multilevel flatten |
| MergeKSortedLinkedList | src/main/java/com/thealgorithms/datastructures/lists/MergeKSortedLinkedList.java | src/test/java/com/thealgorithms/datastructures/lists/MergeKSortedLinkedListTest.java | Selesai | 2026-12-10 | 2 test: merge and empty/null |
| MergeSortedArrayList | src/main/java/com/thealgorithms/datastructures/lists/MergeSortedArrayList.java | src/test/java/com/thealgorithms/datastructures/lists/MergeSortedArrayListTest.java | Selesai | 2026-12-10 | 3 test: merge/model, empty/duplicates, null |
| MergeSortedSinglyLinkedList | src/main/java/com/thealgorithms/datastructures/lists/MergeSortedSinglyLinkedList.java | src/test/java/com/thealgorithms/datastructures/lists/MergeSortedSinglyLinkedListTest.java | Bug produksi diduga | 2026-12-10 | 4 test; 2 karakterisasi gagal untuk mutasi input |
| MiddleOfLinkedList | src/main/java/com/thealgorithms/datastructures/lists/MiddleOfLinkedList.java | src/test/java/com/thealgorithms/datastructures/lists/MiddleOfLinkedListTest.java | Selesai | 2026-12-10 | 2 test: odd/even and no mutation |
| PalindromeSinglyLinkedList | src/main/java/com/thealgorithms/datastructures/lists/PalindromeSinglyLinkedList.java | src/test/java/com/thealgorithms/datastructures/lists/PalindromeSinglyLinkedListTest.java | Selesai | 2026-12-10 | 2 test: iterable/optimized and boundaries |
| QuickSortLinkedList | src/main/java/com/thealgorithms/datastructures/lists/QuickSortLinkedList.java | src/test/java/com/thealgorithms/datastructures/lists/QuickSortLinkedListTest.java | Selesai | 2026-12-10 | 2 test: populated and empty/single |
| RandomNode | src/main/java/com/thealgorithms/datastructures/lists/RandomNode.java | src/test/java/com/thealgorithms/datastructures/lists/RandomNodeTest.java | Selesai | 2026-12-10 | 3 test: single/multiple/empty |
| ReverseKGroup | src/main/java/com/thealgorithms/datastructures/lists/ReverseKGroup.java | src/test/java/com/thealgorithms/datastructures/lists/ReverseKGroupTest.java | Selesai | 2026-12-10 | 2 test: groups and boundaries |
| RotateSinglyLinkedLists | src/main/java/com/thealgorithms/datastructures/lists/RotateSinglyLinkedLists.java | src/test/java/com/thealgorithms/datastructures/lists/RotateSinglyLinkedListsTest.java | Selesai | 2026-12-10 | 2 test: normal/oversized and boundaries |
| SearchSinglyLinkedListRecursion | src/main/java/com/thealgorithms/datastructures/lists/SearchSinglyLinkedListRecursion.java | src/test/java/com/thealgorithms/datastructures/lists/SearchSinglyLinkedListRecursionTest.java | Selesai | 2026-12-10 | 2 test: recursive search and empty |
| SelfOrganizingLinkedList | src/main/java/com/thealgorithms/datastructures/lists/SelfOrganizingLinkedList.java | src/test/java/com/thealgorithms/datastructures/lists/SelfOrganizingLinkedListTest.java | Selesai | 2026-12-10 | 2 test: move-to-front and null/empty |
| SinglyLinkedList | src/main/java/com/thealgorithms/datastructures/lists/SinglyLinkedList.java | src/test/java/com/thealgorithms/datastructures/lists/SinglyLinkedListTest.java | Selesai | 2026-12-10 | 4 test: operations, delete/iterator, loop/duplicates, reverse |
| SinglyLinkedListNode | src/main/java/com/thealgorithms/datastructures/lists/SinglyLinkedListNode.java | src/test/java/com/thealgorithms/datastructures/lists/SinglyLinkedListNodeTest.java | Selesai | 2026-12-10 | 1 test: constructor state |
| SkipList | src/main/java/com/thealgorithms/datastructures/lists/SkipList.java | src/test/java/com/thealgorithms/datastructures/lists/SkipListTest.java | Selesai | 2026-12-10 | 2 test: CRUD/get and null/probability |
| SortedLinkedList | src/main/java/com/thealgorithms/datastructures/lists/SortedLinkedList.java | src/test/java/com/thealgorithms/datastructures/lists/SortedLinkedListTest.java | Selesai | 2026-12-10 | 2 test: sorted mutations and boundaries |
| TortoiseHareAlgo | src/main/java/com/thealgorithms/datastructures/lists/TortoiseHareAlgo.java | src/test/java/com/thealgorithms/datastructures/lists/TortoiseHareAlgoTest.java | Selesai | 2026-12-10 | 2 test: empty/populated and odd/single |
| CircularQueue | src/main/java/com/thealgorithms/datastructures/queues/CircularQueue.java | src/test/java/com/thealgorithms/datastructures/queues/CircularQueueTest.java | Bug produksi diduga | 2026-12-10 | 4 test; deleteQueue leaves instance unusable after clearing |
| Deque | src/main/java/com/thealgorithms/datastructures/queues/Deque.java | src/test/java/com/thealgorithms/datastructures/queues/DequeTest.java | Selesai | 2026-12-10 | 2 test: ArrayDeque model, empty exceptions, main stream |
| GenericArrayListQueue | src/main/java/com/thealgorithms/datastructures/queues/GenericArrayListQueue.java | src/test/java/com/thealgorithms/datastructures/queues/GenericArrayListQueueTest.java | Selesai | 2026-12-10 | 2 test: LinkedList model and null elements |
| LinkedQueue | src/main/java/com/thealgorithms/datastructures/queues/LinkedQueue.java | src/test/java/com/thealgorithms/datastructures/queues/LinkedQueueTest.java | Selesai | 2026-12-10 | 2 test: LinkedList model, nested node/iterator, exact boundaries |
| PriorityQueues | src/main/java/com/thealgorithms/datastructures/queues/PriorityQueues.java | src/test/java/com/thealgorithms/datastructures/queues/PriorityQueuesTest.java | Selesai | 2026-12-10 | 2 test: reverse PriorityQueue model, capacity and empty behavior |
| Queue | src/main/java/com/thealgorithms/datastructures/queues/Queue.java | src/test/java/com/thealgorithms/datastructures/queues/QueueTest.java | Selesai | 2026-12-10 | 2 test: ArrayDeque model, wraparound, exact exceptions |
| QueueByTwoStacks | src/main/java/com/thealgorithms/datastructures/queues/QueueByTwoStacks.java | src/test/java/com/thealgorithms/datastructures/queues/QueueByTwoStacksTest.java | Bug produksi diduga | 2026-12-10 | 3 test; toString drains/reverses pending elements |
| ReverseQueueRecursion | src/main/java/com/thealgorithms/datastructures/queues/ReverseQueueRecursion.java | src/test/java/com/thealgorithms/datastructures/queues/ReverseQueueRecursionTest.java | Selesai | 2026-12-10 | 2 test: LinkedList reversal and null/empty boundaries |
| SlidingWindowMaximum | src/main/java/com/thealgorithms/datastructures/queues/SlidingWindowMaximum.java | src/test/java/com/thealgorithms/datastructures/queues/SlidingWindowMaximumTest.java | Selesai | 2026-12-10 | 2 test: PriorityQueue oracle, negative/extreme values and widths |
| ThreadSafeQueue | src/main/java/com/thealgorithms/datastructures/queues/ThreadSafeQueue.java | src/test/java/com/thealgorithms/datastructures/queues/ThreadSafeQueueTest.java | Selesai | 2026-12-10 | 4 test: ArrayDeque model, latch-coordinated producer/consumer, exact validation |
| TokenBucket | src/main/java/com/thealgorithms/datastructures/queues/TokenBucket.java | src/test/java/com/thealgorithms/datastructures/queues/TokenBucketTest.java | Selesai | 2026-12-10 | 2 test: initial allowance and deterministic reflected-time refill |
| BinaryExponentiation | src/main/java/com/thealgorithms/divideandconquer/BinaryExponentiation.java | src/test/java/com/thealgorithms/divideandconquer/BinaryExponentiationTest.java | Selesai | 2026-12-10 | 7 tests: recursive/iterative parity, repeated-multiplication oracle, zero/overflow boundaries |
| ClosestPair | src/main/java/com/thealgorithms/divideandconquer/ClosestPair.java | src/test/java/com/thealgorithms/divideandconquer/ClosestPairTest.java | Selesai | 2026-12-10 | 4 tests: axis partition/sort, brute-force oracle, small arrays, captured main output |
| CountingInversions | src/main/java/com/thealgorithms/divideandconquer/CountingInversions.java | src/test/java/com/thealgorithms/divideandconquer/CountingInversionsTest.java | Selesai | 2026-12-10 | 3 tests: quadratic oracle, empty input, null exception |
| MedianOfTwoSortedArrays | src/main/java/com/thealgorithms/divideandconquer/MedianOfTwoSortedArrays.java | src/test/java/com/thealgorithms/divideandconquer/MedianOfTwoSortedArraysTest.java | Selesai | 2026-12-10 | 7 test cases: merged-array oracle, boundaries, null exception, paired current-behavior and suspected-bug contract cases |
| SkylineAlgorithm | src/main/java/com/thealgorithms/divideandconquer/SkylineAlgorithm.java | src/test/java/com/thealgorithms/divideandconquer/SkylineAlgorithmTest.java | Selesai | 2026-12-10 | 3 tests: nondominated-point oracle, singleton/dominance boundaries, comparator |
| StrassenMatrixMultiplication | src/main/java/com/thealgorithms/divideandconquer/StrassenMatrixMultiplication.java | src/test/java/com/thealgorithms/divideandconquer/StrassenMatrixMultiplicationTest.java | Selesai | 2026-12-10 | 3 tests: naive multiplication oracle and matrix helper operations |
| TilingProblem | src/main/java/com/thealgorithms/divideandconquer/TilingProblem.java | src/test/java/com/thealgorithms/divideandconquer/TilingProblemTest.java | Selesai | 2026-12-10 | 2 tests: board tiling invariants across sizes/corners and 1x1 boundary |
| BentleyOttmann | src/main/java/com/thealgorithms/geometry/BentleyOttmann.java | src/test/java/com/thealgorithms/geometry/BentleyOttmannTest.java | Selesai | 2026-12-10 | Intersections, segment geometry, nulls; one suspected overlap-contract bug |
| BresenhamLine | src/main/java/com/thealgorithms/geometry/BresenhamLine.java | src/test/java/com/thealgorithms/geometry/BresenhamLineTest.java | Selesai | 2026-12-10 | Octants, reversed endpoints, axes and point boundary |
| ConvexHull | src/main/java/com/thealgorithms/geometry/ConvexHull.java | src/test/java/com/thealgorithms/geometry/ConvexHullTest.java | Selesai | 2026-12-10 | Recursive and brute-force hulls, collinear/duplicate/null inputs; brute-force bug contract |
| DDALine | src/main/java/com/thealgorithms/geometry/DDALine.java | src/test/java/com/thealgorithms/geometry/DDALineTest.java | Selesai | 2026-12-10 | Rounded line coordinates and zero-length boundary |
| GrahamScan | src/main/java/com/thealgorithms/geometry/GrahamScan.java | src/test/java/com/thealgorithms/geometry/GrahamScanTest.java | Selesai | 2026-12-10 | Hull, duplicate/collinear/singleton inputs and constructor exceptions; suspected hull bugs |
| Haversine | src/main/java/com/thealgorithms/geometry/Haversine.java | src/test/java/com/thealgorithms/geometry/HaversineTest.java | Selesai | 2026-12-10 | Known equatorial/antipodal distances, symmetry, poles and non-finite inputs |
| LineIntersection | src/main/java/com/thealgorithms/geometry/LineIntersection.java | src/test/java/com/thealgorithms/geometry/LineIntersectionTest.java | Selesai | 2026-12-10 | Crossing, fractional, endpoint, collinear, disjoint and null cases |
| MidpointCircle | src/main/java/com/thealgorithms/geometry/MidpointCircle.java | src/test/java/com/thealgorithms/geometry/MidpointCircleTest.java | Selesai | 2026-12-10 | Zero radius, octant symmetry, and duplicate pixels |
| MidpointEllipse | src/main/java/com/thealgorithms/geometry/MidpointEllipse.java | src/test/java/com/thealgorithms/geometry/MidpointEllipseTest.java | Selesai | 2026-12-10 | Point, degenerate axes and bounded symmetric ellipse |
| Point | src/main/java/com/thealgorithms/geometry/Point.java | src/test/java/com/thealgorithms/geometry/PointTest.java | Selesai | 2026-12-10 | Ordering, string form, CW/CCW/collinear orientation and polar comparator |
| WusLine | src/main/java/com/thealgorithms/geometry/WusLine.java | src/test/java/com/thealgorithms/geometry/WusLineTest.java | Selesai | 2026-12-10 | Pixel intensity clamp, horizontal/vertical/reversed/steep/zero lines; zero-length bug contract |
| AccountMerge | src/main/java/com/thealgorithms/graph/AccountMerge.java | src/test/java/com/thealgorithms/graph/AccountMergeTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| BronKerbosch | src/main/java/com/thealgorithms/graph/BronKerbosch.java | src/test/java/com/thealgorithms/graph/BronKerboschTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| ConstrainedShortestPath | src/main/java/com/thealgorithms/graph/ConstrainedShortestPath.java | src/test/java/com/thealgorithms/graph/ConstrainedShortestPathTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| Dinic | src/main/java/com/thealgorithms/graph/Dinic.java | src/test/java/com/thealgorithms/graph/DinicTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| Edmonds | src/main/java/com/thealgorithms/graph/Edmonds.java | src/test/java/com/thealgorithms/graph/EdmondsTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| EdmondsKarp | src/main/java/com/thealgorithms/graph/EdmondsKarp.java | src/test/java/com/thealgorithms/graph/EdmondsKarpTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| GomoryHuTree | src/main/java/com/thealgorithms/graph/GomoryHuTree.java | src/test/java/com/thealgorithms/graph/GomoryHuTreeTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| HierholzerAlgorithm | src/main/java/com/thealgorithms/graph/HierholzerAlgorithm.java | src/test/java/com/thealgorithms/graph/HierholzerAlgorithmTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| HierholzerEulerianPath | src/main/java/com/thealgorithms/graph/HierholzerEulerianPath.java | src/test/java/com/thealgorithms/graph/HierholzerEulerianPathTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| HopcroftKarp | src/main/java/com/thealgorithms/graph/HopcroftKarp.java | src/test/java/com/thealgorithms/graph/HopcroftKarpTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| HungarianAlgorithm | src/main/java/com/thealgorithms/graph/HungarianAlgorithm.java | src/test/java/com/thealgorithms/graph/HungarianAlgorithmTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| PredecessorConstrainedDfs | src/main/java/com/thealgorithms/graph/PredecessorConstrainedDfs.java | src/test/java/com/thealgorithms/graph/PredecessorConstrainedDfsTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| PushRelabel | src/main/java/com/thealgorithms/graph/PushRelabel.java | src/test/java/com/thealgorithms/graph/PushRelabelTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| StoerWagner | src/main/java/com/thealgorithms/graph/StoerWagner.java | src/test/java/com/thealgorithms/graph/StoerWagnerTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| StronglyConnectedComponentOptimized | src/main/java/com/thealgorithms/graph/StronglyConnectedComponentOptimized.java | src/test/java/com/thealgorithms/graph/StronglyConnectedComponentOptimizedTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| TarjanBridges | src/main/java/com/thealgorithms/graph/TarjanBridges.java | src/test/java/com/thealgorithms/graph/TarjanBridgesTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| TravelingSalesman | src/main/java/com/thealgorithms/graph/TravelingSalesman.java | src/test/java/com/thealgorithms/graph/TravelingSalesmanTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| YensKShortestPaths | src/main/java/com/thealgorithms/graph/YensKShortestPaths.java | src/test/java/com/thealgorithms/graph/YensKShortestPathsTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| ZeroOneBfs | src/main/java/com/thealgorithms/graph/ZeroOneBfs.java | src/test/java/com/thealgorithms/graph/ZeroOneBfsTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| ActivitySelection | src/main/java/com/thealgorithms/greedyalgorithms/ActivitySelection.java | src/test/java/com/thealgorithms/greedyalgorithms/ActivitySelectionTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| BandwidthAllocation | src/main/java/com/thealgorithms/greedyalgorithms/BandwidthAllocation.java | src/test/java/com/thealgorithms/greedyalgorithms/BandwidthAllocationTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| BinaryAddition | src/main/java/com/thealgorithms/greedyalgorithms/BinaryAddition.java | src/test/java/com/thealgorithms/greedyalgorithms/BinaryAdditionTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| CoinChange | src/main/java/com/thealgorithms/greedyalgorithms/CoinChange.java | src/test/java/com/thealgorithms/greedyalgorithms/CoinChangeTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| DigitSeparation | src/main/java/com/thealgorithms/greedyalgorithms/DigitSeparation.java | src/test/java/com/thealgorithms/greedyalgorithms/DigitSeparationTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| EgyptianFraction | src/main/java/com/thealgorithms/greedyalgorithms/EgyptianFraction.java | src/test/java/com/thealgorithms/greedyalgorithms/EgyptianFractionTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| FractionalKnapsack | src/main/java/com/thealgorithms/greedyalgorithms/FractionalKnapsack.java | src/test/java/com/thealgorithms/greedyalgorithms/FractionalKnapsackTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| GaleShapley | src/main/java/com/thealgorithms/greedyalgorithms/GaleShapley.java | src/test/java/com/thealgorithms/greedyalgorithms/GaleShapleyTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| JobSequencing | src/main/java/com/thealgorithms/greedyalgorithms/JobSequencing.java | src/test/java/com/thealgorithms/greedyalgorithms/JobSequencingTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| KCenters | src/main/java/com/thealgorithms/greedyalgorithms/KCenters.java | src/test/java/com/thealgorithms/greedyalgorithms/KCentersTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| MergeIntervals | src/main/java/com/thealgorithms/greedyalgorithms/MergeIntervals.java | src/test/java/com/thealgorithms/greedyalgorithms/MergeIntervalsTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| MinimizingLateness | src/main/java/com/thealgorithms/greedyalgorithms/MinimizingLateness.java | src/test/java/com/thealgorithms/greedyalgorithms/MinimizingLatenessTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| MinimumWaitingTime | src/main/java/com/thealgorithms/greedyalgorithms/MinimumWaitingTime.java | src/test/java/com/thealgorithms/greedyalgorithms/MinimumWaitingTimeTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| OptimalFileMerging | src/main/java/com/thealgorithms/greedyalgorithms/OptimalFileMerging.java | src/test/java/com/thealgorithms/greedyalgorithms/OptimalFileMergingTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| StockProfitCalculator | src/main/java/com/thealgorithms/greedyalgorithms/StockProfitCalculator.java | src/test/java/com/thealgorithms/greedyalgorithms/StockProfitCalculatorTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| CountDistinctElementsInWindow | src/main/java/com/thealgorithms/slidingwindow/CountDistinctElementsInWindow.java | src/test/java/com/thealgorithms/slidingwindow/CountDistinctElementsInWindowTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| CountNiceSubarrays | src/main/java/com/thealgorithms/slidingwindow/CountNiceSubarrays.java | src/test/java/com/thealgorithms/slidingwindow/CountNiceSubarraysTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| LongestSubarrayWithSumLessOrEqualToK | src/main/java/com/thealgorithms/slidingwindow/LongestSubarrayWithSumLessOrEqualToK.java | src/test/java/com/thealgorithms/slidingwindow/LongestSubarrayWithSumLessOrEqualToKTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| LongestSubstringWithoutRepeatingCharacters | src/main/java/com/thealgorithms/slidingwindow/LongestSubstringWithoutRepeatingCharacters.java | src/test/java/com/thealgorithms/slidingwindow/LongestSubstringWithoutRepeatingCharactersTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| MaximumSlidingWindow | src/main/java/com/thealgorithms/slidingwindow/MaximumSlidingWindow.java | src/test/java/com/thealgorithms/slidingwindow/MaximumSlidingWindowTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| MaxSumKSizeSubarray | src/main/java/com/thealgorithms/slidingwindow/MaxSumKSizeSubarray.java | src/test/java/com/thealgorithms/slidingwindow/MaxSumKSizeSubarrayTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| MinimumWindowSubstring | src/main/java/com/thealgorithms/slidingwindow/MinimumWindowSubstring.java | src/test/java/com/thealgorithms/slidingwindow/MinimumWindowSubstringTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| MinSumKSizeSubarray | src/main/java/com/thealgorithms/slidingwindow/MinSumKSizeSubarray.java | src/test/java/com/thealgorithms/slidingwindow/MinSumKSizeSubarrayTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| ShortestCoprimeSegment | src/main/java/com/thealgorithms/slidingwindow/ShortestCoprimeSegment.java | src/test/java/com/thealgorithms/slidingwindow/ShortestCoprimeSegmentTest.java | Belum dianalisis | - | Logic harus ditest; analisis sumber dan nested class diperlukan |
| BalancedBrackets | src/main/java/com/thealgorithms/stacks/BalancedBrackets.java | src/test/java/com/thealgorithms/stacks/BalancedBracketsTest.java | Selesai | 2026-12-10 | 3 test: all bracket pairs, malformed input, exact null exception |
| CelebrityFinder | src/main/java/com/thealgorithms/stacks/CelebrityFinder.java | src/test/java/com/thealgorithms/stacks/CelebrityFinderTest.java | Bug produksi diduga | 2026-12-10 | 3 test; empty party throws instead of returning -1 |
| DecimalToAnyUsingStack | src/main/java/com/thealgorithms/stacks/DecimalToAnyUsingStack.java | src/test/java/com/thealgorithms/stacks/DecimalToAnyUsingStackTest.java | Selesai | 2026-12-10 | 2 test: bases 2-16, integer bounds, exact invalid-input exceptions |
| DuplicateBrackets | src/main/java/com/thealgorithms/stacks/DuplicateBrackets.java | src/test/java/com/thealgorithms/stacks/DuplicateBracketsTest.java | Selesai | 2026-12-10 | 2 test: redundant/necessary brackets and null exception |
| GreatestElementConstantTime | src/main/java/com/thealgorithms/stacks/GreatestElementConstantTime.java | src/test/java/com/thealgorithms/stacks/GreatestElementConstantTimeTest.java | Bug produksi diduga | 2026-12-10 | 3 test; duplicate maximum is lost after pop |
| InfixToPostfix | src/main/java/com/thealgorithms/stacks/InfixToPostfix.java | src/test/java/com/thealgorithms/stacks/InfixToPostfixTest.java | Bug produksi diduga | 2026-12-10 | 3 test; chained exponentiation associativity contract |
| InfixToPrefix | src/main/java/com/thealgorithms/stacks/InfixToPrefix.java | src/test/java/com/thealgorithms/stacks/InfixToPrefixTest.java | Bug produksi diduga | 2026-12-10 | 3 test; chained exponentiation associativity contract |
| LargestRectangle | src/main/java/com/thealgorithms/stacks/LargestRectangle.java | src/test/java/com/thealgorithms/stacks/LargestRectangleTest.java | Selesai | 2026-12-10 | Brute-force comparison for empty, singleton, sorted, flat and canonical histograms |
| MaximumMinimumWindow | src/main/java/com/thealgorithms/stacks/MaximumMinimumWindow.java | src/test/java/com/thealgorithms/stacks/MaximumMinimumWindowTest.java | Bug produksi diduga | 2026-12-10 | 3 test; negative minima fail, main's internal assertion also fails |
| MinStackUsingSingleStack | src/main/java/com/thealgorithms/stacks/MinStackUsingSingleStack.java | src/test/java/com/thealgorithms/stacks/MinStackUsingSingleStackTest.java | Selesai | 2026-12-10 | 2 test: extrema, duplicate values, negative and empty behavior |
| MinStackUsingTwoStacks | src/main/java/com/thealgorithms/stacks/MinStackUsingTwoStacks.java | src/test/java/com/thealgorithms/stacks/MinStackUsingTwoStacksTest.java | Selesai | 2026-12-10 | 2 test: duplicate minimum, restore prior minimum, empty exceptions |
| NextGreaterElement | src/main/java/com/thealgorithms/stacks/NextGreaterElement.java | src/test/java/com/thealgorithms/stacks/NextGreaterElementTest.java | Selesai | 2026-12-10 | Brute-force comparison for empty, singleton, sorted and negative arrays |
| NextSmallerElement | src/main/java/com/thealgorithms/stacks/NextSmallerElement.java | src/test/java/com/thealgorithms/stacks/NextSmallerElementTest.java | Selesai | 2026-12-10 | Brute-force comparison for empty, singleton, sorted, duplicate and negative values |
| PalindromeWithStack | src/main/java/com/thealgorithms/stacks/PalindromeWithStack.java | src/test/java/com/thealgorithms/stacks/PalindromeWithStackTest.java | Selesai | 2026-12-10 | 2 test: case folding, empty/single, repeated calls and null |
| PostfixEvaluator | src/main/java/com/thealgorithms/stacks/PostfixEvaluator.java | src/test/java/com/thealgorithms/stacks/PostfixEvaluatorTest.java | Selesai | 2026-12-10 | 2 test: arithmetic order, malformed inputs and arithmetic exception |
| PostfixToInfix | src/main/java/com/thealgorithms/stacks/PostfixToInfix.java | src/test/java/com/thealgorithms/stacks/PostfixToInfixTest.java | Selesai | 2026-12-10 | 2 test: valid conversion, operator detection, exact invalid-input exception |
| PrefixEvaluator | src/main/java/com/thealgorithms/stacks/PrefixEvaluator.java | src/test/java/com/thealgorithms/stacks/PrefixEvaluatorTest.java | Selesai | 2026-12-10 | 2 test: arithmetic order, malformed inputs and arithmetic exception |
| PrefixToInfix | src/main/java/com/thealgorithms/stacks/PrefixToInfix.java | src/test/java/com/thealgorithms/stacks/PrefixToInfixTest.java | Selesai | 2026-12-10 | 2 test: conversion and exact null, underflow and extra-operand exceptions |
| SmallestElementConstantTime | src/main/java/com/thealgorithms/stacks/SmallestElementConstantTime.java | src/test/java/com/thealgorithms/stacks/SmallestElementConstantTimeTest.java | Bug produksi diduga | 2026-12-10 | 3 test; duplicate minimum is lost after pop |
| SortStack | src/main/java/com/thealgorithms/stacks/SortStack.java | src/test/java/com/thealgorithms/stacks/SortStackTest.java | Bug produksi diduga | 2026-12-10 | 2 test; null element causes NPE instead of documented IllegalArgumentException |
| StackPostfixNotation | src/main/java/com/thealgorithms/stacks/StackPostfixNotation.java | src/test/java/com/thealgorithms/stacks/StackPostfixNotationTest.java | Selesai | 2026-12-10 | 2 test: Scanner whitespace/token input and exact malformed-expression exceptions |
| StackUsingTwoQueues | src/main/java/com/thealgorithms/stacks/StackUsingTwoQueues.java | src/test/java/com/thealgorithms/stacks/StackUsingTwoQueuesTest.java | Selesai | 2026-12-10 | 2 test: deque-model LIFO behavior, empty peek/pop and size |
| StockSpanProblem | src/main/java/com/thealgorithms/stacks/StockSpanProblem.java | src/test/java/com/thealgorithms/stacks/StockSpanProblemTest.java | Selesai | 2026-12-10 | Brute-force comparison for canonical, empty, singleton, sorted and negative prices |
| TrappingRainwater | src/main/java/com/thealgorithms/stacks/TrappingRainwater.java | src/test/java/com/thealgorithms/stacks/TrappingRainwaterTest.java | Selesai | 2026-12-10 | Brute-force comparison for canonical, empty, singleton and sorted elevations |
| ValidParentheses | src/main/java/com/thealgorithms/stacks/ValidParentheses.java | src/test/java/com/thealgorithms/stacks/ValidParenthesesTest.java | Selesai | 2026-12-10 | 2 test: empty/nested valid strings, mismatches, odd length and null |
| AhoCorasick | src/main/java/com/thealgorithms/strings/AhoCorasick.java | src/test/java/com/thealgorithms/strings/AhoCorasickTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| Alphabetical | src/main/java/com/thealgorithms/strings/Alphabetical.java | src/test/java/com/thealgorithms/strings/AlphabeticalTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| AlternativeStringArrange | src/main/java/com/thealgorithms/strings/AlternativeStringArrange.java | src/test/java/com/thealgorithms/strings/AlternativeStringArrangeTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| Anagrams | src/main/java/com/thealgorithms/strings/Anagrams.java | src/test/java/com/thealgorithms/strings/AnagramsTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| BoothsAlgorithm | src/main/java/com/thealgorithms/strings/BoothsAlgorithm.java | src/test/java/com/thealgorithms/strings/BoothsAlgorithmTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| CharactersSame | src/main/java/com/thealgorithms/strings/CharactersSame.java | src/test/java/com/thealgorithms/strings/CharactersSameTest.java | Bug produksi diduga | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| CheckVowels | src/main/java/com/thealgorithms/strings/CheckVowels.java | src/test/java/com/thealgorithms/strings/CheckVowelsTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| CountChar | src/main/java/com/thealgorithms/strings/CountChar.java | src/test/java/com/thealgorithms/strings/CountCharTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| CountWords | src/main/java/com/thealgorithms/strings/CountWords.java | src/test/java/com/thealgorithms/strings/CountWordsTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| HammingDistance | src/main/java/com/thealgorithms/strings/HammingDistance.java | src/test/java/com/thealgorithms/strings/HammingDistanceTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| HorspoolSearch | src/main/java/com/thealgorithms/strings/HorspoolSearch.java | src/test/java/com/thealgorithms/strings/HorspoolSearchTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| Isogram | src/main/java/com/thealgorithms/strings/Isogram.java | src/test/java/com/thealgorithms/strings/IsogramTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| Isomorphic | src/main/java/com/thealgorithms/strings/Isomorphic.java | src/test/java/com/thealgorithms/strings/IsomorphicTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| KasaiAlgorithm | src/main/java/com/thealgorithms/strings/KasaiAlgorithm.java | src/test/java/com/thealgorithms/strings/KasaiAlgorithmTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| KMP | src/main/java/com/thealgorithms/strings/KMP.java | src/test/java/com/thealgorithms/strings/KMPTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| LengthOfLastWord | src/main/java/com/thealgorithms/strings/LengthOfLastWord.java | src/test/java/com/thealgorithms/strings/LengthOfLastWordTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| LetterCombinationsOfPhoneNumber | src/main/java/com/thealgorithms/strings/LetterCombinationsOfPhoneNumber.java | src/test/java/com/thealgorithms/strings/LetterCombinationsOfPhoneNumberTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| LongestCommonPrefix | src/main/java/com/thealgorithms/strings/LongestCommonPrefix.java | src/test/java/com/thealgorithms/strings/LongestCommonPrefixTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| LongestCommonSubstring | src/main/java/com/thealgorithms/strings/LongestCommonSubstring.java | src/test/java/com/thealgorithms/strings/LongestCommonSubstringTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| LongestNonRepetitiveSubstring | src/main/java/com/thealgorithms/strings/LongestNonRepetitiveSubstring.java | src/test/java/com/thealgorithms/strings/LongestNonRepetitiveSubstringTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| LongestRepeatedSubstring | src/main/java/com/thealgorithms/strings/LongestRepeatedSubstring.java | src/test/java/com/thealgorithms/strings/LongestRepeatedSubstringTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| Lower | src/main/java/com/thealgorithms/strings/Lower.java | src/test/java/com/thealgorithms/strings/LowerTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| LyndonFactorization | src/main/java/com/thealgorithms/strings/LyndonFactorization.java | src/test/java/com/thealgorithms/strings/LyndonFactorizationTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| Manacher | src/main/java/com/thealgorithms/strings/Manacher.java | src/test/java/com/thealgorithms/strings/ManacherTest.java | Bug produksi diduga | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| MoveHashToEnd | src/main/java/com/thealgorithms/strings/MoveHashToEnd.java | src/test/java/com/thealgorithms/strings/MoveHashToEndTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| MyAtoi | src/main/java/com/thealgorithms/strings/MyAtoi.java | src/test/java/com/thealgorithms/strings/MyAtoiTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| Palindrome | src/main/java/com/thealgorithms/strings/Palindrome.java | src/test/java/com/thealgorithms/strings/PalindromeTest.java | Bug produksi diduga | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| Pangram | src/main/java/com/thealgorithms/strings/Pangram.java | src/test/java/com/thealgorithms/strings/PangramTest.java | Bug produksi diduga | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| PermuteString | src/main/java/com/thealgorithms/strings/PermuteString.java | src/test/java/com/thealgorithms/strings/PermuteStringTest.java | Bug produksi diduga | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| RabinKarp | src/main/java/com/thealgorithms/strings/RabinKarp.java | src/test/java/com/thealgorithms/strings/RabinKarpTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| RemoveDuplicateFromString | src/main/java/com/thealgorithms/strings/RemoveDuplicateFromString.java | src/test/java/com/thealgorithms/strings/RemoveDuplicateFromStringTest.java | Bug produksi diduga | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| RemoveStars | src/main/java/com/thealgorithms/strings/RemoveStars.java | src/test/java/com/thealgorithms/strings/RemoveStarsTest.java | Bug produksi diduga | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| ReturnSubsequence | src/main/java/com/thealgorithms/strings/ReturnSubsequence.java | src/test/java/com/thealgorithms/strings/ReturnSubsequenceTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| ReverseString | src/main/java/com/thealgorithms/strings/ReverseString.java | src/test/java/com/thealgorithms/strings/ReverseStringTest.java | Bug produksi diduga | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| ReverseWordsInString | src/main/java/com/thealgorithms/strings/ReverseWordsInString.java | src/test/java/com/thealgorithms/strings/ReverseWordsInStringTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| Rotation | src/main/java/com/thealgorithms/strings/Rotation.java | src/test/java/com/thealgorithms/strings/RotationTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| StringCompression | src/main/java/com/thealgorithms/strings/StringCompression.java | src/test/java/com/thealgorithms/strings/StringCompressionTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| StringMatchFiniteAutomata | src/main/java/com/thealgorithms/strings/StringMatchFiniteAutomata.java | src/test/java/com/thealgorithms/strings/StringMatchFiniteAutomataTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| SuffixArray | src/main/java/com/thealgorithms/strings/SuffixArray.java | src/test/java/com/thealgorithms/strings/SuffixArrayTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| TitleCase | src/main/java/com/thealgorithms/strings/TitleCase.java | src/test/java/com/thealgorithms/strings/TitleCaseTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| TopKFrequentWords | src/main/java/com/thealgorithms/strings/TopKFrequentWords.java | src/test/java/com/thealgorithms/strings/TopKFrequentWordsTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| Upper | src/main/java/com/thealgorithms/strings/Upper.java | src/test/java/com/thealgorithms/strings/UpperTest.java | Selesai | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| WordLadder | src/main/java/com/thealgorithms/strings/WordLadder.java | src/test/java/com/thealgorithms/strings/WordLadderTest.java | Bug produksi diduga | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |
| ZAlgorithm | src/main/java/com/thealgorithms/strings/ZAlgorithm.java | src/test/java/com/thealgorithms/strings/ZAlgorithmTest.java | Bug produksi diduga | 2026-12-10 | Mirrored JUnit 6/AssertJ coverage for source behavior, boundary cases, and relevant Unicode/exceptions |

## Gate batch com.thealgorithms.strings

- Status: `mvn test jacoco:report checkstyle:check` lulus.
- 44/44 source classes have mirrored tests; nested types exercised through public APIs. 127 string-package test invocations passed; 10 `suspected-bug` contracts are intentionally excluded by the existing Surefire configuration.
- JaCoCo strings package (48 classes including nested): 98.37% instruction coverage (4,468/4,542), 95.65% branch coverage (637/666).
- Checkstyle: 0 violations. Full suite: 547 test invocations, 0 failures/errors.
- Bug contracts: UTF-16 code-unit handling splits supplementary characters in `CharactersSame`, palindrome variants, `Manacher`, `PermuteString`, `RemoveDuplicateFromString`, `RemoveStars`, and manual reverse variants; set-based `Pangram` can treat punctuation as a missing alphabet letter; `WordLadder` misses the identity path; `ZAlgorithm` can report delimiter collisions and does not reject null text.

## Catatan spike

- Spike lulus: 14 test, 0 failure; JaCoCo CSV/HTML/XML terbentuk.
- Pola: JUnit 6.1.3 + AssertJ, parameterized differential, model-based PriorityQueue, main test, exception message.

## Gate batch datastructures.lists

- Status: test/checkstyle lulus; coverage lists 72.93% instruction, 70.70% branch, 75.21% line, 85.26% method.
- Maven: 67 test, 0 failures, 44.718 s; Checkstyle 0 violations.
- 23 class tes dibuat; batch belum mencapai target 95% line / 90% branch dan masih memerlukan iterasi.
- Dugaan bug: `MergeSortedSinglyLinkedList.merge` Javadoc menyatakan input tidak dimodifikasi, tetapi implementasi membagikan/memutasi node; ada contract test bertag `suspected-bug` dan characterization test.
- Belum ada PITest sampai verifikasi plugin.

## Batch 10 - com.thealgorithms.bitmanipulation

- Status: COMPLETED; 35 source classes read before authoring; 35 mirrored JUnit 6 / AssertJ test classes cover all top-level classes and BooleanAlgebraGates nested gate types.
- Differential coverage includes exhaustive 0..4095 domains, negative samples, JDK/BigInteger oracles, integer boundaries/overflow, and exact exception contracts.
- Maven: `mvn test jacoco:report checkstyle:check` — 876 tests, 0 failures/errors; package reports 339 tests, 0 failures/errors; Checkstyle 0 violations.
- JaCoCo package coverage (42 generated/source classes): 100% instruction, branch, line, method, and complexity coverage.
- Eight suspected-bug contracts are tagged `suspected-bug` and excluded by the existing Surefire configuration; no source files were changed.
- Suspected defects: CountSetBits can loop indefinitely at `1 << 30`; FindNthBit returns -1 for the sign bit; GrayCodeConversion fails to decode negative Gray values; ModuloPowerOfTwo wraps exponents at the int width; ParityCheck ignores negative bits; SwapAdjacentBits arithmetic-shifts the sign bit; BinaryPalindromeCheck rejects negative binary palindromes; NextHigherSameBitCount mishandles full-width overflow.

## Batch 11 - com.thealgorithms.greedyalgorithms and com.thealgorithms.slidingwindow

- Status: COMPLETED; read all 24 production source files before authoring 24 mirrored JUnit 6 / AssertJ test classes. Nested `Job`, `DoubleStack`, and job-sequencing job behavior is exercised through the package/public APIs.
- Tests cover canonical examples, seeded `Random(42)` differential checks against brute-force oracles, empty/single/sorted/negative cases, `k = n` / `k > n` window edges, input mutation behavior, and exact exception contracts.
- Maven: `mvn test jacoco:report checkstyle:check` passed — full suite 940 tests, 0 failures/errors; both target packages 64 tests, 0 failures/errors; Checkstyle 0 violations.
- JaCoCo package coverage: greedyalgorithms 98.57% instructions / 95.54% branches; slidingwindow 100% instructions / 99.11% branches.
- Ten suspected-bug contract tests are tagged `suspected-bug` and excluded by the existing Surefire configuration; no production sources were edited.
- Suspected correctness defects: `ActivitySelection` throws on empty inputs; `KCenters` overstates nearest-center distances (including when `k == n`); `JobSequencing` truncates its empty-result prefix; `CountNiceSubarrays` mishandles `k == 0`; `LongestSubarrayWithSumLessOrEqualToK` assumes nonnegative elements; `MinimumWindowSubstring` fails on an empty target; `ShortestCoprimeSegment` does not safely support negative values.
- Input mutation observed and tested: `GaleShapley` consumes men's preference lists; `MergeIntervals` sorts and edits input intervals; `MinimumWaitingTime` sorts its input (documented behavior).

## Validation results — 2026-12-10

Environment: Windows, Maven 3.9.16. The three test validations ran sequentially with the default Maven Java 26.0.2 runtime. Surefire reported 266 XML class reports per run.

| Command | Run | Tests | Failures | Errors | Skipped | Elapsed | Result |
|---|---:|---:|---:|---:|---:|---:|---|
| `mvn clean test` | 1 | 940 | 0 | 0 | 0 | 00:02:04.491 | PASS |
| `mvn clean test` | 2 | 940 | 0 | 0 | 0 | 00:02:04.158 | PASS |
| `mvn clean test` | 3 | 940 | 0 | 0 | 0 | 00:02:06.062 | PASS |

`mvn jacoco:report`: PASS (00:00:19.285). Final `target/site/jacoco/jacoco.csv` totals below aggregate class rows by package (327 CSV class rows, 13 packages).

| Package | Instructions covered/total | Instr. | Branches covered/total | Branch | Lines covered/total | Lines |
|---|---:|---:|---:|---:|---:|---:|
| backtracking | 2,422/2,903 | 83.4% | 321/422 | 76.1% | 394/474 | 83.1% |
| bitmanipulation | 1,309/1,309 | 100.0% | 181/181 | 100.0% | 303/303 | 100.0% |
| conversions | 5,446/6,240 | 87.3% | 443/574 | 77.2% | 905/977 | 92.6% |
| datastructures.heaps | 3,087/3,294 | 93.7% | 303/352 | 86.1% | 640/691 | 92.6% |
| datastructures.lists | 3,806/3,941 | 96.6% | 485/512 | 94.7% | 1,037/1,069 | 97.0% |
| datastructures.queues | 1,683/1,700 | 99.0% | 161/166 | 97.0% | 394/400 | 98.5% |
| divideandconquer | 1,946/1,980 | 98.3% | 155/164 | 94.5% | 330/336 | 98.2% |
| geometry | 3,017/3,273 | 92.2% | 258/340 | 75.9% | 488/532 | 91.7% |
| graph | 5,587/5,870 | 95.2% | 750/864 | 86.8% | 1,133/1,205 | 94.0% |
| greedyalgorithms | 1,169/1,186 | 98.6% | 107/112 | 95.5% | 212/216 | 98.1% |
| slidingwindow | 832/832 | 100.0% | 111/112 | 99.1% | 169/169 | 100.0% |
| stacks | 2,454/2,485 | 98.8% | 315/334 | 94.3% | 454/463 | 98.1% |
| strings | 4,468/4,542 | 98.4% | 637/666 | 95.6% | 875/884 | 99.0% |
| **All packages** | **37,226/39,555** | **94.1%** | **4,227/4,799** | **88.1%** | **7,334/7,719** | **95.0%** |

Five slowest Surefire report classes from the final test reports:

| Class | Duration | Tests |
|---|---:|---:|
| `com.thealgorithms.backtracking.AllPathsFromSourceToTargetTest` | 1.642 s | 2 |
| `com.thealgorithms.divideandconquer.BinaryExponentiationTest` | 1.509 s | 7 |
| `com.thealgorithms.bitmanipulation.BcdConversionTest` | 0.826 s | 9 |
| `com.thealgorithms.bitmanipulation.SingleBitOperationsTest` | 0.320 s | 12 |
| `com.thealgorithms.bitmanipulation.CountLeadingZerosTest` | 0.312 s | 10 |

Disabled-test scan: `rg -n '@Disabled' src\test` found no matches.

Quality gates:
- `mvn checkstyle:check pmd:check spotbugs:check` (default Java 26) first failed in PMD because the configured Windows `file://` ruleset URI could not resolve: `Could not find resource 'file://C:\Users\wilda\Downloads\Java-master - Copy (3)/pmd-custom_ruleset.xml'.` Diagnosed as an invalid Windows file URI; changed only `pom.xml` to reference the ruleset by relative path (`pmd-custom_ruleset.xml`).
- Retrying with Java 26 then exposed PMD's unsupported class-file version: `java.lang.IllegalArgumentException: Unsupported class file major version 70` during JDK class-stub parsing. Java 21.0.11 is installed; reran quality analysis with it.
- `mvn checkstyle:check pmd:check spotbugs:check` under Java 21: Checkstyle passed with 0 violations; PMD found 13 violations and failed before the SpotBugs goal could run.
- `mvn spotbugs:check` under Java 21, run separately after diagnosing PMD: failed with 21 bugs and 0 errors. Findings are in the SpotBugs report/console output, including test-code findings and inner-class warnings.

Remaining limitations: the PMD and SpotBugs quality gates are not clean (13 PMD violations; 21 SpotBugs findings). No source files or exclusion files were changed; the only build configuration adjustment was the Windows-compatible PMD ruleset path. The default Java 26 runtime remains incompatible with the PMD parser version for this project; quality analysis was therefore attempted on Java 21.
