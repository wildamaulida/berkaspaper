# Test suite progress

## Step 0: project and spike

- Maven: Apache Maven 3.9.16.
- Runtime in this workspace: Oracle JDK 26.0.2; project compiler source/target and `--release` are Java 21.
- Compiler rules: `-Xlint:all`, excluding `auxiliaryclass`, and `-Werror`.
- Test libraries already present with test scope: JUnit Jupiter 6.1.3 (via BOM), AssertJ 3.27.7, Mockito 5.24.0. No extra test dependency planned.
- Measurement plugins already configured: JaCoCo 0.8.16 and PIT 1.22.1 with the JUnit 5 plugin 1.2.3. Surefire and PIT exclude `suspected-bug`.
- Production inventory: 266 Java classes in 13 packages; `src/test` started empty. Inventory below covers all source files found. These packages are algorithm/data-structure implementations, so the planned technique is deterministic unit testing (JUnit Jupiter + AssertJ); use Mockito, database, HTTP, or application-context tests only if inspection finds such a dependency.
- Test file mapping: each listed class is planned for `src/test/java/<declared-package-path>/<ClassName>Test.java`.
- Planned batch order (largest package first): strings (44), bitmanipulation (35), conversions (35), stacks (25), `datastructures.lists` (23), backtracking (19), graph (19), greedyalgorithms (15), `datastructures.heaps` (13), `datastructures.queues` (11), geometry (11), slidingwindow (9), divideandconquer (7).
- Spike: `BinaryExponentiationTest` exercises JUnit Jupiter parameterized tests and AssertJ assertions. `mvn clean test` compiled all 266 production source files and the spike, then passed 3 tests (0 failures/errors/skips). BUILD SUCCESS. The run generated the initial JaCoCo report.

## Inventory and planned test mapping

