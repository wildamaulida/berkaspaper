# Test suite progress

## Step 0 — project reconnaissance and spike

- Maven: Apache Maven 3.9.16; Java runtime 26.0.2; compiler release/source/target 21.
- Compiler treats all warnings as errors (`-Xlint:all`, `-Werror`); `auxiliaryclass` warning is disabled.
- Test dependencies already available: JUnit Jupiter 6.1.3 (BOM-managed), AssertJ 3.27.7, Mockito 5.24.0. No dependency added.
- JaCoCo 0.8.16 reports during `test`; PITest 1.22.1 with JUnit 5 plugin 1.2.3 writes to `target/pit-reports`. Both exclude `suspected-bug`.
- Surefire 3.6.1 excludes `suspected-bug`; compiler/test plugins were not changed.
- Inventory: 266 Java source files across 13 packages; `src/test` had no Java files before the spike.
- Technique classification: the source tree is algorithm/conversion/geometry/data-structure code. Planned tests use direct JUnit Jupiter assertions and parameterized cases; no database, web, or service-mocking layers have been identified.
- Spike / first test: `LongestCommonPrefixTest` verifies normal, single-item, empty, and null input using a JUnit parameterized test plus AssertJ; its baseline compile/run gate passed.
- Clean baseline gate (`mvn clean test`): **PASS**, 4 tests, 0 failures, 0 errors, 0 skipped.
- Batch order by source class count: strings (44), conversions (35), bitmanipulation (35), stacks (25), datastructures.lists (23), graph (19), backtracking (19), greedyalgorithms (15), datastructures.heaps (13), geometry (11), datastructures.queues (11), slidingwindow (9), divideandconquer (7).
- Per-class test mapping follows the explicit convention `src/main/java/<package>/<Class>.java` → `src/test/java/<package>/<Class>Test.java`. The detailed inventory follows below; interface-only and generated-code exclusions are recorded separately if found.
- Inventory exclusions: `com.thealgorithms.datastructures.heaps.Heap` (abstract interface methods only), `com.thealgorithms.datastructures.lists.SkipList.HeightStrategy` (abstract strategy methods only), and `com.thealgorithms.bitmanipulation.BooleanAlgebraGates.BooleanGate` (abstract strategy method only). None declares a default method. No `package-info.java`, annotation type, or generated-code exclusion was found.
- `mvn clean test` gate: **PASS**, 4 tests, 0 failures, 0 errors, 0 skipped; 266 production source files compile; JaCoCo HTML/XML/CSV reports generated.

## Step 1 — strings package

- Status: **complete**. Added matching tests for all 44 production classes in `com.thealgorithms.strings`; expanded the existing parameterized `LongestCommonPrefixTest`.
- Focused gate: `mvn "-Dtest=com.thealgorithms.strings.*Test" -DfailIfNoTests=true test` — **PASS**, 79 tests run, 0 failures, 0 errors, 0 skipped. The configured Surefire `excludedGroups` excludes the one `suspected-bug` test method from execution.
- JaCoCo package report (`target/site/jacoco/jacoco.xml`): lines **849 covered / 884 total (96.04%)**; branches **600 covered / 666 total (90.09%)**.
- Suspected defect retained as an excluded regression assertion (production unchanged):

  | Class / method | Input | Actual | Expected |
  | --- | --- | --- | --- |
  | `CountWords.wordCount` | `" \t\n"` | `1` | `0` |

- No production source, `pom.xml`, or dependency was changed. Stop after the strings package gate; no other package was started.

## Package/class → planned test file