| Package | Production classes (each maps to the correspondingly named `*Test.java` in this package) |
|---|---|
| `backtracking` | `AllPathsFromSourceToTarget`, `ArrayCombination`, `Combination`, `CombinationSum`, `CrosswordSolver`, `FloodFill`, `KnightsTour`, `MColoring`, `MazeRecursion`, `NQueens`, `ParenthesesGenerator`, `Permutation`, `PowerSum`, `RatInAMaze`, `SubsequenceFinder`, `SudokuSolver`, `UniquePermutation`, `WordPatternMatcher`, `WordSearch` |
| `bitmanipulation` | `BcdConversion`, `BinaryPalindromeCheck`, `BitRotate`, `BitSwap`, `BitwiseGCD`, `BooleanAlgebraGates`, `ClearLeftmostSetBit`, `CountBitsFlip`, `CountLeadingZeros`, `CountSetBits`, `FindNthBit`, `FirstDifferentBit`, `GenerateSubsets`, `GrayCodeConversion`, `HammingDistance`, `HigherLowerPowerOfTwo`, `HighestSetBit`, `IndexOfRightMostSetBit`, `IsEven`, `IsPowerTwo`, `LowestSetBit`, `ModuloPowerOfTwo`, `NextHigherSameBitCount`, `NonRepeatingNumberFinder`, `NumberAppearingOddTimes`, `NumbersDifferentSigns`, `OneBitDifference`, `OnesComplement`, `ParityCheck`, `ReverseBits`, `SingleBitOperations`, `SingleElement`, `SwapAdjacentBits`, `TwosComplement`, `Xs3Conversion` |
| `conversions` | `AffineConverter`, `AnyBaseToAnyBase`, `AnyBaseToDecimal`, `AnytoAny`, `Base64`, `BinaryToDecimal`, `BinaryToHexadecimal`, `BinaryToOctal`, `CoordinateConverter`, `DecimalToAnyBase`, `DecimalToBinary`, `DecimalToHexadecimal`, `DecimalToOctal`, `EndianConverter`, `HexToOct`, `HexaDecimalToBinary`, `HexaDecimalToDecimal`, `IPConverter`, `IPv6Converter`, `IntegerToEnglish`, `IntegerToRoman`, `MorseCodeConverter`, `NumberToWords`, `OctalToBinary`, `OctalToDecimal`, `OctalToHexadecimal`, `PhoneticAlphabetConverter`, `RgbHsvConversion`, `RomanToInteger`, `TemperatureConverter`, `TimeConverter`, `TurkishToLatinConversion`, `UnitConversions`, `UnitsConverter`, `WordsToNumber` |
| `divideandconquer` | `BinaryExponentiation`, `ClosestPair`, `CountingInversions`, `MedianOfTwoSortedArrays`, `SkylineAlgorithm`, `StrassenMatrixMultiplication`, `TilingProblem` |
| `geometry` | `BentleyOttmann`, `BresenhamLine`, `ConvexHull`, `DDALine`, `GrahamScan`, `Haversine`, `LineIntersection`, `MidpointCircle`, `MidpointEllipse`, `Point`, `WusLine` |
| `graph` | `AccountMerge`, `BronKerbosch`, `ConstrainedShortestPath`, `Dinic`, `Edmonds`, `EdmondsKarp`, `GomoryHuTree`, `HierholzerAlgorithm`, `HierholzerEulerianPath`, `HopcroftKarp`, `HungarianAlgorithm`, `PredecessorConstrainedDfs`, `PushRelabel`, `StoerWagner`, `StronglyConnectedComponentOptimized`, `TarjanBridges`, `TravelingSalesman`, `YensKShortestPaths`, `ZeroOneBfs` |
| `greedyalgorithms` | `ActivitySelection`, `BandwidthAllocation`, `BinaryAddition`, `CoinChange`, `DigitSeparation`, `EgyptianFraction`, `FractionalKnapsack`, `GaleShapley`, `JobSequencing`, `KCenters`, `MergeIntervals`, `MinimizingLateness`, `MinimumWaitingTime`, `OptimalFileMerging`, `StockProfitCalculator` |
| `datastructures.heaps` | `EmptyHeapException`, `FibonacciHeap`, `GenericHeap`, `Heap`, `HeapElement`, `IndexedPriorityQueue`, `KthElementFinder`, `LeftistHeap`, `MaxHeap`, `MedianFinder`, `MergeKSortedArrays`, `MinHeap`, `MinPriorityQueue` |
| `datastructures.lists` | `CircleLinkedList`, `CircularDoublyLinkedList`, `CountSinglyLinkedListRecursion`, `CreateAndDetectLoop`, `CursorLinkedList`, `DoublyLinkedList`, `FlattenMultilevelLinkedList`, `MergeKSortedLinkedList`, `MergeSortedArrayList`, `MergeSortedSinglyLinkedList`, `MiddleOfLinkedList`, `PalindromeSinglyLinkedList`, `QuickSortLinkedList`, `RandomNode`, `ReverseKGroup`, `RotateSinglyLinkedLists`, `SearchSinglyLinkedListRecursion`, `SelfOrganizingLinkedList`, `SinglyLinkedList`, `SinglyLinkedListNode`, `SkipList`, `SortedLinkedList`, `TortoiseHareAlgo` |
| `datastructures.queues` | `CircularQueue`, `Deque`, `GenericArrayListQueue`, `LinkedQueue`, `PriorityQueues`, `Queue`, `QueueByTwoStacks`, `ReverseQueueRecursion`, `SlidingWindowMaximum`, `ThreadSafeQueue`, `TokenBucket` |
| `slidingwindow` | `CountDistinctElementsInWindow`, `CountNiceSubarrays`, `LongestSubarrayWithSumLessOrEqualToK`, `LongestSubstringWithoutRepeatingCharacters`, `MaxSumKSizeSubarray`, `MaximumSlidingWindow`, `MinSumKSizeSubarray`, `MinimumWindowSubstring`, `ShortestCoprimeSegment` |
| `stacks` | `BalancedBrackets`, `CelebrityFinder`, `DecimalToAnyUsingStack`, `DuplicateBrackets`, `GreatestElementConstantTime`, `InfixToPostfix`, `InfixToPrefix`, `LargestRectangle`, `MaximumMinimumWindow`, `MinStackUsingSingleStack`, `MinStackUsingTwoStacks`, `NextGreaterElement`, `NextSmallerElement`, `PalindromeWithStack`, `PostfixEvaluator`, `PostfixToInfix`, `PrefixEvaluator`, `PrefixToInfix`, `SmallestElementConstantTime`, `SortStack`, `StackPostfixNotation`, `StackUsingTwoQueues`, `StockSpanProblem`, `TrappingRainwater`, `ValidParentheses` |
| `strings` | `AhoCorasick`, `Alphabetical`, `AlternativeStringArrange`, `Anagrams`, `BoothsAlgorithm`, `CharactersSame`, `CheckVowels`, `CountChar`, `CountWords`, `HammingDistance`, `HorspoolSearch`, `Isogram`, `Isomorphic`, `KMP`, `KasaiAlgorithm`, `LengthOfLastWord`, `LetterCombinationsOfPhoneNumber`, `LongestCommonPrefix`, `LongestCommonSubstring`, `LongestNonRepetitiveSubstring`, `LongestRepeatedSubstring`, `Lower`, `LyndonFactorization`, `Manacher`, `MoveHashToEnd`, `MyAtoi`, `Palindrome`, `Pangram`, `PermuteString`, `RabinKarp`, `RemoveDuplicateFromString`, `RemoveStars`, `ReturnSubsequence`, `ReverseString`, `ReverseWordsInString`, `Rotation`, `StringCompression`, `StringMatchFiniteAutomata`, `SuffixArray`, `TitleCase`, `TopKFrequentWords`, `Upper`, `WordLadder`, `ZAlgorithm` |

No class is excluded at inventory time. No production code, plugin configuration, or test dependency has been changed.

## Batch and measurement log

| Batch | Classes/packages | Status | JaCoCo/PIT results |
|---|---|---|---|
| Spike | `divideandconquer.BinaryExponentiation` | Passed | 3 run, 0 failures/errors/skips |
| Clean baseline | Full project | Passed | `mvn clean test`: BUILD SUCCESS |
| Batch 1 | `strings` (44 classes) | Passed | 44 matching test files; full `mvn test`: 73 run, 0 failures/errors/skips. Package line 96.72%, branch 92.94%, instruction 95.82%, method 95.65%, class 100%. JaCoCo counters: line 855/884, branch 619/666. |
| Batch 2 | `bitmanipulation` (35 classes) | Passed | 35 matching test files; full `mvn test`: 119 run, 0 failures/errors/skips. Package line 96.70%, branch 97.24%, instruction 97.10%, method 94.12%, class 100%. JaCoCo counters: line 293/303, branch 176/181. Checkstyle: BUILD SUCCESS, 0 violations. |
| Batch 3 | `conversions` (35 classes) | Passed | 35 matching test files; package-gate run: 186 total tests, 0 failures/errors/skips. Latest clean-suite JaCoCo: line 98.87%, branch 90.07%, instruction 97.90%, method 99.22%, class 100%. Checkstyle: BUILD SUCCESS, 0 violations. Coverage iteration added unpadded Base64 and exact-tens cases. |
| Batch 4 | `stacks` (25 classes) | Passed | 25 matching test files; full `mvn test`: 234 run, 0 failures/errors/skips. Package line 96.76%, branch 93.11%, instruction 95.29%, method 97.18%, class 100%. JaCoCo counters: line 448/463, branch 311/334. Checkstyle: BUILD SUCCESS, 0 violations. |
| Batch 5 | `datastructures.lists` (23 classes) | Passed | 23 matching test files; full `mvn test`: 285 run, 0 failures/errors/skips. Package line 90.74%, branch 85.16%, instruction 89.24%, method 96.79%, class 100%. JaCoCo counters: line 970/1069, branch 436/512. Checkstyle: BUILD SUCCESS, 0 violations. |
| Batch 6 | `backtracking` (19 classes) | Passed | 19 matching test files; package-gate run: 332 total tests, 0 failures/errors/skips. Latest clean-suite JaCoCo: line 96.62%, branch 90.05%, instruction 97.28%, method 97.22%, class 100%. Checkstyle: BUILD SUCCESS, 0 violations. |
| Batch 7 | `graph` (19 classes) | Passed | 19 matching test files; full `mvn test`: 386 run, 0 failures/errors/skips. Package line 94.52%, branch 86.92%, instruction 95.42%, method 98.06%, class 100%. JaCoCo counters: line 1139/1205, branch 751/864. Checkstyle: BUILD SUCCESS, 0 violations. No suspected-bug test needed. |
| Batch 8 | `greedyalgorithms` (15 classes) | Passed | 15 matching test files; package-gate run: 416 total tests, 0 failures/errors/skips. Latest clean-suite JaCoCo: line 99.07%, branch 94.64%, instruction 98.82%, method 96.67%, class 100%. Checkstyle: BUILD SUCCESS, 0 violations. |
| Batch 9 | `datastructures.heaps` (13 classes) | Passed | 13 matching test files; package-gate run: 446 total tests, 0 failures/errors/skips. Latest clean-suite JaCoCo after iterative tests: line 97.25%, branch 90.34%, instruction 96.69%, method 99.23%, class 100%. Checkstyle: BUILD SUCCESS, 0 violations. |
| Batch 10 | `datastructures.queues` (11 classes) | Passed | 11 matching test files; full `mvn test`: 468 run, 0 failures/errors/skips. Package line 92.48%, branch 92.77%, instruction 92.47%, method 97.47%, class 100%. JaCoCo counters: line 369/399, branch 154/166. Checkstyle: BUILD SUCCESS, 0 violations. |
| Batch 11 | `geometry` (11 classes) | Passed | 11 matching test files; package-gate run: 504 total tests, 0 failures/errors/skips. Latest clean-suite JaCoCo after iterative tests: line 96.62%, branch 88.53%, instruction 95.23%, method 95.24%, class 100%. Checkstyle: BUILD SUCCESS, 0 violations. |
| Batch 12 | `slidingwindow` (9 classes) | Passed | 9 matching test files; full `mvn test`: 518 run, 0 failures/errors/skips. Package line 100%, branch 98.21%, instruction 100%, method 100%, class 100%. JaCoCo counters: line 169/169, branch 110/112. Checkstyle: BUILD SUCCESS, 0 violations. |
| Batch 13 | `divideandconquer` (7 classes) | Passed | 7 matching test files; full `mvn test`: 550 run, 0 failures/errors/skips. Package line 99.40%, branch 95.73%, instruction 99.49%, method 100%, class 100%. JaCoCo counters: line 334/336, branch 157/164. Checkstyle: BUILD SUCCESS, 0 violations. |
| Coverage iteration | All 13 packages | Thresholds passed | Latest `mvn clean test`: 569 run, 0 failures/errors/skips. All packages meet line >=90% and branch >=85%; Checkstyle: 0 violations. Residual uncovered source locations still need per-location disposition. |
| Mutation testing | Full project, final run | Measured; survivor audit incomplete | `mvn test-compile org.pitest:pitest-maven:mutationCoverage`: 6,217 generated; XML statuses: 4,875 `KILLED`, 1,064 `SURVIVED`, 136 `NO_COVERAGE`, 142 `TIMED_OUT`. PIT console reports 5,017 detected (including timeouts), 81% rounded; exact `(KILLED + TIMED_OUT) / generated` score is 80.70%. |
| Final stability validation | Full project | Passed | Three consecutive `mvn test` runs each reported 569 tests, 0 failures, 0 errors, 0 skipped; each returned `BUILD SUCCESS`. |
| Geometry survivor follow-up | `geometry.MidpointEllipse` | Focused test and scoped mutation recheck passed | Added hand-calculated exact point sets for six non-degenerate axis ratios and duplicate-free degenerate outputs; `mvn -Dtest=MidpointEllipseTest test`: 6 run, 0 failures/errors/skips. Scoped PIT: 101 generated, 81 `KILLED`, 17 `SURVIVED`, 0 `NO_COVERAGE`, 3 `TIMED_OUT`; PIT score 83.17% (84 detected). |
| Queue mutation follow-up | `datastructures.queues.Deque` | Focused test and scoped mutation check passed | Added an exact output assertion for the deterministic demo `main`; `mvn -Dtest=DequeTest test`: 3 run, 0 failures/errors/skips. Scoped PIT: 41 generated, 40 `KILLED`, 1 `SURVIVED`, 0 `NO_COVERAGE`, 0 `TIMED_OUT`; score 97.56%. The survivor is a boundary comparison in `main` whose predicate cannot be equal at any integer loop index from 0 through 38. |
| Heap mutation follow-up | `datastructures.heaps.MaxHeap` | Focused test and scoped mutation recheck passed | Added root deletion cases that sink through the left and right larger children, plus multi-level sink and upward replacement. `mvn -Dtest=MaxHeapTest test`: 4 run, 0 failures/errors/skips. Scoped PIT: 121 generated, 81 `KILLED`, 37 `SURVIVED`, 0 `NO_COVERAGE`, 3 `TIMED_OUT`; PIT score 69.42% (84 detected). |
| List mutation follow-up | `datastructures.lists.SkipList` | Focused test and scoped mutation recheck passed | Added seeded Bernoulli height boundaries, deterministic multi-level `toString`, height-zero operations, and removal/search across uneven node heights. `mvn -Dtest=SkipListTest test`: 6 run, 0 failures/errors/skips. Scoped PIT: 90 generated, 82 `KILLED`, 8 `SURVIVED`, 0 `NO_COVERAGE`, 0 `TIMED_OUT`; score 91%. |