| Production class | Test file or exclusion |
| --- | --- |
| `com.thealgorithms.backtracking.AllPathsFromSourceToTarget` | `src/test/java/com/thealgorithms/backtracking/AllPathsFromSourceToTargetTest.java` |
| `com.thealgorithms.backtracking.ArrayCombination` | `src/test/java/com/thealgorithms/backtracking/ArrayCombinationTest.java` |
| `com.thealgorithms.backtracking.Combination` | `src/test/java/com/thealgorithms/backtracking/CombinationTest.java` |
| `com.thealgorithms.backtracking.CombinationSum` | `src/test/java/com/thealgorithms/backtracking/CombinationSumTest.java` |
| `com.thealgorithms.backtracking.CrosswordSolver` | `src/test/java/com/thealgorithms/backtracking/CrosswordSolverTest.java` |
| `com.thealgorithms.backtracking.FloodFill` | `src/test/java/com/thealgorithms/backtracking/FloodFillTest.java` |
| `com.thealgorithms.backtracking.KnightsTour` | `src/test/java/com/thealgorithms/backtracking/KnightsTourTest.java` |
| `com.thealgorithms.backtracking.MazeRecursion` | `src/test/java/com/thealgorithms/backtracking/MazeRecursionTest.java` |
| `com.thealgorithms.backtracking.MColoring` | `src/test/java/com/thealgorithms/backtracking/MColoringTest.java` |
| `com.thealgorithms.backtracking.NQueens` | `src/test/java/com/thealgorithms/backtracking/NQueensTest.java` |
| `com.thealgorithms.backtracking.ParenthesesGenerator` | `src/test/java/com/thealgorithms/backtracking/ParenthesesGeneratorTest.java` |
| `com.thealgorithms.backtracking.Permutation` | `src/test/java/com/thealgorithms/backtracking/PermutationTest.java` |
| `com.thealgorithms.backtracking.PowerSum` | `src/test/java/com/thealgorithms/backtracking/PowerSumTest.java` |
| `com.thealgorithms.backtracking.RatInAMaze` | `src/test/java/com/thealgorithms/backtracking/RatInAMazeTest.java` |
| `com.thealgorithms.backtracking.SubsequenceFinder` | `src/test/java/com/thealgorithms/backtracking/SubsequenceFinderTest.java` |
| `com.thealgorithms.backtracking.SudokuSolver` | `src/test/java/com/thealgorithms/backtracking/SudokuSolverTest.java` |
| `com.thealgorithms.backtracking.UniquePermutation` | `src/test/java/com/thealgorithms/backtracking/UniquePermutationTest.java` |
| `com.thealgorithms.backtracking.WordPatternMatcher` | `src/test/java/com/thealgorithms/backtracking/WordPatternMatcherTest.java` |
| `com.thealgorithms.backtracking.WordSearch` | `src/test/java/com/thealgorithms/backtracking/WordSearchTest.java` |
| `com.thealgorithms.bitmanipulation.BcdConversion` | `src/test/java/com/thealgorithms/bitmanipulation/BcdConversionTest.java` |
| `com.thealgorithms.bitmanipulation.BinaryPalindromeCheck` | `src/test/java/com/thealgorithms/bitmanipulation/BinaryPalindromeCheckTest.java` |
| `com.thealgorithms.bitmanipulation.BitRotate` | `src/test/java/com/thealgorithms/bitmanipulation/BitRotateTest.java` |
| `com.thealgorithms.bitmanipulation.BitSwap` | `src/test/java/com/thealgorithms/bitmanipulation/BitSwapTest.java` |
| `com.thealgorithms.bitmanipulation.BitwiseGCD` | `src/test/java/com/thealgorithms/bitmanipulation/BitwiseGCDTest.java` |
| `com.thealgorithms.bitmanipulation.BooleanAlgebraGates` | `src/test/java/com/thealgorithms/bitmanipulation/BooleanAlgebraGatesTest.java` |
| `com.thealgorithms.bitmanipulation.ClearLeftmostSetBit` | `src/test/java/com/thealgorithms/bitmanipulation/ClearLeftmostSetBitTest.java` |
| `com.thealgorithms.bitmanipulation.CountBitsFlip` | `src/test/java/com/thealgorithms/bitmanipulation/CountBitsFlipTest.java` |
| `com.thealgorithms.bitmanipulation.CountLeadingZeros` | `src/test/java/com/thealgorithms/bitmanipulation/CountLeadingZerosTest.java` |
| `com.thealgorithms.bitmanipulation.CountSetBits` | `src/test/java/com/thealgorithms/bitmanipulation/CountSetBitsTest.java` |
| `com.thealgorithms.bitmanipulation.FindNthBit` | `src/test/java/com/thealgorithms/bitmanipulation/FindNthBitTest.java` |
| `com.thealgorithms.bitmanipulation.FirstDifferentBit` | `src/test/java/com/thealgorithms/bitmanipulation/FirstDifferentBitTest.java` |
| `com.thealgorithms.bitmanipulation.GenerateSubsets` | `src/test/java/com/thealgorithms/bitmanipulation/GenerateSubsetsTest.java` |
| `com.thealgorithms.bitmanipulation.GrayCodeConversion` | `src/test/java/com/thealgorithms/bitmanipulation/GrayCodeConversionTest.java` |
| `com.thealgorithms.bitmanipulation.HammingDistance` | `src/test/java/com/thealgorithms/bitmanipulation/HammingDistanceTest.java` |
| `com.thealgorithms.bitmanipulation.HigherLowerPowerOfTwo` | `src/test/java/com/thealgorithms/bitmanipulation/HigherLowerPowerOfTwoTest.java` |
| `com.thealgorithms.bitmanipulation.HighestSetBit` | `src/test/java/com/thealgorithms/bitmanipulation/HighestSetBitTest.java` |
| `com.thealgorithms.bitmanipulation.IndexOfRightMostSetBit` | `src/test/java/com/thealgorithms/bitmanipulation/IndexOfRightMostSetBitTest.java` |
| `com.thealgorithms.bitmanipulation.IsEven` | `src/test/java/com/thealgorithms/bitmanipulation/IsEvenTest.java` |
| `com.thealgorithms.bitmanipulation.IsPowerTwo` | `src/test/java/com/thealgorithms/bitmanipulation/IsPowerTwoTest.java` |
| `com.thealgorithms.bitmanipulation.LowestSetBit` | `src/test/java/com/thealgorithms/bitmanipulation/LowestSetBitTest.java` |
| `com.thealgorithms.bitmanipulation.ModuloPowerOfTwo` | `src/test/java/com/thealgorithms/bitmanipulation/ModuloPowerOfTwoTest.java` |
| `com.thealgorithms.bitmanipulation.NextHigherSameBitCount` | `src/test/java/com/thealgorithms/bitmanipulation/NextHigherSameBitCountTest.java` |
| `com.thealgorithms.bitmanipulation.NonRepeatingNumberFinder` | `src/test/java/com/thealgorithms/bitmanipulation/NonRepeatingNumberFinderTest.java` |
| `com.thealgorithms.bitmanipulation.NumberAppearingOddTimes` | `src/test/java/com/thealgorithms/bitmanipulation/NumberAppearingOddTimesTest.java` |
| `com.thealgorithms.bitmanipulation.NumbersDifferentSigns` | `src/test/java/com/thealgorithms/bitmanipulation/NumbersDifferentSignsTest.java` |
| `com.thealgorithms.bitmanipulation.OneBitDifference` | `src/test/java/com/thealgorithms/bitmanipulation/OneBitDifferenceTest.java` |
| `com.thealgorithms.bitmanipulation.OnesComplement` | `src/test/java/com/thealgorithms/bitmanipulation/OnesComplementTest.java` |
| `com.thealgorithms.bitmanipulation.ParityCheck` | `src/test/java/com/thealgorithms/bitmanipulation/ParityCheckTest.java` |
| `com.thealgorithms.bitmanipulation.ReverseBits` | `src/test/java/com/thealgorithms/bitmanipulation/ReverseBitsTest.java` |
| `com.thealgorithms.bitmanipulation.SingleBitOperations` | `src/test/java/com/thealgorithms/bitmanipulation/SingleBitOperationsTest.java` |
| `com.thealgorithms.bitmanipulation.SingleElement` | `src/test/java/com/thealgorithms/bitmanipulation/SingleElementTest.java` |
| `com.thealgorithms.bitmanipulation.SwapAdjacentBits` | `src/test/java/com/thealgorithms/bitmanipulation/SwapAdjacentBitsTest.java` |
| `com.thealgorithms.bitmanipulation.TwosComplement` | `src/test/java/com/thealgorithms/bitmanipulation/TwosComplementTest.java` |
| `com.thealgorithms.bitmanipulation.Xs3Conversion` | `src/test/java/com/thealgorithms/bitmanipulation/Xs3ConversionTest.java` |
| `com.thealgorithms.conversions.AffineConverter` | `src/test/java/com/thealgorithms/conversions/AffineConverterTest.java` |
| `com.thealgorithms.conversions.AnyBaseToAnyBase` | `src/test/java/com/thealgorithms/conversions/AnyBaseToAnyBaseTest.java` |
| `com.thealgorithms.conversions.AnyBaseToDecimal` | `src/test/java/com/thealgorithms/conversions/AnyBaseToDecimalTest.java` |
| `com.thealgorithms.conversions.AnytoAny` | `src/test/java/com/thealgorithms/conversions/AnytoAnyTest.java` |
| `com.thealgorithms.conversions.Base64` | `src/test/java/com/thealgorithms/conversions/Base64Test.java` |
| `com.thealgorithms.conversions.BinaryToDecimal` | `src/test/java/com/thealgorithms/conversions/BinaryToDecimalTest.java` |
| `com.thealgorithms.conversions.BinaryToHexadecimal` | `src/test/java/com/thealgorithms/conversions/BinaryToHexadecimalTest.java` |
| `com.thealgorithms.conversions.BinaryToOctal` | `src/test/java/com/thealgorithms/conversions/BinaryToOctalTest.java` |
| `com.thealgorithms.conversions.CoordinateConverter` | `src/test/java/com/thealgorithms/conversions/CoordinateConverterTest.java` |
| `com.thealgorithms.conversions.DecimalToAnyBase` | `src/test/java/com/thealgorithms/conversions/DecimalToAnyBaseTest.java` |
| `com.thealgorithms.conversions.DecimalToBinary` | `src/test/java/com/thealgorithms/conversions/DecimalToBinaryTest.java` |
| `com.thealgorithms.conversions.DecimalToHexadecimal` | `src/test/java/com/thealgorithms/conversions/DecimalToHexadecimalTest.java` |
| `com.thealgorithms.conversions.DecimalToOctal` | `src/test/java/com/thealgorithms/conversions/DecimalToOctalTest.java` |
| `com.thealgorithms.conversions.EndianConverter` | `src/test/java/com/thealgorithms/conversions/EndianConverterTest.java` |
| `com.thealgorithms.conversions.HexaDecimalToBinary` | `src/test/java/com/thealgorithms/conversions/HexaDecimalToBinaryTest.java` |
| `com.thealgorithms.conversions.HexaDecimalToDecimal` | `src/test/java/com/thealgorithms/conversions/HexaDecimalToDecimalTest.java` |
| `com.thealgorithms.conversions.HexToOct` | `src/test/java/com/thealgorithms/conversions/HexToOctTest.java` |
| `com.thealgorithms.conversions.IntegerToEnglish` | `src/test/java/com/thealgorithms/conversions/IntegerToEnglishTest.java` |
| `com.thealgorithms.conversions.IntegerToRoman` | `src/test/java/com/thealgorithms/conversions/IntegerToRomanTest.java` |
| `com.thealgorithms.conversions.IPConverter` | `src/test/java/com/thealgorithms/conversions/IPConverterTest.java` |
| `com.thealgorithms.conversions.IPv6Converter` | `src/test/java/com/thealgorithms/conversions/IPv6ConverterTest.java` |
| `com.thealgorithms.conversions.MorseCodeConverter` | `src/test/java/com/thealgorithms/conversions/MorseCodeConverterTest.java` |
| `com.thealgorithms.conversions.NumberToWords` | `src/test/java/com/thealgorithms/conversions/NumberToWordsTest.java` |
| `com.thealgorithms.conversions.OctalToBinary` | `src/test/java/com/thealgorithms/conversions/OctalToBinaryTest.java` |
| `com.thealgorithms.conversions.OctalToDecimal` | `src/test/java/com/thealgorithms/conversions/OctalToDecimalTest.java` |
| `com.thealgorithms.conversions.OctalToHexadecimal` | `src/test/java/com/thealgorithms/conversions/OctalToHexadecimalTest.java` |
| `com.thealgorithms.conversions.PhoneticAlphabetConverter` | `src/test/java/com/thealgorithms/conversions/PhoneticAlphabetConverterTest.java` |
| `com.thealgorithms.conversions.RgbHsvConversion` | `src/test/java/com/thealgorithms/conversions/RgbHsvConversionTest.java` |
| `com.thealgorithms.conversions.RomanToInteger` | `src/test/java/com/thealgorithms/conversions/RomanToIntegerTest.java` |
| `com.thealgorithms.conversions.TemperatureConverter` | `src/test/java/com/thealgorithms/conversions/TemperatureConverterTest.java` |
| `com.thealgorithms.conversions.TimeConverter` | `src/test/java/com/thealgorithms/conversions/TimeConverterTest.java` |
| `com.thealgorithms.conversions.TurkishToLatinConversion` | `src/test/java/com/thealgorithms/conversions/TurkishToLatinConversionTest.java` |
| `com.thealgorithms.conversions.UnitConversions` | `src/test/java/com/thealgorithms/conversions/UnitConversionsTest.java` |
| `com.thealgorithms.conversions.UnitsConverter` | `src/test/java/com/thealgorithms/conversions/UnitsConverterTest.java` |
| `com.thealgorithms.conversions.WordsToNumber` | `src/test/java/com/thealgorithms/conversions/WordsToNumberTest.java` |
| `com.thealgorithms.datastructures.heaps.EmptyHeapException` | `src/test/java/com/thealgorithms/datastructures/heaps/EmptyHeapExceptionTest.java` |
| `com.thealgorithms.datastructures.heaps.FibonacciHeap` | `src/test/java/com/thealgorithms/datastructures/heaps/FibonacciHeapTest.java` |
| `com.thealgorithms.datastructures.heaps.GenericHeap` | `src/test/java/com/thealgorithms/datastructures/heaps/GenericHeapTest.java` |
| `com.thealgorithms.datastructures.heaps.Heap` | Excluded: interface with abstract methods only; no default method |
| `com.thealgorithms.datastructures.heaps.HeapElement` | `src/test/java/com/thealgorithms/datastructures/heaps/HeapElementTest.java` |
| `com.thealgorithms.datastructures.heaps.IndexedPriorityQueue` | `src/test/java/com/thealgorithms/datastructures/heaps/IndexedPriorityQueueTest.java` |
| `com.thealgorithms.datastructures.heaps.KthElementFinder` | `src/test/java/com/thealgorithms/datastructures/heaps/KthElementFinderTest.java` |
| `com.thealgorithms.datastructures.heaps.LeftistHeap` | `src/test/java/com/thealgorithms/datastructures/heaps/LeftistHeapTest.java` |
| `com.thealgorithms.datastructures.heaps.MaxHeap` | `src/test/java/com/thealgorithms/datastructures/heaps/MaxHeapTest.java` |
| `com.thealgorithms.datastructures.heaps.MedianFinder` | `src/test/java/com/thealgorithms/datastructures/heaps/MedianFinderTest.java` |
| `com.thealgorithms.datastructures.heaps.MergeKSortedArrays` | `src/test/java/com/thealgorithms/datastructures/heaps/MergeKSortedArraysTest.java` |
| `com.thealgorithms.datastructures.heaps.MinHeap` | `src/test/java/com/thealgorithms/datastructures/heaps/MinHeapTest.java` |
| `com.thealgorithms.datastructures.heaps.MinPriorityQueue` | `src/test/java/com/thealgorithms/datastructures/heaps/MinPriorityQueueTest.java` |
| `com.thealgorithms.datastructures.lists.CircleLinkedList` | `src/test/java/com/thealgorithms/datastructures/lists/CircleLinkedListTest.java` |
| `com.thealgorithms.datastructures.lists.CircularDoublyLinkedList` | `src/test/java/com/thealgorithms/datastructures/lists/CircularDoublyLinkedListTest.java` |
| `com.thealgorithms.datastructures.lists.CountSinglyLinkedListRecursion` | `src/test/java/com/thealgorithms/datastructures/lists/CountSinglyLinkedListRecursionTest.java` |
| `com.thealgorithms.datastructures.lists.CreateAndDetectLoop` | `src/test/java/com/thealgorithms/datastructures/lists/CreateAndDetectLoopTest.java` |
| `com.thealgorithms.datastructures.lists.CursorLinkedList` | `src/test/java/com/thealgorithms/datastructures/lists/CursorLinkedListTest.java` |
| `com.thealgorithms.datastructures.lists.DoublyLinkedList` | `src/test/java/com/thealgorithms/datastructures/lists/DoublyLinkedListTest.java` |
| `com.thealgorithms.datastructures.lists.FlattenMultilevelLinkedList` | `src/test/java/com/thealgorithms/datastructures/lists/FlattenMultilevelLinkedListTest.java` |
| `com.thealgorithms.datastructures.lists.MergeKSortedLinkedList` | `src/test/java/com/thealgorithms/datastructures/lists/MergeKSortedLinkedListTest.java` |
| `com.thealgorithms.datastructures.lists.MergeSortedArrayList` | `src/test/java/com/thealgorithms/datastructures/lists/MergeSortedArrayListTest.java` |
| `com.thealgorithms.datastructures.lists.MergeSortedSinglyLinkedList` | `src/test/java/com/thealgorithms/datastructures/lists/MergeSortedSinglyLinkedListTest.java` |
| `com.thealgorithms.datastructures.lists.MiddleOfLinkedList` | `src/test/java/com/thealgorithms/datastructures/lists/MiddleOfLinkedListTest.java` |
| `com.thealgorithms.datastructures.lists.PalindromeSinglyLinkedList` | `src/test/java/com/thealgorithms/datastructures/lists/PalindromeSinglyLinkedListTest.java` |
| `com.thealgorithms.datastructures.lists.QuickSortLinkedList` | `src/test/java/com/thealgorithms/datastructures/lists/QuickSortLinkedListTest.java` |
| `com.thealgorithms.datastructures.lists.RandomNode` | `src/test/java/com/thealgorithms/datastructures/lists/RandomNodeTest.java` |
| `com.thealgorithms.datastructures.lists.ReverseKGroup` | `src/test/java/com/thealgorithms/datastructures/lists/ReverseKGroupTest.java` |
| `com.thealgorithms.datastructures.lists.RotateSinglyLinkedLists` | `src/test/java/com/thealgorithms/datastructures/lists/RotateSinglyLinkedListsTest.java` |
| `com.thealgorithms.datastructures.lists.SearchSinglyLinkedListRecursion` | `src/test/java/com/thealgorithms/datastructures/lists/SearchSinglyLinkedListRecursionTest.java` |
| `com.thealgorithms.datastructures.lists.SelfOrganizingLinkedList` | `src/test/java/com/thealgorithms/datastructures/lists/SelfOrganizingLinkedListTest.java` |
| `com.thealgorithms.datastructures.lists.SinglyLinkedList` | `src/test/java/com/thealgorithms/datastructures/lists/SinglyLinkedListTest.java` |
| `com.thealgorithms.datastructures.lists.SinglyLinkedListNode` | `src/test/java/com/thealgorithms/datastructures/lists/SinglyLinkedListNodeTest.java` |
| `com.thealgorithms.datastructures.lists.SkipList` | `src/test/java/com/thealgorithms/datastructures/lists/SkipListTest.java` |
| `com.thealgorithms.datastructures.lists.SortedLinkedList` | `src/test/java/com/thealgorithms/datastructures/lists/SortedLinkedListTest.java` |
| `com.thealgorithms.datastructures.lists.TortoiseHareAlgo` | `src/test/java/com/thealgorithms/datastructures/lists/TortoiseHareAlgoTest.java` |
| `com.thealgorithms.datastructures.queues.CircularQueue` | `src/test/java/com/thealgorithms/datastructures/queues/CircularQueueTest.java` |
| `com.thealgorithms.datastructures.queues.Deque` | `src/test/java/com/thealgorithms/datastructures/queues/DequeTest.java` |
| `com.thealgorithms.datastructures.queues.GenericArrayListQueue` | `src/test/java/com/thealgorithms/datastructures/queues/GenericArrayListQueueTest.java` |
| `com.thealgorithms.datastructures.queues.LinkedQueue` | `src/test/java/com/thealgorithms/datastructures/queues/LinkedQueueTest.java` |
| `com.thealgorithms.datastructures.queues.PriorityQueues` | `src/test/java/com/thealgorithms/datastructures/queues/PriorityQueuesTest.java` |
| `com.thealgorithms.datastructures.queues.Queue` | `src/test/java/com/thealgorithms/datastructures/queues/QueueTest.java` |
| `com.thealgorithms.datastructures.queues.QueueByTwoStacks` | `src/test/java/com/thealgorithms/datastructures/queues/QueueByTwoStacksTest.java` |
| `com.thealgorithms.datastructures.queues.ReverseQueueRecursion` | `src/test/java/com/thealgorithms/datastructures/queues/ReverseQueueRecursionTest.java` |
| `com.thealgorithms.datastructures.queues.SlidingWindowMaximum` | `src/test/java/com/thealgorithms/datastructures/queues/SlidingWindowMaximumTest.java` |
| `com.thealgorithms.datastructures.queues.ThreadSafeQueue` | `src/test/java/com/thealgorithms/datastructures/queues/ThreadSafeQueueTest.java` |
| `com.thealgorithms.datastructures.queues.TokenBucket` | `src/test/java/com/thealgorithms/datastructures/queues/TokenBucketTest.java` |
| `com.thealgorithms.divideandconquer.BinaryExponentiation` | `src/test/java/com/thealgorithms/divideandconquer/BinaryExponentiationTest.java` |
| `com.thealgorithms.divideandconquer.ClosestPair` | `src/test/java/com/thealgorithms/divideandconquer/ClosestPairTest.java` |
| `com.thealgorithms.divideandconquer.CountingInversions` | `src/test/java/com/thealgorithms/divideandconquer/CountingInversionsTest.java` |
| `com.thealgorithms.divideandconquer.MedianOfTwoSortedArrays` | `src/test/java/com/thealgorithms/divideandconquer/MedianOfTwoSortedArraysTest.java` |
| `com.thealgorithms.divideandconquer.SkylineAlgorithm` | `src/test/java/com/thealgorithms/divideandconquer/SkylineAlgorithmTest.java` |
| `com.thealgorithms.divideandconquer.StrassenMatrixMultiplication` | `src/test/java/com/thealgorithms/divideandconquer/StrassenMatrixMultiplicationTest.java` |
| `com.thealgorithms.divideandconquer.TilingProblem` | `src/test/java/com/thealgorithms/divideandconquer/TilingProblemTest.java` |
| `com.thealgorithms.geometry.BentleyOttmann` | `src/test/java/com/thealgorithms/geometry/BentleyOttmannTest.java` |
| `com.thealgorithms.geometry.BresenhamLine` | `src/test/java/com/thealgorithms/geometry/BresenhamLineTest.java` |
| `com.thealgorithms.geometry.ConvexHull` | `src/test/java/com/thealgorithms/geometry/ConvexHullTest.java` |
| `com.thealgorithms.geometry.DDALine` | `src/test/java/com/thealgorithms/geometry/DDALineTest.java` |
| `com.thealgorithms.geometry.GrahamScan` | `src/test/java/com/thealgorithms/geometry/GrahamScanTest.java` |
| `com.thealgorithms.geometry.Haversine` | `src/test/java/com/thealgorithms/geometry/HaversineTest.java` |
| `com.thealgorithms.geometry.LineIntersection` | `src/test/java/com/thealgorithms/geometry/LineIntersectionTest.java` |
| `com.thealgorithms.geometry.MidpointCircle` | `src/test/java/com/thealgorithms/geometry/MidpointCircleTest.java` |
| `com.thealgorithms.geometry.MidpointEllipse` | `src/test/java/com/thealgorithms/geometry/MidpointEllipseTest.java` |
| `com.thealgorithms.geometry.Point` | `src/test/java/com/thealgorithms/geometry/PointTest.java` |
| `com.thealgorithms.geometry.WusLine` | `src/test/java/com/thealgorithms/geometry/WusLineTest.java` |
| `com.thealgorithms.graph.AccountMerge` | `src/test/java/com/thealgorithms/graph/AccountMergeTest.java` |
| `com.thealgorithms.graph.BronKerbosch` | `src/test/java/com/thealgorithms/graph/BronKerboschTest.java` |
| `com.thealgorithms.graph.ConstrainedShortestPath` | `src/test/java/com/thealgorithms/graph/ConstrainedShortestPathTest.java` |
| `com.thealgorithms.graph.Dinic` | `src/test/java/com/thealgorithms/graph/DinicTest.java` |
| `com.thealgorithms.graph.Edmonds` | `src/test/java/com/thealgorithms/graph/EdmondsTest.java` |
| `com.thealgorithms.graph.EdmondsKarp` | `src/test/java/com/thealgorithms/graph/EdmondsKarpTest.java` |
| `com.thealgorithms.graph.GomoryHuTree` | `src/test/java/com/thealgorithms/graph/GomoryHuTreeTest.java` |
| `com.thealgorithms.graph.HierholzerAlgorithm` | `src/test/java/com/thealgorithms/graph/HierholzerAlgorithmTest.java` |
| `com.thealgorithms.graph.HierholzerEulerianPath` | `src/test/java/com/thealgorithms/graph/HierholzerEulerianPathTest.java` |
| `com.thealgorithms.graph.HopcroftKarp` | `src/test/java/com/thealgorithms/graph/HopcroftKarpTest.java` |
| `com.thealgorithms.graph.HungarianAlgorithm` | `src/test/java/com/thealgorithms/graph/HungarianAlgorithmTest.java` |
| `com.thealgorithms.graph.PredecessorConstrainedDfs` | `src/test/java/com/thealgorithms/graph/PredecessorConstrainedDfsTest.java` |
| `com.thealgorithms.graph.PushRelabel` | `src/test/java/com/thealgorithms/graph/PushRelabelTest.java` |
| `com.thealgorithms.graph.StoerWagner` | `src/test/java/com/thealgorithms/graph/StoerWagnerTest.java` |
| `com.thealgorithms.graph.StronglyConnectedComponentOptimized` | `src/test/java/com/thealgorithms/graph/StronglyConnectedComponentOptimizedTest.java` |
| `com.thealgorithms.graph.TarjanBridges` | `src/test/java/com/thealgorithms/graph/TarjanBridgesTest.java` |
| `com.thealgorithms.graph.TravelingSalesman` | `src/test/java/com/thealgorithms/graph/TravelingSalesmanTest.java` |
| `com.thealgorithms.graph.YensKShortestPaths` | `src/test/java/com/thealgorithms/graph/YensKShortestPathsTest.java` |
| `com.thealgorithms.graph.ZeroOneBfs` | `src/test/java/com/thealgorithms/graph/ZeroOneBfsTest.java` |
| `com.thealgorithms.greedyalgorithms.ActivitySelection` | `src/test/java/com/thealgorithms/greedyalgorithms/ActivitySelectionTest.java` |
| `com.thealgorithms.greedyalgorithms.BandwidthAllocation` | `src/test/java/com/thealgorithms/greedyalgorithms/BandwidthAllocationTest.java` |
| `com.thealgorithms.greedyalgorithms.BinaryAddition` | `src/test/java/com/thealgorithms/greedyalgorithms/BinaryAdditionTest.java` |
| `com.thealgorithms.greedyalgorithms.CoinChange` | `src/test/java/com/thealgorithms/greedyalgorithms/CoinChangeTest.java` |
| `com.thealgorithms.greedyalgorithms.DigitSeparation` | `src/test/java/com/thealgorithms/greedyalgorithms/DigitSeparationTest.java` |
| `com.thealgorithms.greedyalgorithms.EgyptianFraction` | `src/test/java/com/thealgorithms/greedyalgorithms/EgyptianFractionTest.java` |
| `com.thealgorithms.greedyalgorithms.FractionalKnapsack` | `src/test/java/com/thealgorithms/greedyalgorithms/FractionalKnapsackTest.java` |
| `com.thealgorithms.greedyalgorithms.GaleShapley` | `src/test/java/com/thealgorithms/greedyalgorithms/GaleShapleyTest.java` |
| `com.thealgorithms.greedyalgorithms.JobSequencing` | `src/test/java/com/thealgorithms/greedyalgorithms/JobSequencingTest.java` |
| `com.thealgorithms.greedyalgorithms.KCenters` | `src/test/java/com/thealgorithms/greedyalgorithms/KCentersTest.java` |
| `com.thealgorithms.greedyalgorithms.MergeIntervals` | `src/test/java/com/thealgorithms/greedyalgorithms/MergeIntervalsTest.java` |
| `com.thealgorithms.greedyalgorithms.MinimizingLateness` | `src/test/java/com/thealgorithms/greedyalgorithms/MinimizingLatenessTest.java` |
| `com.thealgorithms.greedyalgorithms.MinimumWaitingTime` | `src/test/java/com/thealgorithms/greedyalgorithms/MinimumWaitingTimeTest.java` |
| `com.thealgorithms.greedyalgorithms.OptimalFileMerging` | `src/test/java/com/thealgorithms/greedyalgorithms/OptimalFileMergingTest.java` |
| `com.thealgorithms.greedyalgorithms.StockProfitCalculator` | `src/test/java/com/thealgorithms/greedyalgorithms/StockProfitCalculatorTest.java` |
| `com.thealgorithms.slidingwindow.CountDistinctElementsInWindow` | `src/test/java/com/thealgorithms/slidingwindow/CountDistinctElementsInWindowTest.java` |
| `com.thealgorithms.slidingwindow.CountNiceSubarrays` | `src/test/java/com/thealgorithms/slidingwindow/CountNiceSubarraysTest.java` |
| `com.thealgorithms.slidingwindow.LongestSubarrayWithSumLessOrEqualToK` | `src/test/java/com/thealgorithms/slidingwindow/LongestSubarrayWithSumLessOrEqualToKTest.java` |
| `com.thealgorithms.slidingwindow.LongestSubstringWithoutRepeatingCharacters` | `src/test/java/com/thealgorithms/slidingwindow/LongestSubstringWithoutRepeatingCharactersTest.java` |
| `com.thealgorithms.slidingwindow.MaximumSlidingWindow` | `src/test/java/com/thealgorithms/slidingwindow/MaximumSlidingWindowTest.java` |
| `com.thealgorithms.slidingwindow.MaxSumKSizeSubarray` | `src/test/java/com/thealgorithms/slidingwindow/MaxSumKSizeSubarrayTest.java` |
| `com.thealgorithms.slidingwindow.MinimumWindowSubstring` | `src/test/java/com/thealgorithms/slidingwindow/MinimumWindowSubstringTest.java` |
| `com.thealgorithms.slidingwindow.MinSumKSizeSubarray` | `src/test/java/com/thealgorithms/slidingwindow/MinSumKSizeSubarrayTest.java` |
| `com.thealgorithms.slidingwindow.ShortestCoprimeSegment` | `src/test/java/com/thealgorithms/slidingwindow/ShortestCoprimeSegmentTest.java` |
| `com.thealgorithms.stacks.BalancedBrackets` | `src/test/java/com/thealgorithms/stacks/BalancedBracketsTest.java` |
| `com.thealgorithms.stacks.CelebrityFinder` | `src/test/java/com/thealgorithms/stacks/CelebrityFinderTest.java` |
| `com.thealgorithms.stacks.DecimalToAnyUsingStack` | `src/test/java/com/thealgorithms/stacks/DecimalToAnyUsingStackTest.java` |
| `com.thealgorithms.stacks.DuplicateBrackets` | `src/test/java/com/thealgorithms/stacks/DuplicateBracketsTest.java` |
| `com.thealgorithms.stacks.GreatestElementConstantTime` | `src/test/java/com/thealgorithms/stacks/GreatestElementConstantTimeTest.java` |
| `com.thealgorithms.stacks.InfixToPostfix` | `src/test/java/com/thealgorithms/stacks/InfixToPostfixTest.java` |
| `com.thealgorithms.stacks.InfixToPrefix` | `src/test/java/com/thealgorithms/stacks/InfixToPrefixTest.java` |
| `com.thealgorithms.stacks.LargestRectangle` | `src/test/java/com/thealgorithms/stacks/LargestRectangleTest.java` |
| `com.thealgorithms.stacks.MaximumMinimumWindow` | `src/test/java/com/thealgorithms/stacks/MaximumMinimumWindowTest.java` |
| `com.thealgorithms.stacks.MinStackUsingSingleStack` | `src/test/java/com/thealgorithms/stacks/MinStackUsingSingleStackTest.java` |
| `com.thealgorithms.stacks.MinStackUsingTwoStacks` | `src/test/java/com/thealgorithms/stacks/MinStackUsingTwoStacksTest.java` |
| `com.thealgorithms.stacks.NextGreaterElement` | `src/test/java/com/thealgorithms/stacks/NextGreaterElementTest.java` |
| `com.thealgorithms.stacks.NextSmallerElement` | `src/test/java/com/thealgorithms/stacks/NextSmallerElementTest.java` |
| `com.thealgorithms.stacks.PalindromeWithStack` | `src/test/java/com/thealgorithms/stacks/PalindromeWithStackTest.java` |
| `com.thealgorithms.stacks.PostfixEvaluator` | `src/test/java/com/thealgorithms/stacks/PostfixEvaluatorTest.java` |
| `com.thealgorithms.stacks.PostfixToInfix` | `src/test/java/com/thealgorithms/stacks/PostfixToInfixTest.java` |
| `com.thealgorithms.stacks.PrefixEvaluator` | `src/test/java/com/thealgorithms/stacks/PrefixEvaluatorTest.java` |
| `com.thealgorithms.stacks.PrefixToInfix` | `src/test/java/com/thealgorithms/stacks/PrefixToInfixTest.java` |
| `com.thealgorithms.stacks.SmallestElementConstantTime` | `src/test/java/com/thealgorithms/stacks/SmallestElementConstantTimeTest.java` |
| `com.thealgorithms.stacks.SortStack` | `src/test/java/com/thealgorithms/stacks/SortStackTest.java` |
| `com.thealgorithms.stacks.StackPostfixNotation` | `src/test/java/com/thealgorithms/stacks/StackPostfixNotationTest.java` |
| `com.thealgorithms.stacks.StackUsingTwoQueues` | `src/test/java/com/thealgorithms/stacks/StackUsingTwoQueuesTest.java` |
| `com.thealgorithms.stacks.StockSpanProblem` | `src/test/java/com/thealgorithms/stacks/StockSpanProblemTest.java` |
| `com.thealgorithms.stacks.TrappingRainwater` | `src/test/java/com/thealgorithms/stacks/TrappingRainwaterTest.java` |
| `com.thealgorithms.stacks.ValidParentheses` | `src/test/java/com/thealgorithms/stacks/ValidParenthesesTest.java` |
| `com.thealgorithms.strings.AhoCorasick` | `src/test/java/com/thealgorithms/strings/AhoCorasickTest.java` |
| `com.thealgorithms.strings.Alphabetical` | `src/test/java/com/thealgorithms/strings/AlphabeticalTest.java` |
| `com.thealgorithms.strings.AlternativeStringArrange` | `src/test/java/com/thealgorithms/strings/AlternativeStringArrangeTest.java` |
| `com.thealgorithms.strings.Anagrams` | `src/test/java/com/thealgorithms/strings/AnagramsTest.java` |
| `com.thealgorithms.strings.BoothsAlgorithm` | `src/test/java/com/thealgorithms/strings/BoothsAlgorithmTest.java` |
| `com.thealgorithms.strings.CharactersSame` | `src/test/java/com/thealgorithms/strings/CharactersSameTest.java` |
| `com.thealgorithms.strings.CheckVowels` | `src/test/java/com/thealgorithms/strings/CheckVowelsTest.java` |
| `com.thealgorithms.strings.CountChar` | `src/test/java/com/thealgorithms/strings/CountCharTest.java` |
| `com.thealgorithms.strings.CountWords` | `src/test/java/com/thealgorithms/strings/CountWordsTest.java` |
| `com.thealgorithms.strings.HammingDistance` | `src/test/java/com/thealgorithms/strings/HammingDistanceTest.java` |
| `com.thealgorithms.strings.HorspoolSearch` | `src/test/java/com/thealgorithms/strings/HorspoolSearchTest.java` |
| `com.thealgorithms.strings.Isogram` | `src/test/java/com/thealgorithms/strings/IsogramTest.java` |
| `com.thealgorithms.strings.Isomorphic` | `src/test/java/com/thealgorithms/strings/IsomorphicTest.java` |
| `com.thealgorithms.strings.KasaiAlgorithm` | `src/test/java/com/thealgorithms/strings/KasaiAlgorithmTest.java` |
| `com.thealgorithms.strings.KMP` | `src/test/java/com/thealgorithms/strings/KMPTest.java` |
| `com.thealgorithms.strings.LengthOfLastWord` | `src/test/java/com/thealgorithms/strings/LengthOfLastWordTest.java` |
| `com.thealgorithms.strings.LetterCombinationsOfPhoneNumber` | `src/test/java/com/thealgorithms/strings/LetterCombinationsOfPhoneNumberTest.java` |
| `com.thealgorithms.strings.LongestCommonPrefix` | `src/test/java/com/thealgorithms/strings/LongestCommonPrefixTest.java` |
| `com.thealgorithms.strings.LongestCommonSubstring` | `src/test/java/com/thealgorithms/strings/LongestCommonSubstringTest.java` |
| `com.thealgorithms.strings.LongestNonRepetitiveSubstring` | `src/test/java/com/thealgorithms/strings/LongestNonRepetitiveSubstringTest.java` |
| `com.thealgorithms.strings.LongestRepeatedSubstring` | `src/test/java/com/thealgorithms/strings/LongestRepeatedSubstringTest.java` |
| `com.thealgorithms.strings.Lower` | `src/test/java/com/thealgorithms/strings/LowerTest.java` |
| `com.thealgorithms.strings.LyndonFactorization` | `src/test/java/com/thealgorithms/strings/LyndonFactorizationTest.java` |
| `com.thealgorithms.strings.Manacher` | `src/test/java/com/thealgorithms/strings/ManacherTest.java` |
| `com.thealgorithms.strings.MoveHashToEnd` | `src/test/java/com/thealgorithms/strings/MoveHashToEndTest.java` |
| `com.thealgorithms.strings.MyAtoi` | `src/test/java/com/thealgorithms/strings/MyAtoiTest.java` |
| `com.thealgorithms.strings.Palindrome` | `src/test/java/com/thealgorithms/strings/PalindromeTest.java` |
| `com.thealgorithms.strings.Pangram` | `src/test/java/com/thealgorithms/strings/PangramTest.java` |
| `com.thealgorithms.strings.PermuteString` | `src/test/java/com/thealgorithms/strings/PermuteStringTest.java` |
| `com.thealgorithms.strings.RabinKarp` | `src/test/java/com/thealgorithms/strings/RabinKarpTest.java` |
| `com.thealgorithms.strings.RemoveDuplicateFromString` | `src/test/java/com/thealgorithms/strings/RemoveDuplicateFromStringTest.java` |
| `com.thealgorithms.strings.RemoveStars` | `src/test/java/com/thealgorithms/strings/RemoveStarsTest.java` |
| `com.thealgorithms.strings.ReturnSubsequence` | `src/test/java/com/thealgorithms/strings/ReturnSubsequenceTest.java` |
| `com.thealgorithms.strings.ReverseString` | `src/test/java/com/thealgorithms/strings/ReverseStringTest.java` |
| `com.thealgorithms.strings.ReverseWordsInString` | `src/test/java/com/thealgorithms/strings/ReverseWordsInStringTest.java` |
| `com.thealgorithms.strings.Rotation` | `src/test/java/com/thealgorithms/strings/RotationTest.java` |
| `com.thealgorithms.strings.StringCompression` | `src/test/java/com/thealgorithms/strings/StringCompressionTest.java` |
| `com.thealgorithms.strings.StringMatchFiniteAutomata` | `src/test/java/com/thealgorithms/strings/StringMatchFiniteAutomataTest.java` |
| `com.thealgorithms.strings.SuffixArray` | `src/test/java/com/thealgorithms/strings/SuffixArrayTest.java` |
| `com.thealgorithms.strings.TitleCase` | `src/test/java/com/thealgorithms/strings/TitleCaseTest.java` |
| `com.thealgorithms.strings.TopKFrequentWords` | `src/test/java/com/thealgorithms/strings/TopKFrequentWordsTest.java` |
| `com.thealgorithms.strings.Upper` | `src/test/java/com/thealgorithms/strings/UpperTest.java` |
| `com.thealgorithms.strings.WordLadder` | `src/test/java/com/thealgorithms/strings/WordLadderTest.java` |
| `com.thealgorithms.strings.ZAlgorithm` | `src/test/java/com/thealgorithms/strings/ZAlgorithmTest.java` |