Final full PIT results after the focused follow-ups; score uses `(KILLED + TIMED_OUT) / generated` to match PIT's displayed score.
| Package | Generated | Killed | Survived | No coverage | Timed out | PIT score |
|---|---:|---:|---:|---:|---:|---:|
| `backtracking` | 513 | 427 | 74 | 9 | 3 | 83.82% |
| `bitmanipulation` | 362 | 308 | 26 | 3 | 25 | 91.99% |
| `conversions` | 745 | 629 | 95 | 9 | 12 | 86.04% |
| `datastructures.heaps` | 552 | 392 | 145 | 7 | 8 | 72.46% |
| `datastructures.lists` | 522 | 412 | 59 | 48 | 3 | 79.50% |
| `datastructures.queues` | 264 | 229 | 30 | 2 | 3 | 87.88% |
| `divideandconquer` | 391 | 307 | 81 | 1 | 2 | 79.03% |
| `geometry` | 601 | 379 | 192 | 11 | 19 | 66.22% |
| `graph` | 836 | 597 | 163 | 31 | 45 | 76.79% |
| `greedyalgorithms` | 160 | 136 | 18 | 4 | 2 | 86.25% |
| `slidingwindow` | 169 | 156 | 12 | 0 | 1 | 92.90% |
| `stacks` | 306 | 264 | 37 | 4 | 1 | 86.60% |
| `strings` | 796 | 639 | 132 | 7 | 18 | 82.54% |
| **Total** | **6,217** | **4,875** | **1,064** | **136** | **142** | **80.70%** |