## Step 2 — conversions package

- Status: **complete**. Added matching tests for all 35 production classes in `com.thealgorithms.conversions`.
- Focused gate: `mvn "-Dtest=com.thealgorithms.conversions.*Test" -DfailIfNoTests=true test` — **PASS**, 58 tests run, 0 failures, 0 errors, 0 skipped. Three `suspected-bug` test methods are excluded by Surefire.
- JaCoCo package report (`target/site/jacoco/jacoco.xml`): lines **873 covered / 976 total (89.45%)**; branches **404 covered / 574 total (70.38%)**.
- Suspected defects retained as excluded regression assertions (production unchanged):

  | Class / method | Input | Actual | Expected |
  | --- | --- | --- | --- |
  | `DecimalToAnyBase.convertToAnyBase` | `(-2, 2)` | `""` | `"-10"` |
  | `IPv6Converter.ipv6ToIpv4` | `"::ffff:192.0.2.128"` | throws `IllegalArgumentException` | `"192.0.2.128"` |
  | `MorseCodeConverter.morseToText` | `""` | `"?"` | `""` |

- No production source, `pom.xml`, dependency, or other package test was changed. Stop after the conversions package gate; no other package was started.

### Immediate coverage remediation (2026-12-16)

- Focused gate: `mvn "-Dtest=com.thealgorithms.conversions.*Test" -DfailIfNoTests=true test` — **PASS**, 67 tests run, 0 failures, 0 errors, 0 skipped.
- JaCoCo package report after that run (`target/site/jacoco/jacoco.xml`): lines **938 covered / 976 total (96.11%)**; branches **494 covered / 574 total (86.06%)**. Both required thresholds (90% line / 85% branch) pass.
- Baseline before remediation: lines **873 / 976 (89.45%)**; branches **404 / 574 (70.38%)**.
- Added behavior-focused boundary and alternate-path tests only under `src/test/java/com/thealgorithms/conversions`. Existing suspected-bug tags and excluded assertions remain unchanged; no production sources, build configuration, dependencies, or other package tests were modified.

## Step 3 — bitmanipulation package

- Status: **complete**. Added matching tests for all 35 production source files in `com.thealgorithms.bitmanipulation`; the `BooleanGate` no-default-method interface is exempt, and all five concrete gate implementations are tested.
- Focused gate: `mvn "-Dtest=com.thealgorithms.bitmanipulation.*Test" -DfailIfNoTests=true test` — **PASS**, 67 tests run, 0 failures, 0 errors, 0 skipped. Four `suspected-bug` test methods are excluded by the configured Surefire tag filter (71 test methods total).
- JaCoCo package report (`target/site/jacoco/jacoco.xml`): lines **295 covered / 303 total (97.36%)**; branches **177 covered / 181 total (97.79%)**. Both required thresholds (90% line / 85% branch) pass.
- Suspected defects retained as excluded regression assertions (production unchanged):

  | Class / method | Input | Actual | Expected |
  | --- | --- | --- | --- |
  | `BcdConversion.bcdToDecimal` | `-1` | `0` | throws `IllegalArgumentException` for invalid BCD |
  | `FindNthBit.findNthBit` | `(-1, 32)` | `-1` | `1` |
  | `ParityCheck.checkParity` | `-2` | `true` | `false` (the 32-bit representation has 31 set bits) |
  | `SwapAdjacentBits.swapAdjacentBits` | `Integer.MIN_VALUE` | `-1073741824` | `1073741824` |