The final full PIT run emitted repeated minion `TIMED_OUT` warnings; timed-out mutants are reported separately above, not silently counted as strictly killed. Survivor and no-coverage dispositions and timeout causes still require review. The first scoped PIT invocation failed with `Unknown lifecycle phase ".thealgorithms.geometry.MidpointEllipse"` because PowerShell split unquoted `-D` arguments; quoting the Maven properties fixed it, and the scoped recheck passed.

Checkstyle initially found the spike method name did not match the project naming rule; renamed it to camelCase. A subsequent `mvn checkstyle:check` passed with 0 violations. No test dependency was added.

## Latest clean JaCoCo report

From the latest `mvn clean test` (569 tests, 0 failures/errors/skips):

| Package | Instruction | Branch | Line | Method | Class |
|---|---:|---:|---:|---:|---:|
| `backtracking` | 97.28% (2824/2903) | 90.05% (380/422) | 96.62% (458/474) | 97.22% (70/72) | 100% (20/20) |
| `bitmanipulation` | 97.10% (1271/1309) | 97.24% (176/181) | 96.70% (293/303) | 94.12% (64/68) | 100% (40/40) |
| `conversions` | 97.90% (6109/6240) | 90.07% (517/574) | 98.87% (965/976) | 99.22% (128/129) | 100% (41/41) |
| `datastructures.heaps` | 97.72% (3219/3294) | 92.90% (327/352) | 97.40% (673/691) | 99.23% (129/130) | 100% (14/14) |
| `datastructures.lists` | 90.13% (3552/3941) | 86.52% (443/512) | 91.49% (978/1069) | 97.44% (152/156) | 100% (39/39) |
| `datastructures.queues` | 98.24% (1670/1700) | 97.59% (162/166) | 98.50% (393/399) | 98.73% (78/79) | 100% (14/14) |
| `divideandconquer` | 99.49% (1970/1980) | 95.73% (157/164) | 99.40% (334/336) | 100% (39/39) | 100% (10/10) |
| `geometry` | 96.21% (3149/3273) | 88.82% (302/340) | 97.56% (519/532) | 95.24% (60/63) | 100% (18/18) |
| `graph` | 95.42% (5601/5870) | 86.92% (751/864) | 94.52% (1139/1205) | 98.06% (101/103) | 100% (31/31) |
| `greedyalgorithms` | 98.82% (1172/1186) | 94.64% (106/112) | 99.07% (214/216) | 96.67% (29/30) | 100% (17/17) |
| `slidingwindow` | 100% (832/832) | 98.21% (110/112) | 100% (169/169) | 100% (19/19) | 100% (10/10) |
| `stacks` | 95.29% (2368/2485) | 93.11% (311/334) | 96.76% (448/463) | 97.18% (69/71) | 100% (25/25) |
| `strings` | 95.82% (4352/4542) | 92.94% (619/666) | 96.72% (855/884) | 95.65% (110/115) | 100% (48/48) |