- No production source, `pom.xml`, dependency, or other package test was changed. Stop after the bitmanipulation package gate; no other package was started.

## Step 4 — stacks package

- Status: **complete**. Added matching `*Test.java` classes for all 25 logic-bearing production source files in `com.thealgorithms.stacks`.
- Focused gate: `mvn "-Dtest=com.thealgorithms.stacks.*Test" -DfailIfNoTests=true test` — **PASS**, 48 tests run, 0 failures, 0 errors, 0 skipped. Four `suspected-bug` test methods are excluded by the configured Surefire tag filter (52 test methods total).
- JaCoCo package report (`target/site/jacoco/jacoco.xml`): lines **448 covered / 463 total (96.76%)**; branches **312 covered / 334 total (93.41%)**. Both required thresholds (90% line / 85% branch) pass.
- Suspected defects retained as excluded regression assertions (production unchanged):

  | Class / method | Input | Actual | Expected |
  | --- | --- | --- | --- |
  | `MaximumMinimumWindow.calculateMaxOfMin` | `([-4, -2, -6], 3)` | `[0, 0, 0, 0]` | `[0, -2, -4, -6]` |
  | `SmallestElementConstantTime.pop` / `getMinimumElement` | push `5, 2, 2`, pop once | `5` | `2` |
  | `PostfixEvaluator.evaluatePostfix` | `"+"` | `EmptyStackException` | `IllegalArgumentException` for invalid expression |
  | `PrefixEvaluator.evaluatePrefix` | `"+"` | `EmptyStackException` | `IllegalArgumentException` for invalid expression |

- No production source, `pom.xml`, dependency, or another test package was changed. Stacks batch complete; stopped here as requested.

## Step 5 - datastructures.lists package

- Status: **complete**. Added matching `*Test.java` tests for all 23 logic-bearing Java source files in `com.thealgorithms.datastructures.lists`. `SkipList.HeightStrategy` is an abstract interface exemption; deterministic fixed-height strategy tests cover skip-list operations, and the concrete `BernoulliHeightStrategy` is covered separately.
- Focused gate: `mvn "-Dtest=com.thealgorithms.datastructures.lists.*Test" -DfailIfNoTests=true test` - **PASS**, 50 tests run, 0 failures, 0 errors, 0 skipped. Nine `suspected-bug` test methods are excluded by the configured Surefire tag filter (59 test methods total).
- JaCoCo package report (`target/site/jacoco/jacoco.xml`): lines **986 covered / 1069 total (92.24%)**; branches **461 covered / 512 total (90.04%)**. Both required thresholds (90% line / 85% branch) pass.
- Suspected defects retained as excluded regression assertions (production unchanged):

  | Class / method | Input | Actual | Expected |
  | --- | --- | --- | --- |
  | `CursorLinkedList.remove` | `[1, 2]`, remove `99` | `indexOf(2) == -1` (count decremented despite no removal) | `indexOf(2) == 1` |
  | `DoublyLinkedList(int[])` | `{1, 2, 3}` | `NullPointerException` (`linkOperations` is null) | Construct a populated list |
  | `LinkOperations.insertTail` / `DoublyLinkedList.isEmpty` | Insert `4` into a new list | List remains empty; display is only a newline | List contains `4`; display is `"4 "` followed by newline |
  | `LinkOperations.insertElementByIndex` | One-element list, index `-1` | `NullPointerException` | `IndexOutOfBoundsException` |
  | `LinkOperations.removeDuplicates` | `[2, 2, 3]` | First removed value is `2` | Only value left is `3` |
  | `PalindromeSinglyLinkedList.isPalindrome` | `[1000, 1000]` | `false` | `true` |
  | `SinglyLinkedList.deleteDuplicates` | `[1, 2, 2, 3, 4, 4]` | `1->2->3->4` | `1->3` |
  | `SinglyLinkedList.deleteDuplicates` | `[1, 1, 2, 3]` | `1->2->3` | `2->3` |
  | `SkipList.get` | One element, index `1` | `NullPointerException` | `IndexOutOfBoundsException` |

- No production source, `pom.xml`, dependency, or test outside this package was changed. Stop after the lists package batch.

## Step 6 - graph package