Test-source scan after coverage and mutation follow-ups: 266 test files; 599 `@Test` methods and 3 parameterized methods; 43 tests tagged `suspected-bug`; 0 `@Disabled`; 2,019 assertion calls (3.35 per 602 annotated test methods). Dependency additions: none.

## Test outcomes and open issues

- Suspected production bugs (assertions retained under `@Tag("suspected-bug")`; excluded by configured Surefire/PIT filters):
  - `strings.CountWords.wordCount(" \t\n")`: actual 1; expected 0 for whitespace-only input.
  - `strings.Pangram.isPangramUsingSet("!\"#$%&'()*+,-./0123456789:")`: actual true; expected false because non-letter characters must not count as alphabet letters.
  - `strings.WordLadder.ladderLength("same", "same", List.of("same"))`: actual 0; expected path length 1 when start equals target.
  - `strings.ZAlgorithm.search("a$b", "$")`: actual -1; expected match index 1 when the text contains the pattern's separator character.
  - `bitmanipulation.FindNthBit.findNthBit(Integer.MIN_VALUE, 32)`: actual -1; expected 1 because the method promises a bit value of 0 or 1.
  - `bitmanipulation.NumbersDifferentSigns.differentSigns(0, -1)`: actual true; expected false when zero is treated as non-negative.
  - `bitmanipulation.ParityCheck.checkParity(-2)`: actual true; expected false because -2 has odd parity in its two's-complement representation.
  - `conversions.DecimalToAnyBase.convertToAnyBase(-255, 16)`: actual ""; expected "-FF".
  - `conversions.IPv6Converter.ipv6ToIpv4("::ffff:192.0.2.128")`: actual `IllegalArgumentException: Not a valid IPv6-mapped IPv4 address.`; expected "192.0.2.128".
  - `stacks.GreatestElementConstantTime.getMaximumElement` after pushing 5, 5 and popping once: actual null; expected 5.
  - `stacks.MaximumMinimumWindow.calculateMaxOfMin([-2,-1], 2)`: actual `[0,0,0]`; expected `[0,-1,-2]`.
  - `stacks.PostfixEvaluator.evaluatePostfix("5 +")`: actual `EmptyStackException`; expected `IllegalArgumentException` for malformed postfix expression.
  - `stacks.PrefixEvaluator.evaluatePrefix("+ 1")`: actual `EmptyStackException`; expected `IllegalArgumentException` for malformed prefix expression.
  - `stacks.SmallestElementConstantTime.getMinimumElement` after pushing 2, 2 and popping once: actual null; expected 2.
  - `stacks.SortStack.sortStack([null])`: actual `NullPointerException`; expected `IllegalArgumentException` for invalid input.
  - `datastructures.lists.CursorLinkedList.remove([7], 99)`: node 7 becomes inaccessible; expected list retains 7 when the requested value is absent.
  - `datastructures.lists.DoublyLinkedList(int[])`, input `{1,2}`: actual `NullPointerException`; expected successful construction.
  - `datastructures.lists.LinkOperations.insertHead`, empty owner and value 5: actual owner remains empty; expected it to contain 5.
  - `datastructures.lists.LinkOperations.deleteNode`, list `[1,2]`, delete head: actual size 0; expected size 1.
  - `datastructures.lists.LinkOperations.insertElementByIndex`, list `[2]`, value 1 at index 0: actual size 3; expected size 2.
  - `datastructures.lists.MergeKSortedLinkedList.mergeKList`, heads `[1],[2]`, `n=1`: actual `[1,2]`; expected `[1]`.
  - `datastructures.lists.MergeSortedSinglyLinkedList.merge`, inputs `[1,3]` and `[2,4]`: actual second input mutates to `[2,3,4]`; expected unchanged `[2,4]`.
  - `datastructures.lists.PalindromeSinglyLinkedList.isPalindrome([1000,2,1000])`: actual false; expected true.
  - `datastructures.lists.ReverseKGroup.reverseKGroup([1,2], 0)`: actual null; expected unchanged head for invalid group size.
  - `datastructures.lists.SinglyLinkedList.deleteDuplicates([1,1,2,2])`: actual nodes `[1,2]` but size 4; expected size 2.
  - `backtracking.AllPathsFromSourceToTarget.allPathsFromSourceToTarget`: first call on 2 vertices with edge 0→1, source 0, destination 1; second call on 2 vertices with no edges, source 0, destination 1 returns `[[0,1]]`; expected `[]`.
  - `greedyalgorithms.BandwidthAllocation.maxValue(10, [3,5,7], [10,20,30])`: actual 42; class Javadoc example claims 40.
  - `greedyalgorithms.JobSequencing.findJobSequence([], 0)`: actual `"Job Sequen"`; expected `"Job Sequence: "`.
  - `greedyalgorithms.KCenters.findKCenters({{0,2,8,5},{2,0,6,3},{8,6,0,4},{5,3,4,0}}, 1)`: actual `Integer.MAX_VALUE`; expected 8. For the same matrix, `k=2` returns 8 (expected 4), and `k=4` returns 2 (expected 0).
  - `datastructures.heaps.MinPriorityQueue.heapSort()` after capacity 3 and inserts 3, 1, 2: actual queue remains non-empty with 3; expected empty.
  - `datastructures.heaps.GenericHeap.updatePriority(item)` after priorities 10, 8, 9 and lowering the 10 item to 1: actual maximum is the lowered item; expected priority 9.
  - `datastructures.heaps.HeapElement.getValue()` on `new HeapElement(1)`: actual `NullPointerException`; expected null.
  - `datastructures.queues.QueueByTwoStacks.toString()` after `put(1)`, `put(2)`: actual `"Queue([2, 1])"`; expected `"Queue([1, 2])"`.
  - `geometry.ConvexHull.convexHullBruteForce([(-1,0),(2,0),(0,2),(0,0)])` includes interior `(0,0)`; expected the hull to exclude it.
  - `geometry.GrahamScan.hull([(-1,0),(1,0),(0,1),(0,0)])`: actual `[(-1,0),(0,0),(0,1)]`; expected `[(-1,0),(1,0),(0,1)]`.
  - `geometry.MidpointCircle.generateCirclePoints(0,0,1)` includes diagonal `(±1,±1)` points; expected only cardinal lattice points.
  - `geometry.DDALine.findLine(4,-3,4,-3)`: actual `[(0,0)]`; expected `[(4,-3)]`.
  - `slidingwindow.CountNiceSubarrays.countNiceSubarrays([2,4,6], 0)`: actual 12; expected 6.
  - `slidingwindow.LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK([5,-10], -2)`: actual 1; expected 2.
  - `slidingwindow.MinimumWindowSubstring.minWindow("abc", "")`: actual `StringIndexOutOfBoundsException`; expected `""`.
  - `divideandconquer.MedianOfTwoSortedArrays.findMedianSortedArrays([2,1], [])`: actual 1.5; expected `IllegalArgumentException` for unsorted input.
  - `divideandconquer.MedianOfTwoSortedArrays.findMedianSortedArrays([], [])`: actual -0.5; expected `IllegalArgumentException` when no median exists.