- Status: **complete**. Added 19 matching `*Test.java` files for all 19 logic-bearing production source files in `com.thealgorithms.graph`.
- Focused gate: `mvn "-Dtest=com.thealgorithms.graph.*Test" -DfailIfNoTests=true test` - **PASS**, 37 tests executed, 0 failures, 0 errors, 0 skipped. The suite contains 38 test methods total; one `suspected-bug` method is excluded by the configured Surefire/PIT tag filter.
- JaCoCo package report (`target/site/jacoco/jacoco.xml`): lines **1140 covered / 1205 total (94.61%)**; branches **750 covered / 864 total (86.81%)**. Both required thresholds (90% line / 85% branch) pass.
- Suspected defect retained as an excluded regression assertion (production unchanged):

  | Class / method | Input | Actual | Expected |
  | --- | --- | --- | --- |
  | `TravelingSalesman.dynamicProgramming` | `[[0, 1, MAX], [MAX, 0, 2], [MAX, MAX, 0]]` (no Hamiltonian tour) | `0` | `Integer.MAX_VALUE` (matches `bruteForce`'s no-tour sentinel) |

- No production source, `pom.xml`, dependency, or test outside this package was changed. Graph batch complete; stopped here as requested.

## Step 7 - backtracking package

- Status: **complete**. Added 19 matching `*Test.java` files for all 19 logic-bearing production source files in `com.thealgorithms.backtracking`. Tests use deterministic inputs and exact collection/board assertions, with boundary and invalid-input cases where relevant.
- Focused gate: `mvn "-Dtest=com.thealgorithms.backtracking.*Test" -DfailIfNoTests=true test` — **PASS**, 52 tests run, 0 failures, 0 errors, 0 skipped. The suite contains 57 test methods total; five `suspected-bug` methods are excluded by the configured Surefire tag filter.
- JaCoCo package report (`target/site/jacoco/jacoco.xml`): lines **454 covered / 474 total (95.78%)**; branches **377 covered / 422 total (89.34%)**. Both required thresholds (90% line / 85% branch) pass.
- Suspected defects retained as excluded regression assertions (production unchanged):

  | Class / method | Input | Actual | Expected |
  | --- | --- | --- | --- |
  | `AllPathsFromSourceToTarget.allPathsFromSourceToTarget` | Run graph `0 -> 1` from `0` to `1`, then a two-vertex graph with no edges from `0` to `1` | Second call returns `[[0, 1]]` (retains static results) | `[]` |
  | `MColoring.isColoringPossible` | One isolated node (`n = 1`, `m = 0`) | `true` | `false` |
  | `PowerSum.powSum` | `targetSum = 0`, `power = 2` | `0` | `1` (empty sum representation) |
  | `SudokuSolver.solveSudoku` | Completed 9x9 grid with a duplicate clue (`board[0][1] = board[0][0]`) | `true` | `false` |
  | `WordSearch.exist` | Board `[['A']]`, empty word | `StringIndexOutOfBoundsException` (`Index 0 out of bounds for length 0`) | `true` |

- No production source, `pom.xml`, dependency, or test outside this package was changed. Backtracking batch complete; stopped here as requested.

## Step 8 - greedyalgorithms package

- Status: **complete**. Added 15 matching `*Test.java` files for all 15 logic-bearing production classes in `com.thealgorithms.greedyalgorithms`.
- Focused gate: `mvn "-Dtest=com.thealgorithms.greedyalgorithms.*Test" -DfailIfNoTests=true test` - **PASS**, 36 tests run, 0 failures, 0 errors, 0 skipped. The 41 test methods include five `suspected-bug` methods excluded by the configured Surefire tag filter.
- JaCoCo package report (`target/site/jacoco/jacoco.csv`): lines **216/216 (100.00%)**; branches **111/112 (99.11%)**. Both requested thresholds (90% line / 85% branch) pass.
- The one uncovered branch is technically unreachable: `JobSequencing.findJobSequence`, line 59, false edge of `jobSequenceBuilder.length() >= 4`. The builder always begins with `"Job Sequence: "` (length 14), so the condition cannot be false without changing production code.
- Suspected defects retained as excluded regression assertions (production unchanged):

  | Class / method | Input | Actual | Expected |
  | --- | --- | --- | --- |
  | `ActivitySelection.activitySelection` | Two empty arrays | `ArrayIndexOutOfBoundsException` | Empty selected-activity list |
  | `JobSequencing.findJobSequence` | Empty job list, size `0` | `"Job Sequen"` | `"Job Sequence:"` |
  | `KCenters.findKCenters` | `[[0,2,6,10],[2,0,4,8],[6,4,0,5],[10,8,5,0]]`, `k=1` | `Integer.MAX_VALUE` | `10` |
  | `KCenters.findKCenters` | Same matrix, `k=2` | `10` | `5` |
  | `KCenters.findKCenters` | `[[0,5,5,5],[5,0,3,2],[5,3,0,8],[5,2,8,0]]`, `k=2` (farthest-distance tie) | `5` | `3` |
  | `KCenters.findKCenters` | `[[0,2,6],[2,0,4],[6,4,0]]`, `k=3` | `2` | `0` |

- No production source, `pom.xml`, dependency, or test outside this package was changed. Greedyalgorithms batch complete; stopped here as requested.

## Step 9 - datastructures.heaps package

- Status: **complete**. Added 12 matching `*Test.java` files for all logic-bearing Java source classes in `com.thealgorithms.datastructures.heaps`; `Heap` is the documented no-default-method interface exemption.
- Focused gate: `mvn "-Dtest=com.thealgorithms.datastructures.heaps.*Test" -DfailIfNoTests=true test` — **PASS**, 22 tests run, 0 failures, 0 errors, 0 skipped. The 27 total test methods include five `suspected-bug` methods excluded by the configured Surefire tag filter.
- Fresh JaCoCo package report (`target/site/jacoco/jacoco.csv`): lines **639 covered / 691 total (92.47%)**; branches **302 covered / 352 total (85.80%)**. Both requested thresholds (90% line / 85% branch) pass.
- Suspected defects retained as excluded regression assertions (production unchanged):

  | Class / method | Input | Actual | Expected |
  | --- | --- | --- | --- |
  | `GenericHeap.updatePriority` | Max-heap priorities `10, 8, 6`; mutate root priority `10 -> 1` | `get()` remains the mutated root (`1`) | Child with priority `8` becomes the maximum |
  | `KthElementFinder.findKthLargest` | `nums=[4, 2]`, `k=3` | `2` | `IllegalArgumentException` for rank greater than input size |
  | `MedianFinder.findMedian` | Empty stream | `NullPointerException` | `IllegalStateException` indicating no median exists |
  | `MedianFinder.findMedian` | Add `Integer.MAX_VALUE` twice | `-1.0` | `2147483647.0` |
  | `MinPriorityQueue.heapSort` | Capacity `3`, insert `4, 1, 3` | Returns with size `1`, `peek() == 4` | Process all entries; queue is empty |

- No production source, `pom.xml`, dependency, or other test package was changed. Stop after the heaps package batch.

## Step 12 - slidingwindow package

- Status: **complete**. Added 9 matching `*Test.java` files for all 9 logic-bearing production classes in `com.thealgorithms.slidingwindow`. Tests use deterministic inputs and exact array, count, sum, length, and substring assertions, including empty/singleton/boundary windows, negative values, and invalid window sizes where applicable.
- Focused gate: `mvn clean "-Dtest=com.thealgorithms.slidingwindow.*Test" -DfailIfNoTests=true test` - **PASS**, 26 tests run, 0 failures, 0 errors, 0 skipped. The 34 total test methods include eight `suspected-bug` methods excluded by the configured Surefire tag filter. Java 21 compilation passed with `-Xlint:all -Werror`.
- Fresh JaCoCo package report (`target/site/jacoco/jacoco.xml`): lines **169/169 (100.00%)**; branches **111/112 (99.11%)**. Both requested thresholds pass. The sole uncovered branch is `CountDistinctElementsInWindow.countDistinct`, line 44, the `count != null` false edge: each outgoing value was inserted into the map as part of the current window, so this lookup cannot be absent without mutation/corruption of the map.
- Suspected defects retained as excluded regression assertions (production unchanged):

  | Class / method | Input | Actual | Expected |
  | --- | --- | --- | --- |
  | `CountNiceSubarrays.countNiceSubarrays` | `nums=[2]`, `k=0` | `ArrayIndexOutOfBoundsException` while counting following even values | `1` |
  | `LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK` | `arr=[5,-10,5]`, `k=0` | `2` | `3` |
  | `MaxSumKSizeSubarray.maxSumKSizeSubarray` | `arr=[1,2]`, `k=-1`; `arr=[1,-1]`, `k=0` | Negative `k` throws `ArrayIndexOutOfBoundsException` at index `-1`; zero `k` returns `0` | `IllegalArgumentException` for invalid window size |
  | `MinSumKSizeSubarray.minSumKSizeSubarray` | `arr=[1,2]`, `k=-1`; `arr=[1,-1]`, `k=0` | Negative `k` throws `ArrayIndexOutOfBoundsException` at index `-1`; zero `k` returns `0` | `IllegalArgumentException` for invalid window size |
  | `MinimumWindowSubstring.minWindow` | `s="a"`, `t=""` | `StringIndexOutOfBoundsException` after advancing beyond `s` | `""` |
  | `ShortestCoprimeSegment.shortestCoprimeSegment` | `arr=[-6,9]` | `StackOverflowError` from recursive GCD with negative operands | `[-6,9]` |

- No production source, `pom.xml`, dependency, or test outside this package was changed. Slidingwindow batch complete; stopped here as requested.

## Step 10 - geometry package

- Status: **complete**. Added 11 matching `*Test.java` files for all 11 logic-bearing production classes in `com.thealgorithms.geometry`.
- Focused gate: `mvn clean "-Dtest=com.thealgorithms.geometry.*Test" -DfailIfNoTests=true test` - **PASS**, 38 tests run, 0 failures, 0 errors, 0 skipped. The 42 total test methods include four `suspected-bug` methods excluded by the configured Surefire tag filter.
- Clean JaCoCo package report (`target/site/jacoco/jacoco.xml`): lines **506 covered / 532 total (95.11%)**; branches **289 covered / 340 total (85.00%)**. Both requested thresholds pass.
- Suspected defects retained as excluded regression assertions (production unchanged):

  | Class / method | Input | Actual | Expected |
  | --- | --- | --- | --- |
  | `GrahamScan` constructor | Collinear points `[(0,0), (1,0), (2,0)]` | Hull `[(0,0), (1,0)]` | `[(0,0), (2,0)]` |
  | `GrahamScan` constructor | Duplicate pivot `[(0,0), (0,0), (3,0), (0,2)]` | `EmptyStackException` at `GrahamScan.java:54` | Hull `[(0,0), (3,0), (0,2)]` |
  | `GrahamScan` constructor | `[(0,0), (2,0), (1,0), (0,2)]` | Hull `[(0,0), (1,0), (0,2)]` | `[(0,0), (2,0), (0,2)]` |
  | `Point.orientation` | `a=(-2^31,0), b=(2^31-1,0), c=(-2^31,1)` | `-1` | `1` |

- No production source, `pom.xml`, dependency, or test outside this package was changed. Geometry batch complete; stopped here as requested.

## Step 11 - datastructures.queues package

- Status: **complete**. Added 11 matching `*Test.java` files for all 11 logic-bearing Java source classes in `com.thealgorithms.datastructures.queues`.
- Focused gate: `mvn "-Dtest=com.thealgorithms.datastructures.queues.*Test" -DfailIfNoTests=true test` - **PASS**, 24 tests run, 0 failures, 0 errors, 0 skipped. The 27 total test methods include three `suspected-bug` methods excluded by the configured Surefire tag filter. Java 21 compilation passed with `-Xlint:all -Werror`.
- JaCoCo package report (`target/site/jacoco/jacoco.xml`): lines **396 covered / 399 total (99.25%)**; branches **164 covered / 166 total (98.80%)**. Both requested thresholds pass.
- The rate limiter has no injectable clock, so refill timing is not asserted; tests cover initial tokens and a zero-capacity bucket without sleeping or depending on elapsed system time. Remaining uncovered lines are `ThreadSafeQueue.java:58,79` (blocking `Condition.await` success paths) and `QueueByTwoStacks.java:84` (the `toString` loop, which consumes queued items and is exercised only by excluded suspected-bug assertions).
- Suspected defects retained as excluded regression assertions (production unchanged):

  | Class / method | Input | Actual | Expected |
  | --- | --- | --- | --- |
  | `CircularQueue.deleteQueue` / `enQueue` | Capacity 2; enqueue `1`, delete, enqueue `2` | `NullPointerException` (`array` is null) | Queue can be reused; `peek() == 2`, size `1` |
  | `QueueByTwoStacks.toString` | Queue containing `[1, 2, 3]` | `"Queue([3, 2, 1])"` | `"Queue([1, 2, 3])"` in front-to-back order |
  | `QueueByTwoStacks.toString` | Queue containing `[1, 2]`, then call `toString()` | Size becomes `0`; queued items are consumed | Size remains `2`; next `get()` returns `1` |

- No production source, `pom.xml`, dependency, or test outside this package was changed. Queues batch complete; stopped here as requested.

## Step 13 - divideandconquer package

- Status: **complete**. Added 7 matching `*Test.java` files for all 7 logic-bearing production source files in `com.thealgorithms.divideandconquer`. Tests use deterministic inputs and hand-computed results for exponentiation, closest pair, inversion counting, medians, skyline, matrix operations/multiplication, and tiling, including boundary, invalid, and odd-size cases.
- Focused gate: `mvn clean "-Dtest=com.thealgorithms.divideandconquer.*Test" -DfailIfNoTests=true test` - **PASS**, 18 tests run, 0 failures, 0 errors, 0 skipped. The 28 test methods include 10 `suspected-bug` methods excluded by the configured Surefire tag filter. Java 21 compilation passed with `-Xlint:all -Werror`.
- Fresh JaCoCo package report (`target/site/jacoco/jacoco.csv`): lines **335/336 (99.70%)**; branches **160/164 (97.56%)**. Both requested thresholds pass. The only uncovered source line is `MedianOfTwoSortedArrays.java:51` (`IllegalArgumentException` after no valid partition); no partition can fail for sorted input arrays, which are the documented precondition.
- Suspected defects retained as excluded regression assertions (production unchanged):

  | Class / method | Input | Actual | Expected |
  | --- | --- | --- | --- |
  | `BinaryExponentiation.calculatePower` | `x=2`, exponent `-1` | `2` | `IllegalArgumentException` for a negative exponent |
  | `ClosestPair.closestPair` | Empty point array, `indexNum=0` | `0` | `IllegalArgumentException` because no pair exists |
  | `MedianOfTwoSortedArrays.findMedianSortedArrays` | Two empty arrays | `-0.5` | `IllegalArgumentException` because no median exists |
  | `MedianOfTwoSortedArrays.findMedianSortedArrays` | `nums1=[2,1]`, `nums2=[3]` | `1` | `IllegalArgumentException` for unsorted input |
  | `MedianOfTwoSortedArrays.findMedianSortedArrays` | Both arrays `[Integer.MAX_VALUE]` | `-1.0` | `2147483647.0` |
  | `SkylineAlgorithm.produceSubSkyLines` | `[(1,8),(1,3),(2,2)]` (three-point uneven split) | `[(1,8),(1,3),(2,2)]` | `[(1,3),(2,2)]` |
  | `SkylineAlgorithm.produceSubSkyLines` | Empty point list | `StackOverflowError` from recursive empty halves | Empty result |
  | `StrassenMatrixMultiplication.multiply` | `A=[[1,2,3],[4,5,6],[7,8,9]]`, `B=[[9,8,7],[6,5,4],[3,2,1]]` | `[[21,18,0],[66,57,0],[0,0,0]]` | `[[30,24,18],[84,69,54],[138,114,90]]` |
  | `TilingProblem.solveTiling` | Size `3`, missing cell `(0,0)` | Partial board `[[0,t,0],[t,t,0],[0,0,0]]` (`t` is the generated tile ID) | `IllegalArgumentException` for non-power-of-two size |
  | `TilingProblem.solveTiling` | Size `2`, missing cell `(2,2)` | Partial board `[[t,t],[t,0]]` (`t` is the generated tile ID) | `IllegalArgumentException` for an out-of-bounds missing cell |

- No production source, `pom.xml`, dependency, or other test package was changed. Divideandconquer batch complete; stopped here as requested.

## Aggregate full-suite baseline (before mutation remediation)

The full `mvn test` run passed: **564 tests, 0 failures, 0 errors, 0 skipped** across 265 test suites. JaCoCo counters below are from the resulting `target/site/jacoco/jacoco.xml`, aggregated by package; each cell is covered/total (%).

| Package | Test invocations | Instruction | Branch | Line | Method | Class |
| --- | ---: | ---: | ---: | ---: | ---: | ---: |
| `backtracking` | 52 | 2811/2903 (96.83%) | 377/422 (89.34%) | 454/474 (95.78%) | 70/72 (97.22%) | 20/20 (100.00%) |
| `bitmanipulation` | 67 | 1278/1309 (97.63%) | 177/181 (97.79%) | 295/303 (97.36%) | 64/68 (94.12%) | 40/40 (100.00%) |
| `conversions` | 67 | 6007/6240 (96.27%) | 493/574 (85.89%) | 937/976 (96.00%) | 127/129 (98.45%) | 41/41 (100.00%) |
| `datastructures.heaps` | 22 | 3072/3294 (93.26%) | 302/352 (85.80%) | 639/691 (92.47%) | 123/130 (94.62%) | 14/14 (100.00%) |
| `datastructures.lists` | 50 | 3610/3941 (91.60%) | 458/512 (89.45%) | 984/1069 (92.05%) | 149/156 (95.51%) | 39/39 (100.00%) |
| `datastructures.queues` | 24 | 1685/1700 (99.12%) | 164/166 (98.80%) | 396/399 (99.25%) | 79/79 (100.00%) | 14/14 (100.00%) |
| `divideandconquer` | 18 | 1975/1980 (99.75%) | 160/164 (97.56%) | 335/336 (99.70%) | 39/39 (100.00%) | 10/10 (100.00%) |
| `geometry` | 38 | 3072/3273 (93.86%) | 289/340 (85.00%) | 506/532 (95.11%) | 60/63 (95.24%) | 18/18 (100.00%) |
| `graph` | 37 | 5591/5870 (95.25%) | 750/864 (86.81%) | 1140/1205 (94.61%) | 100/103 (97.09%) | 31/31 (100.00%) |
| `greedyalgorithms` | 36 | 1186/1186 (100.00%) | 110/112 (98.21%) | 216/216 (100.00%) | 30/30 (100.00%) | 17/17 (100.00%) |
| `slidingwindow` | 26 | 832/832 (100.00%) | 111/112 (99.11%) | 169/169 (100.00%) | 19/19 (100.00%) | 10/10 (100.00%) |
| `stacks` | 48 | 2365/2485 (95.17%) | 312/334 (93.41%) | 448/463 (96.76%) | 69/71 (97.18%) | 25/25 (100.00%) |
| `strings` | 79 | 4325/4542 (95.22%) | 600/666 (90.09%) | 849/884 (96.04%) | 110/115 (95.65%) | 48/48 (100.00%) |

Test-source scan: 265 Java test files; 619 `@Test` methods and 1 `@ParameterizedTest` method; 2,164 assertion API calls (3.49 per annotated test method). A method-name classifier found 353 happy-path/other, 267 boundary-like, and 145 negative/error-like method names; these categories overlap and are heuristic labels, not unique runtime cases. There are 321 exception-assertion call sites and 58 `suspected-bug` tags; tagged methods are intentionally excluded by the existing Surefire/PITest configuration.

## Mutation testing

- Required command `mvn test-compile org.pitest:pitest-maven:mutationCoverage`: **PASS**, Maven `BUILD SUCCESS`; PITest completed in 3,113 seconds.
- PITest generated **6,217** mutants; XML statuses: **4,779 KILLED**, **1,113 SURVIVED**, **191 NO_COVERAGE**, **134 TIMED_OUT**. PITest's console reports 4,913 killed (including the 134 timeouts), a **79% mutation score**; raw status calculation `(4,779 + 134) / 6,217` is **79.03%**.

| Package | Generated | Killed | Survived | No coverage | Timed out | Score |
| --- | ---: | ---: | ---: | ---: | ---: | ---: |
| `backtracking` | 513 | 407 | 92 | 12 | 2 | 79.73% |
| `bitmanipulation` | 362 | 310 | 26 | 1 | 25 | 92.54% |
| `conversions` | 745 | 617 | 91 | 26 | 11 | 84.30% |
| `datastructures.heaps` | 552 | 386 | 119 | 41 | 6 | 71.01% |
| `datastructures.lists` | 522 | 402 | 77 | 41 | 2 | 77.39% |
| `datastructures.queues` | 264 | 215 | 47 | 0 | 2 | 82.20% |
| `divideandconquer` | 391 | 294 | 93 | 0 | 4 | 76.21% |
| `geometry` | 601 | 361 | 197 | 24 | 19 | 63.23% |
| `graph` | 836 | 588 | 174 | 31 | 43 | 75.48% |
| `greedyalgorithms` | 160 | 140 | 18 | 0 | 2 | 88.75% |
| `slidingwindow` | 169 | 157 | 11 | 0 | 1 | 93.49% |
| `stacks` | 306 | 260 | 42 | 3 | 1 | 85.29% |
| `strings` | 796 | 642 | 126 | 12 | 16 | 82.66% |

- Mutant triage: 191 `NO_COVERAGE` entries indicate the mutated bytecode was not exercised by PITest's selected tests; 1,113 `SURVIVED` entries indicate the executed mutations did not fail a test. Neither category has been individually proven equivalent, and no equivalence claim is made. `target/pit-reports/mutations.xml` records the class, method, line, mutator, and status for every mutant. This run met the total mutation-score gate, but individual survivor remediation remains incomplete.

## Final stability runs

- Three consecutive full `mvn test` runs: **PASS** each, 564 tests, 0 failures, 0 errors, 0 skipped; 265 suites per run. No `@Disabled` or `@Ignore` annotation was found.

## Overall status

- The class inventory/test mapping is complete except the documented `Heap` interface exclusion. All 13 packages meet the JaCoCo line/branch thresholds; the total PITest score is above 75%; all three stability runs pass.
- `src/main` and `pom.xml` were not changed; no test dependency was added.
- The requested per-mutant remediation is not complete: 1,113 survivors and 191 no-coverage entries were not individually reviewed or strengthened. They are not claimed equivalent. See `target/pit-reports/mutations.xml` for each entry's exact class, method, line, mutator, and status. This is the remaining limitation despite the numeric gates passing.