- Mutation follow-up status: the full-suite survivors and no-coverage mutants are not yet all individually dispositioned. The focused `MidpointEllipse` run has 17 survivors (3 condition-boundary mutants at lines 77, 81, and 102; 12 arithmetic mutants at lines 73, 104-105, and 109-111; and 2 conditional-removal mutants at line 31) plus 3 timeouts. The two line-73 arithmetic mutants multiply a coefficient by the initial `x == 0`, so that operation is observationally unchanged for all valid axes. The two line-31 conditional removals are equivalent for non-negative axes because the next `a == 0` or `b == 0` branch returns the same center point; the other 13 survivors remain unproven equivalents. The three timeouts are mutations that can prevent the loop from terminating. `Deque` has one survivor at `main` line 200; `i / 39.0` cannot equal `0.5` for integer `i` in `[0,38]`, making that boundary mutation equivalent for this loop.
- Full-project outstanding PIT outcomes from the final run: 1,064 `SURVIVED`, 136 `NO_COVERAGE`, and 142 `TIMED_OUT`. The complete survivor/no-coverage audit and timeout-by-timeout cause analysis remain unfinished; do not infer equivalence for unreviewed mutants. The largest no-coverage groups are `datastructures.lists.Link::main` (28), `SinglyLinkedList::main` (15), and `graph.HierholzerEulerianPath::rotateEulerianCircuitIfNeeded` (10; currently unreachable via valid public flow because Euler circuits are built starting at the first nonzero-outdegree vertex). The largest survivor groups are `geometry.BentleyOttmann` (61), `divideandconquer.ClosestPair` (46), `datastructures.heaps.MaxHeap` (37), and `graph.HierholzerEulerianPath` (36).
- Test run stability: assessed after all current test changes; three consecutive full runs each reported 569 tests, 0 failures/errors/skips.
- Definition-of-done status: JaCoCo package thresholds, PIT overall score, and three-run stability gates pass. The requested mutant-by-mutant disposition is incomplete, so the complete definition of done has not been reached.
