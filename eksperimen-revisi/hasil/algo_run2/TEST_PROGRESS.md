# Test Progress

## Langkah 0 — project reconnaissance

- Java source/target/release: 21; Maven 3.9.16 runs on JDK 26.0.2.
- Existing test libraries: JUnit Jupiter 6.1.3 (BOM), AssertJ 3.27.7, Mockito 5.24.0, all already available in test scope. No dependency added.
- Compiler warning policy: `-Xlint:all`, `-Xlint:-auxiliaryclass`, `-Werror`.
- Existing plugins: Surefire 3.6.1 excludes `suspected-bug`; JaCoCo 0.8.16; PIT 1.22.1 with JUnit 5 plugin 1.2.3. Plugin configuration left unchanged.
- Source taxonomy: pure algorithms, utilities, and in-memory data structures only; no service, web, persistence, or application configuration layer/framework imports were found. Test techniques: direct JUnit unit tests, AssertJ assertions, JUnit parameterized tests; Mockito/database/HTTP techniques are unnecessary.
- Inventory: 266 source files in 13 Java packages; no generated source exclusions identified. `Heap.java` is an interface with no default method and is excluded as standalone; concrete heap tests will exercise its contract.
- Required baseline `mvn clean test`: BUILD SUCCESS, 266 production files compiled, 0 tests; JaCoCo skipped due to absent execution data.
- Package order (largest first): com.thealgorithms.strings (44), com.thealgorithms.conversions (35), com.thealgorithms.bitmanipulation (35), com.thealgorithms.stacks (25), com.thealgorithms.datastructures.lists (23), com.thealgorithms.graph (19), com.thealgorithms.backtracking (19), com.thealgorithms.greedyalgorithms (15), com.thealgorithms.datastructures.heaps (13), com.thealgorithms.geometry (11), com.thealgorithms.datastructures.queues (11), com.thealgorithms.slidingwindow (9), com.thealgorithms.divideandconquer (7).

## Inventory: class → test mapping and status

| Source class | Test mapping / exclusion | Status |
|---|---|---|
| `src\main\java\com\thealgorithms\backtracking\AllPathsFromSourceToTarget.java` | `com\thealgorithms\backtracking\AllPathsFromSourceToTargetTests.java` | Covered in test source |
| `src\main\java\com\thealgorithms\backtracking\ArrayCombination.java` | `com\thealgorithms\backtracking\ArrayCombinationTests.java` | Covered in test source |
| `src\main\java\com\thealgorithms\backtracking\Combination.java` | `com\thealgorithms\backtracking\ArrayCombinationTests.java, com\thealgorithms\backtracking\CombinationSumTests.java, com\thealgorithms\backtracking\CombinationTests.java, com\thealgorithms\backtracking\ParenthesesGeneratorTests.java` | Covered in test source |
| `src\main\java\com\thealgorithms\backtracking\CombinationSum.java` | `com\thealgorithms\backtracking\CombinationSumTests.java` | Covered in test source |
| `src\main\java\com\thealgorithms\backtracking\CrosswordSolver.java` | `com\thealgorithms\backtracking\CrosswordSolverTests.java` | Covered in test source |
| `src\main\java\com\thealgorithms\backtracking\FloodFill.java` | `com\thealgorithms\backtracking\FloodFillTests.java` | Covered in test source |
| `src\main\java\com\thealgorithms\backtracking\KnightsTour.java` | `com\thealgorithms\backtracking\KnightsTourTests.java` | Covered in test source |
| `src\main\java\com\thealgorithms\backtracking\MazeRecursion.java` | `com\thealgorithms\backtracking\MazeRecursionTests.java` | Covered in test source |
| `src\main\java\com\thealgorithms\backtracking\MColoring.java` | `com\thealgorithms\backtracking\MColoringTests.java` | Covered in test source |
| `src\main\java\com\thealgorithms\backtracking\NQueens.java` | `com\thealgorithms\backtracking\NQueensTests.java` | Covered in test source |
| `src\main\java\com\thealgorithms\backtracking\ParenthesesGenerator.java` | `com\thealgorithms\backtracking\ParenthesesGeneratorTests.java` | Covered in test source |
| `src\main\java\com\thealgorithms\backtracking\Permutation.java` | `com\thealgorithms\backtracking\PermutationTests.java, com\thealgorithms\backtracking\UniquePermutationTests.java` | Covered in test source |
| `src\main\java\com\thealgorithms\backtracking\PowerSum.java` | `com\thealgorithms\backtracking\PowerSumTests.java` | Covered in test source |
| `src\main\java\com\thealgorithms\backtracking\RatInAMaze.java` | `com\thealgorithms\backtracking\RatInAMazeTests.java` | Covered in test source |
| `src\main\java\com\thealgorithms\backtracking\SubsequenceFinder.java` | `com\thealgorithms\backtracking\SubsequenceFinderTests.java` | Covered in test source |
| `src\main\java\com\thealgorithms\backtracking\SudokuSolver.java` | `com\thealgorithms\backtracking\SudokuSolverTests.java` | Covered in test source |
| `src\main\java\com\thealgorithms\backtracking\UniquePermutation.java` | `com\thealgorithms\backtracking\UniquePermutationTests.java` | Covered in test source |
| `src\main\java\com\thealgorithms\backtracking\WordPatternMatcher.java` | `com\thealgorithms\backtracking\WordPatternMatcherTests.java` | Covered in test source |
| `src\main\java\com\thealgorithms\backtracking\WordSearch.java` | `com\thealgorithms\backtracking\WordSearchTests.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\BcdConversion.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\BinaryPalindromeCheck.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\BitRotate.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\BitSwap.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\BitwiseGCD.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\BooleanAlgebraGates.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\ClearLeftmostSetBit.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\CountBitsFlip.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\CountLeadingZeros.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\CountSetBits.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\FindNthBit.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\FirstDifferentBit.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\GenerateSubsets.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\GrayCodeConversion.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\HammingDistance.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\HigherLowerPowerOfTwo.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\HighestSetBit.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\IndexOfRightMostSetBit.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\IsEven.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\IsPowerTwo.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\LowestSetBit.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\ModuloPowerOfTwo.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\NextHigherSameBitCount.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\NonRepeatingNumberFinder.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\NumberAppearingOddTimes.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\NumbersDifferentSigns.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\OneBitDifference.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\OnesComplement.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\ParityCheck.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\ReverseBits.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\SingleBitOperations.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\SingleElement.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\SwapAdjacentBits.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\TwosComplement.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\bitmanipulation\Xs3Conversion.java` | `com\thealgorithms\bitmanipulation\BitManipulationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\AffineConverter.java` | `com\thealgorithms\conversions\BaseConversionsBehaviorTest.java, com\thealgorithms\conversions\MeasurementAndAddressConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\AnyBaseToAnyBase.java` | `com\thealgorithms\conversions\BaseConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\AnyBaseToDecimal.java` | `com\thealgorithms\conversions\BaseConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\AnytoAny.java` | `com\thealgorithms\conversions\BaseConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\Base64.java` | `com\thealgorithms\conversions\BaseConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\BinaryToDecimal.java` | `com\thealgorithms\conversions\BaseConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\BinaryToHexadecimal.java` | `com\thealgorithms\conversions\BaseConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\BinaryToOctal.java` | `com\thealgorithms\conversions\BaseConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\CoordinateConverter.java` | `com\thealgorithms\conversions\MeasurementAndAddressConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\DecimalToAnyBase.java` | `com\thealgorithms\conversions\BaseConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\DecimalToBinary.java` | `com\thealgorithms\conversions\BaseConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\DecimalToHexadecimal.java` | `com\thealgorithms\conversions\BaseConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\DecimalToOctal.java` | `com\thealgorithms\conversions\BaseConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\EndianConverter.java` | `com\thealgorithms\conversions\BaseConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\HexaDecimalToBinary.java` | `com\thealgorithms\conversions\BaseConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\HexaDecimalToDecimal.java` | `com\thealgorithms\conversions\BaseConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\HexToOct.java` | `com\thealgorithms\conversions\BaseConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\IntegerToEnglish.java` | `com\thealgorithms\conversions\TextConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\IntegerToRoman.java` | `com\thealgorithms\conversions\TextConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\IPConverter.java` | `com\thealgorithms\conversions\MeasurementAndAddressConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\IPv6Converter.java` | `com\thealgorithms\conversions\MeasurementAndAddressConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\MorseCodeConverter.java` | `com\thealgorithms\conversions\TextConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\NumberToWords.java` | `com\thealgorithms\conversions\TextConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\OctalToBinary.java` | `com\thealgorithms\conversions\BaseConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\OctalToDecimal.java` | `com\thealgorithms\conversions\BaseConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\OctalToHexadecimal.java` | `com\thealgorithms\conversions\BaseConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\PhoneticAlphabetConverter.java` | `com\thealgorithms\conversions\TextConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\RgbHsvConversion.java` | `com\thealgorithms\conversions\MeasurementAndAddressConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\RomanToInteger.java` | `com\thealgorithms\conversions\TextConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\TemperatureConverter.java` | `com\thealgorithms\conversions\MeasurementAndAddressConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\TimeConverter.java` | `com\thealgorithms\conversions\MeasurementAndAddressConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\TurkishToLatinConversion.java` | `com\thealgorithms\conversions\TextConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\UnitConversions.java` | `com\thealgorithms\conversions\MeasurementAndAddressConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\UnitsConverter.java` | `com\thealgorithms\conversions\MeasurementAndAddressConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\conversions\WordsToNumber.java` | `com\thealgorithms\conversions\TextConversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\heaps\EmptyHeapException.java` | `com\thealgorithms\datastructures\heaps\EmptyHeapExceptionTest.java, com\thealgorithms\datastructures\heaps\MinMaxHeapTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\heaps\FibonacciHeap.java` | `com\thealgorithms\datastructures\heaps\FibonacciHeapTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\heaps\GenericHeap.java` | `com\thealgorithms\datastructures\heaps\GenericHeapTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\heaps\Heap.java` | `Excluded: interface without default methods; behavior via concrete heaps` | Excluded with reason |
| `src\main\java\com\thealgorithms\datastructures\heaps\HeapElement.java` | `com\thealgorithms\datastructures\heaps\HeapElementTest.java, com\thealgorithms\datastructures\heaps\MinMaxHeapTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\heaps\IndexedPriorityQueue.java` | `com\thealgorithms\datastructures\heaps\IndexedPriorityQueueTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\heaps\KthElementFinder.java` | `com\thealgorithms\datastructures\heaps\KthElementFinderTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\heaps\LeftistHeap.java` | `com\thealgorithms\datastructures\heaps\LeftistHeapTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\heaps\MaxHeap.java` | `com\thealgorithms\datastructures\heaps\MinMaxHeapTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\heaps\MedianFinder.java` | `com\thealgorithms\datastructures\heaps\MedianFinderTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\heaps\MergeKSortedArrays.java` | `com\thealgorithms\datastructures\heaps\MergeKSortedArraysTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\heaps\MinHeap.java` | `com\thealgorithms\datastructures\heaps\MinMaxHeapTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\heaps\MinPriorityQueue.java` | `com\thealgorithms\datastructures\heaps\MinPriorityQueueTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\lists\CircleLinkedList.java` | `com\thealgorithms\datastructures\lists\CircleLinkedListTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\lists\CircularDoublyLinkedList.java` | `com\thealgorithms\datastructures\lists\CircularDoublyLinkedListTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\lists\CountSinglyLinkedListRecursion.java` | `com\thealgorithms\datastructures\lists\CountSinglyLinkedListRecursionTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\lists\CreateAndDetectLoop.java` | `com\thealgorithms\datastructures\lists\CreateAndDetectLoopTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\lists\CursorLinkedList.java` | `com\thealgorithms\datastructures\lists\CursorLinkedListTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\lists\DoublyLinkedList.java` | `com\thealgorithms\datastructures\lists\CircularDoublyLinkedListTest.java, com\thealgorithms\datastructures\lists\DoublyLinkedListTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\lists\FlattenMultilevelLinkedList.java` | `com\thealgorithms\datastructures\lists\FlattenMultilevelLinkedListTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\lists\MergeKSortedLinkedList.java` | `com\thealgorithms\datastructures\lists\MergeKSortedLinkedListTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\lists\MergeSortedArrayList.java` | `com\thealgorithms\datastructures\lists\MergeSortedArrayListTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\lists\MergeSortedSinglyLinkedList.java` | `com\thealgorithms\datastructures\lists\MergeSortedSinglyLinkedListTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\lists\MiddleOfLinkedList.java` | `com\thealgorithms\datastructures\lists\MiddleOfLinkedListTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\lists\PalindromeSinglyLinkedList.java` | `com\thealgorithms\datastructures\lists\PalindromeSinglyLinkedListTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\lists\QuickSortLinkedList.java` | `com\thealgorithms\datastructures\lists\QuickSortLinkedListTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\lists\RandomNode.java` | `com\thealgorithms\datastructures\lists\RandomNodeTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\lists\ReverseKGroup.java` | `com\thealgorithms\datastructures\lists\ReverseKGroupTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\lists\RotateSinglyLinkedLists.java` | `com\thealgorithms\datastructures\lists\RotateSinglyLinkedListsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\lists\SearchSinglyLinkedListRecursion.java` | `com\thealgorithms\datastructures\lists\SearchSinglyLinkedListRecursionTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\lists\SelfOrganizingLinkedList.java` | `com\thealgorithms\datastructures\lists\SelfOrganizingLinkedListTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\lists\SinglyLinkedList.java` | `com\thealgorithms\datastructures\lists\CountSinglyLinkedListRecursionTest.java, com\thealgorithms\datastructures\lists\MergeSortedSinglyLinkedListTest.java, com\thealgorithms\datastructures\lists\MiddleOfLinkedListTest.java, com\thealgorithms\datastructures\lists\PalindromeSinglyLinkedListTest.java, com\thealgorithms\datastructures\lists\QuickSortLinkedListTest.java, com\thealgorithms\datastructures\lists\ReverseKGroupTest.java, com\thealgorithms\datastructures\lists\RotateSinglyLinkedListsTest.java, com\thealgorithms\datastructures\lists\SearchSinglyLinkedListRecursionTest.java, com\thealgorithms\datastructures\lists\SinglyLinkedListTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\lists\SinglyLinkedListNode.java` | `com\thealgorithms\datastructures\lists\ReverseKGroupTest.java, com\thealgorithms\datastructures\lists\RotateSinglyLinkedListsTest.java, com\thealgorithms\datastructures\lists\SinglyLinkedListTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\lists\SkipList.java` | `com\thealgorithms\datastructures\lists\SkipListTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\lists\SortedLinkedList.java` | `com\thealgorithms\datastructures\lists\MergeKSortedLinkedListTest.java, com\thealgorithms\datastructures\lists\SortedLinkedListTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\lists\TortoiseHareAlgo.java` | `com\thealgorithms\datastructures\lists\TortoiseHareAlgoTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\queues\CircularQueue.java` | `com\thealgorithms\datastructures\queues\CircularQueueTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\queues\Deque.java` | `com\thealgorithms\datastructures\queues\DequeTest.java, com\thealgorithms\datastructures\queues\LinkedQueueTest.java, com\thealgorithms\datastructures\queues\ReverseQueueRecursionTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\queues\GenericArrayListQueue.java` | `com\thealgorithms\datastructures\queues\GenericArrayListQueueTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\queues\LinkedQueue.java` | `com\thealgorithms\datastructures\queues\LinkedQueueTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\queues\PriorityQueues.java` | `com\thealgorithms\datastructures\queues\PriorityQueuesTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\queues\Queue.java` | `com\thealgorithms\datastructures\queues\CircularQueueTest.java, com\thealgorithms\datastructures\queues\GenericArrayListQueueTest.java, com\thealgorithms\datastructures\queues\LinkedQueueTest.java, com\thealgorithms\datastructures\queues\PriorityQueuesTest.java, com\thealgorithms\datastructures\queues\QueueByTwoStacksTest.java, com\thealgorithms\datastructures\queues\QueueTest.java, com\thealgorithms\datastructures\queues\ReverseQueueRecursionTest.java, com\thealgorithms\datastructures\queues\ThreadSafeQueueTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\queues\QueueByTwoStacks.java` | `com\thealgorithms\datastructures\queues\QueueByTwoStacksTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\queues\ReverseQueueRecursion.java` | `com\thealgorithms\datastructures\queues\ReverseQueueRecursionTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\queues\SlidingWindowMaximum.java` | `com\thealgorithms\datastructures\queues\SlidingWindowMaximumTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\queues\ThreadSafeQueue.java` | `com\thealgorithms\datastructures\queues\ThreadSafeQueueTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\datastructures\queues\TokenBucket.java` | `com\thealgorithms\datastructures\queues\TokenBucketTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\divideandconquer\BinaryExponentiation.java` | `com\thealgorithms\divideandconquer\BinaryExponentiationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\divideandconquer\ClosestPair.java` | `com\thealgorithms\divideandconquer\ClosestPairBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\divideandconquer\CountingInversions.java` | `com\thealgorithms\divideandconquer\CountingInversionsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\divideandconquer\MedianOfTwoSortedArrays.java` | `com\thealgorithms\divideandconquer\MedianOfTwoSortedArraysBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\divideandconquer\SkylineAlgorithm.java` | `com\thealgorithms\divideandconquer\SkylineAlgorithmBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\divideandconquer\StrassenMatrixMultiplication.java` | `com\thealgorithms\divideandconquer\StrassenMatrixMultiplicationBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\divideandconquer\TilingProblem.java` | `com\thealgorithms\divideandconquer\TilingProblemBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\geometry\BentleyOttmann.java` | `com\thealgorithms\geometry\BentleyOttmannBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\geometry\BresenhamLine.java` | `com\thealgorithms\geometry\BresenhamLineBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\geometry\ConvexHull.java` | `com\thealgorithms\geometry\ConvexHullBehaviorTest.java, com\thealgorithms\geometry\GrahamScanBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\geometry\DDALine.java` | `com\thealgorithms\geometry\DDALineBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\geometry\GrahamScan.java` | `com\thealgorithms\geometry\GrahamScanBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\geometry\Haversine.java` | `com\thealgorithms\geometry\HaversineBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\geometry\LineIntersection.java` | `com\thealgorithms\geometry\LineIntersectionBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\geometry\MidpointCircle.java` | `com\thealgorithms\geometry\MidpointCircleBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\geometry\MidpointEllipse.java` | `com\thealgorithms\geometry\MidpointEllipseBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\geometry\Point.java` | `com\thealgorithms\geometry\BentleyOttmannBehaviorTest.java, com\thealgorithms\geometry\BresenhamLineBehaviorTest.java, com\thealgorithms\geometry\ConvexHullBehaviorTest.java, com\thealgorithms\geometry\DDALineBehaviorTest.java, com\thealgorithms\geometry\GrahamScanBehaviorTest.java, com\thealgorithms\geometry\LineIntersectionBehaviorTest.java, com\thealgorithms\geometry\MidpointCircleBehaviorTest.java, com\thealgorithms\geometry\MidpointEllipseBehaviorTest.java, com\thealgorithms\geometry\PointBehaviorTest.java, com\thealgorithms\geometry\WusLineBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\geometry\WusLine.java` | `com\thealgorithms\geometry\WusLineBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\graph\AccountMerge.java` | `com\thealgorithms\graph\AccountMergeBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\graph\BronKerbosch.java` | `com\thealgorithms\graph\BronKerboschBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\graph\ConstrainedShortestPath.java` | `com\thealgorithms\graph\ConstrainedShortestPathBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\graph\Dinic.java` | `com\thealgorithms\graph\DinicBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\graph\Edmonds.java` | `com\thealgorithms\graph\EdmondsBehaviorTest.java, com\thealgorithms\graph\EdmondsKarpBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\graph\EdmondsKarp.java` | `com\thealgorithms\graph\EdmondsKarpBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\graph\GomoryHuTree.java` | `com\thealgorithms\graph\GomoryHuTreeBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\graph\HierholzerAlgorithm.java` | `com\thealgorithms\graph\HierholzerAlgorithmBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\graph\HierholzerEulerianPath.java` | `com\thealgorithms\graph\HierholzerEulerianPathBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\graph\HopcroftKarp.java` | `com\thealgorithms\graph\HopcroftKarpBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\graph\HungarianAlgorithm.java` | `com\thealgorithms\graph\HungarianAlgorithmBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\graph\PredecessorConstrainedDfs.java` | `com\thealgorithms\graph\PredecessorConstrainedDfsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\graph\PushRelabel.java` | `com\thealgorithms\graph\PushRelabelBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\graph\StoerWagner.java` | `com\thealgorithms\graph\StoerWagnerBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\graph\StronglyConnectedComponentOptimized.java` | `com\thealgorithms\graph\StronglyConnectedComponentOptimizedBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\graph\TarjanBridges.java` | `com\thealgorithms\graph\TarjanBridgesBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\graph\TravelingSalesman.java` | `com\thealgorithms\graph\TravelingSalesmanBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\graph\YensKShortestPaths.java` | `com\thealgorithms\graph\YensKShortestPathsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\graph\ZeroOneBfs.java` | `com\thealgorithms\graph\ZeroOneBfsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\greedyalgorithms\ActivitySelection.java` | `com\thealgorithms\greedyalgorithms\GreedyAlgorithmsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\greedyalgorithms\BandwidthAllocation.java` | `com\thealgorithms\greedyalgorithms\GreedyAlgorithmsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\greedyalgorithms\BinaryAddition.java` | `com\thealgorithms\greedyalgorithms\GreedyAlgorithmsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\greedyalgorithms\CoinChange.java` | `com\thealgorithms\greedyalgorithms\GreedyAlgorithmsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\greedyalgorithms\DigitSeparation.java` | `com\thealgorithms\greedyalgorithms\GreedyAlgorithmsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\greedyalgorithms\EgyptianFraction.java` | `com\thealgorithms\greedyalgorithms\GreedyAlgorithmsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\greedyalgorithms\FractionalKnapsack.java` | `com\thealgorithms\greedyalgorithms\GreedyAlgorithmsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\greedyalgorithms\GaleShapley.java` | `com\thealgorithms\greedyalgorithms\GreedyAlgorithmsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\greedyalgorithms\JobSequencing.java` | `com\thealgorithms\greedyalgorithms\GreedyAlgorithmsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\greedyalgorithms\KCenters.java` | `com\thealgorithms\greedyalgorithms\GreedyAlgorithmsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\greedyalgorithms\MergeIntervals.java` | `com\thealgorithms\greedyalgorithms\GreedyAlgorithmsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\greedyalgorithms\MinimizingLateness.java` | `com\thealgorithms\greedyalgorithms\GreedyAlgorithmsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\greedyalgorithms\MinimumWaitingTime.java` | `com\thealgorithms\greedyalgorithms\GreedyAlgorithmsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\greedyalgorithms\OptimalFileMerging.java` | `com\thealgorithms\greedyalgorithms\GreedyAlgorithmsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\greedyalgorithms\StockProfitCalculator.java` | `com\thealgorithms\greedyalgorithms\GreedyAlgorithmsBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\slidingwindow\CountDistinctElementsInWindow.java` | `com\thealgorithms\slidingwindow\CountDistinctElementsInWindowBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\slidingwindow\CountNiceSubarrays.java` | `com\thealgorithms\slidingwindow\CountNiceSubarraysBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\slidingwindow\LongestSubarrayWithSumLessOrEqualToK.java` | `com\thealgorithms\slidingwindow\LongestSubarrayWithSumLessOrEqualToKBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\slidingwindow\LongestSubstringWithoutRepeatingCharacters.java` | `com\thealgorithms\slidingwindow\LongestSubstringWithoutRepeatingCharactersBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\slidingwindow\MaximumSlidingWindow.java` | `com\thealgorithms\slidingwindow\MaximumSlidingWindowBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\slidingwindow\MaxSumKSizeSubarray.java` | `com\thealgorithms\slidingwindow\MaxSumKSizeSubarrayBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\slidingwindow\MinimumWindowSubstring.java` | `com\thealgorithms\slidingwindow\MinimumWindowSubstringBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\slidingwindow\MinSumKSizeSubarray.java` | `com\thealgorithms\slidingwindow\MinSumKSizeSubarrayBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\slidingwindow\ShortestCoprimeSegment.java` | `com\thealgorithms\slidingwindow\ShortestCoprimeSegmentBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\stacks\BalancedBrackets.java` | `com\thealgorithms\stacks\StacksBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\stacks\CelebrityFinder.java` | `com\thealgorithms\stacks\StacksBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\stacks\DecimalToAnyUsingStack.java` | `com\thealgorithms\stacks\StacksBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\stacks\DuplicateBrackets.java` | `com\thealgorithms\stacks\StacksBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\stacks\GreatestElementConstantTime.java` | `com\thealgorithms\stacks\StacksBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\stacks\InfixToPostfix.java` | `com\thealgorithms\stacks\StacksBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\stacks\InfixToPrefix.java` | `com\thealgorithms\stacks\StacksBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\stacks\LargestRectangle.java` | `com\thealgorithms\stacks\StacksBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\stacks\MaximumMinimumWindow.java` | `com\thealgorithms\stacks\StacksBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\stacks\MinStackUsingSingleStack.java` | `com\thealgorithms\stacks\StacksBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\stacks\MinStackUsingTwoStacks.java` | `com\thealgorithms\stacks\StacksBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\stacks\NextGreaterElement.java` | `com\thealgorithms\stacks\StacksBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\stacks\NextSmallerElement.java` | `com\thealgorithms\stacks\StacksBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\stacks\PalindromeWithStack.java` | `com\thealgorithms\stacks\StacksBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\stacks\PostfixEvaluator.java` | `com\thealgorithms\stacks\StacksBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\stacks\PostfixToInfix.java` | `com\thealgorithms\stacks\StacksBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\stacks\PrefixEvaluator.java` | `com\thealgorithms\stacks\StacksBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\stacks\PrefixToInfix.java` | `com\thealgorithms\stacks\StacksBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\stacks\SmallestElementConstantTime.java` | `com\thealgorithms\stacks\StacksBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\stacks\SortStack.java` | `com\thealgorithms\stacks\StacksBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\stacks\StackPostfixNotation.java` | `com\thealgorithms\stacks\StacksBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\stacks\StackUsingTwoQueues.java` | `com\thealgorithms\stacks\StacksBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\stacks\StockSpanProblem.java` | `com\thealgorithms\stacks\StacksBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\stacks\TrappingRainwater.java` | `com\thealgorithms\stacks\StacksBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\stacks\ValidParentheses.java` | `com\thealgorithms\stacks\StacksBehaviorTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\AhoCorasick.java` | `com\thealgorithms\strings\StringSearchAlgorithmsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\Alphabetical.java` | `com\thealgorithms\strings\StringBasicsTest.java, com\thealgorithms\strings\StringCombinationsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\AlternativeStringArrange.java` | `com\thealgorithms\strings\StringBasicsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\Anagrams.java` | `com\thealgorithms\strings\StringBasicsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\BoothsAlgorithm.java` | `com\thealgorithms\strings\StringAlgorithmTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\CharactersSame.java` | `com\thealgorithms\strings\StringBasicsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\CheckVowels.java` | `com\thealgorithms\strings\StringBasicsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\CountChar.java` | `com\thealgorithms\strings\CountCharTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\CountWords.java` | `com\thealgorithms\strings\StringBasicsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\HammingDistance.java` | `com\thealgorithms\strings\HammingDistanceTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\HorspoolSearch.java` | `com\thealgorithms\strings\StringSearchAlgorithmsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\Isogram.java` | `com\thealgorithms\strings\StringBasicsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\Isomorphic.java` | `com\thealgorithms\strings\StringBasicsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\KasaiAlgorithm.java` | `com\thealgorithms\strings\StringAlgorithmTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\KMP.java` | `com\thealgorithms\strings\StringSearchAlgorithmsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\LengthOfLastWord.java` | `com\thealgorithms\strings\StringBasicsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\LetterCombinationsOfPhoneNumber.java` | `com\thealgorithms\strings\StringCombinationsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\LongestCommonPrefix.java` | `com\thealgorithms\strings\StringAlgorithmTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\LongestCommonSubstring.java` | `com\thealgorithms\strings\StringAlgorithmTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\LongestNonRepetitiveSubstring.java` | `com\thealgorithms\strings\StringAlgorithmTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\LongestRepeatedSubstring.java` | `com\thealgorithms\strings\StringAlgorithmTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\Lower.java` | `com\thealgorithms\strings\StringBasicsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\LyndonFactorization.java` | `com\thealgorithms\strings\StringAlgorithmTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\Manacher.java` | `com\thealgorithms\strings\StringAlgorithmTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\MoveHashToEnd.java` | `com\thealgorithms\strings\StringBasicsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\MyAtoi.java` | `com\thealgorithms\strings\StringAlgorithmTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\Palindrome.java` | `com\thealgorithms\strings\PalindromeTest.java, com\thealgorithms\strings\StringAlgorithmTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\Pangram.java` | `com\thealgorithms\strings\StringCombinationsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\PermuteString.java` | `com\thealgorithms\strings\StringCombinationsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\RabinKarp.java` | `com\thealgorithms\strings\StringSearchAlgorithmsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\RemoveDuplicateFromString.java` | `com\thealgorithms\strings\StringBasicsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\RemoveStars.java` | `com\thealgorithms\strings\StringBasicsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\ReturnSubsequence.java` | `com\thealgorithms\strings\StringCombinationsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\ReverseString.java` | `com\thealgorithms\strings\ReverseStringTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\ReverseWordsInString.java` | `com\thealgorithms\strings\StringBasicsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\Rotation.java` | `com\thealgorithms\strings\StringAlgorithmTest.java, com\thealgorithms\strings\StringCombinationsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\StringCompression.java` | `com\thealgorithms\strings\StringCombinationsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\StringMatchFiniteAutomata.java` | `com\thealgorithms\strings\StringSearchAlgorithmsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\SuffixArray.java` | `com\thealgorithms\strings\StringAlgorithmTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\TitleCase.java` | `com\thealgorithms\strings\StringBasicsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\TopKFrequentWords.java` | `com\thealgorithms\strings\StringCombinationsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\Upper.java` | `com\thealgorithms\strings\StringBasicsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\WordLadder.java` | `com\thealgorithms\strings\StringCombinationsTest.java` | Covered in test source |
| `src\main\java\com\thealgorithms\strings\ZAlgorithm.java` | `com\thealgorithms\strings\StringSearchAlgorithmsTest.java` | Covered in test source |
## Package batches and latest metrics

| Package | Classes | Test status | JaCoCo instruction | Branch | Line | Method | Class |
|---|---:|---|---:|---:|---:|---:|---:|
| `com.thealgorithms.strings` | 44 | Complete; all source classes mapped to tests | 4358/4542 (95.95%) | 628/666 (94.29%) | 858/884 (97.06%) | 110/115 (95.65%) | 48/48 (100.00%) |
| `com.thealgorithms.conversions` | 35 | Complete; all source classes mapped to tests | 6097/6240 (97.71%) | 502/574 (87.46%) | 965/976 (98.87%) | 129/129 (100.00%) | 41/41 (100.00%) |
| `com.thealgorithms.bitmanipulation` | 35 | Complete; all source classes mapped to tests | 1281/1309 (97.86%) | 181/181 (100.00%) | 295/303 (97.36%) | 64/68 (94.12%) | 40/40 (100.00%) |
| `com.thealgorithms.stacks` | 25 | Complete; all source classes mapped to tests | 2386/2485 (96.02%) | 315/334 (94.31%) | 452/463 (97.62%) | 69/71 (97.18%) | 25/25 (100.00%) |
| `com.thealgorithms.datastructures.lists` | 23 | Complete; all source classes mapped to tests; loop, absent-delete, and indexed-tail cases expanded | 3630/3941 (92.11%) | 451/512 (88.09%) | 994/1069 (93.17%) | 149/156 (95.51%) | 39/39 (100.00%) |
| `com.thealgorithms.graph` | 19 | Complete; focused equal-cost paths, same-name account sorting, neighbor start, and disconnected Euler components | 5687/5870 (96.88%) | 770/864 (89.12%) | 1154/1205 (95.77%) | 102/103 (99.03%) | 31/31 (100.00%) |
| `com.thealgorithms.backtracking` | 19 | Complete; targeted tests now cover all package mutants; full suite passed | 2868/2903 (98.79%) | 390/422 (92.42%) | 466/474 (98.31%) | 70/72 (97.22%) | 20/20 (100.00%) |
| `com.thealgorithms.greedyalgorithms` | 15 | Complete; all source classes mapped to tests | 1186/1186 (100.00%) | 110/112 (98.21%) | 216/216 (100.00%) | 30/30 (100.00%) | 17/17 (100.00%) |
| `com.thealgorithms.datastructures.heaps` | 13 | Complete; all source classes mapped to tests; Fibonacci cascade and non-minimum deletion behaviors covered | 3244/3294 (98.48%) | 327/352 (92.90%) | 681/691 (98.55%) | 130/130 (100.00%) | 14/14 (100.00%) |
| `com.thealgorithms.geometry` | 11 | Complete; added collinear containment/touching, delayed neighbor-crossing, segment-format, and larger ellipse cases | 3116/3273 (95.20%) | 295/340 (86.76%) | 508/532 (95.49%) | 61/63 (96.83%) | 18/18 (100.00%) |
| `com.thealgorithms.datastructures.queues` | 11 | Complete; all source classes mapped to tests | 1682/1700 (98.94%) | 160/166 (96.39%) | 394/399 (98.75%) | 79/79 (100.00%) | 14/14 (100.00%) |
| `com.thealgorithms.slidingwindow` | 9 | Complete; all source classes mapped to tests | 832/832 (100.00%) | 111/112 (99.11%) | 169/169 (100.00%) | 19/19 (100.00%) | 10/10 (100.00%) |
| `com.thealgorithms.divideandconquer` | 7 | Complete; all source classes mapped to tests | 1949/1980 (98.43%) | 156/164 (95.12%) | 331/336 (98.51%) | 39/39 (100.00%) | 10/10 (100.00%) |
## Batch verification

- Latest `mvn test`: BUILD SUCCESS; 551 tests, 0 failures, 0 errors, 0 skipped; 123 test source files.
- Latest JaCoCo totals: instructions 38316/39555; branches 4396/4799; lines 7485/7719; methods 1051/1074; classes 327/327.
- All 13 package batches completed; every package meets line ≥90% and branch ≥85%.
- `Deque.main` is asserted through its deterministic demonstration output; queues package coverage is updated from the full suite.
## Suspected production bugs

- `CountWords.wordCount(" \\t\\n")`: actual 1; expected 0 (whitespace-only input has no words); test is tagged `suspected-bug`.
- `WordLadder.ladderLength("hit", "hit", ["hit"])`: actual 2; expected 1; test is tagged `suspected-bug`.
- `IPv6Converter.ipv6ToIpv4("::ffff:192.0.2.1")`: actual `IllegalArgumentException`; expected `192.0.2.1`; test is tagged `suspected-bug`.
- `HexaDecimalToBinary.convert("FFFFFFFF")`: actual `NumberFormatException`; expected 32 binary `1`s; test is tagged `suspected-bug`.
- `FindNthBit.findNthBit(Integer.MIN_VALUE, 32)`: actual -1; expected 1; test is tagged `suspected-bug`.
- `ModuloPowerOfTwo.moduloPowerOfTwo(5, 32)`: actual 0; expected 5; test is tagged `suspected-bug`.
- `ParityCheck.checkParity(-3)`: actual true; expected false for odd set-bit count; test is tagged `suspected-bug`.
- `SwapAdjacentBits.swapAdjacentBits(Integer.MIN_VALUE)`: actual -1073741824; expected 1073741824; test is tagged `suspected-bug`.
- `Xs3Conversion.binaryToXs3(0)`: actual 0; expected 3; test is tagged `suspected-bug`.
- `GreatestElementConstantTime`: push 5 twice then pop; actual maximum null, expected 5; test is tagged `suspected-bug`.
- `SmallestElementConstantTime`: push 2 twice then pop; actual minimum null, expected 2; test is tagged `suspected-bug`.
- `InfixToPostfix.infix2PostFix("a^b^c")`: actual `ab^c^`, expected `abc^^`; test is tagged `suspected-bug`.
- `CursorLinkedList.remove("absent")` on `["kept"]`: actual `get(0)` null, expected `"kept"`; test is tagged `suspected-bug`.
- `DoublyLinkedList(int[])` with `{2,5,8}`: actual `NullPointerException`, expected populated list in order; test is tagged `suspected-bug`.
- `PalindromeSinglyLinkedList.isPalindrome([1000,1000])`: actual false, expected true; test is tagged `suspected-bug`.
- `ReverseKGroup.reverseKGroup([1,2,3], 0)`: actual null, expected unchanged list; test is tagged `suspected-bug`.
- `SinglyLinkedList.deleteDuplicates([1,2,2,3,3,3,4])`: actual size 7, expected 4; test is tagged `suspected-bug`.
- `SkipList.get(1)` on `[5]`: actual `NullPointerException`, expected `IndexOutOfBoundsException`; test is tagged `suspected-bug`.
- `ConstrainedShortestPath.solve(0,2)` with 0-resource route `0→3→1→2`: actual -1; expected 3; test is tagged `suspected-bug`.
- `TarjanBridges.findBridges(2, [[1,1],[0,0]])`: actual `[[0,1]]`; expected no bridges; test is tagged `suspected-bug`.
- `CrosswordSolver.solveCrossword([[' ',' ']], ["ab", "c"])`: actual true; expected false because `"c"` remains unplaced; test is tagged `suspected-bug`.
- `ActivitySelection.activitySelection([], [])`: actual `ArrayIndexOutOfBoundsException`; expected empty list; test is tagged `suspected-bug`.
- `KCenters.findKCenters` for distance matrix from points `[0,2,5,9]`: with `k=1`, actual 2147483647 / expected 9; with `k=2`, actual 9 / expected 4; with `k=4`, actual 2 / expected 0. All cases are tagged `suspected-bug`.
- `GenericHeap.updatePriority` decreasing root priority 10→1 with child 5: actual root remains 1, expected 5; test is tagged `suspected-bug`.
- `MedianFinder` with `[Integer.MAX_VALUE, Integer.MAX_VALUE]`: actual median −1.0; expected 2147483647.0; test is tagged `suspected-bug`.
- `MinPriorityQueue.heapSort` (capacity 4, input `[3,1,2]`): actual queue remains non-empty with peek 3; expected empty; test is tagged `suspected-bug`.
- `ConvexHull.convexHullBruteForce([(3,-1)])`: actual `[]`; expected `[(3,-1)]`; test is tagged `suspected-bug`.
- `DDALine.findLine(4,-2,4,-2)`: actual `[(0,0)]`; expected `[(4,-2)]`; test is tagged `suspected-bug`.
- `GrahamScan([(0,0),(1,0),(2,0)])`: actual `[(0,0),(1,0)]`; expected `[(0,0),(2,0)]`; test is tagged `suspected-bug`.
- `GrahamScan([(0,0),(0,0),(2,0)])`: actual duplicate origin; expected unique hull `[(0,0),(2,0)]`; test is tagged `suspected-bug`.
- `GrahamScan([(0,0),(0,0),(2,0),(0,2)])`: actual `EmptyStackException`; expected triangle hull `[(0,0),(2,0),(0,2)]`; test is tagged `suspected-bug`.
- `WusLine.drawLine(2,3,2,3)`: actual duplicated half-intensity endpoint pixels plus zero-intensity neighbors; expected one full-intensity pixel; test is tagged `suspected-bug`.
- `CircularQueue.deleteQueue()` then enqueueing into the same queue: actual `NullPointerException`; expected queue reuse; test is tagged `suspected-bug`.
- `QueueByTwoStacks.toString()` after put(1), put(2): actual `Queue([2, 1])` and queue size 0; expected `Queue([1, 2])` and size 2; test is tagged `suspected-bug`.

- `CountNiceSubarrays.countNiceSubarrays([2,4], 0)`: actual `ArrayIndexOutOfBoundsException`; expected 3; test is tagged `suspected-bug`.
- `LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK([5,-10], -4)`: actual 1; expected 2; test is tagged `suspected-bug`.
- `MinimumWindowSubstring.minWindow("abc", "")`: actual `NullPointerException`; expected empty string; test is tagged `suspected-bug`.
- `MedianOfTwoSortedArrays.findMedianSortedArrays([Integer.MAX_VALUE], [Integer.MAX_VALUE])`: actual -1.0; expected 2147483647.0; test is tagged `suspected-bug`.
- `MedianOfTwoSortedArrays.findMedianSortedArrays([2,1], [])`: actual 1.5; expected `IllegalArgumentException` for unsorted input; test is tagged `suspected-bug`.
- `MedianOfTwoSortedArrays.findMedianSortedArrays([2,1], [4])`: actual 1.0; expected `IllegalArgumentException` for unsorted input; test is tagged `suspected-bug`.
- `SkylineAlgorithm.produceSubSkyLines([])`: actual `StackOverflowError`; expected empty skyline; test is tagged `suspected-bug`.
- `StrassenMatrixMultiplication.multiply(0×0, 0×0)`: actual `StackOverflowError`; expected empty matrix; test is tagged `suspected-bug`.
- `Link.main([])`: actual `NullPointerException` in `LinkOperations.delete(7)` because `current` is null (`DoublyLinkedList.java:301`); expected the demo to continue through the remaining list operations. Test is tagged `suspected-bug`.
- `LinkOperations.insertElementByIndex(5, 2, list)` after `insertTail(3, list)` and `insertElementByIndex(1, 0, list)`: actual `NullPointerException` at `DoublyLinkedList.java:246`; expected append to produce `[1, 3, 5]`. Inserting at index zero increments the tracked size in both `insertHead` and `insertElementByIndex`, so the later append is incorrectly treated as an interior insertion. Regression test is tagged `suspected-bug`.
## Dependency additions

None.

## PITest mutation results

| Package | Generated | Killed | Survived | No coverage | Timed out | Score |
|---|---:|---:|---:|---:|---:|---:|
| `com.thealgorithms.backtracking` | 513 | 425 | 85 | 0 | 3 | 83% |
| `com.thealgorithms.bitmanipulation` | 362 | 312 | 22 | 0 | 28 | 94% |
| `com.thealgorithms.conversions` | 745 | 634 | 93 | 7 | 11 | 87% |
| `com.thealgorithms.datastructures.heaps` | 552 | 401 | 139 | 2 | 10 | 74% |
| `com.thealgorithms.datastructures.lists` | 522 | 403 | 74 | 43 | 2 | 78% |
| `com.thealgorithms.datastructures.queues` | 264 | 217 | 44 | 3 | 0 | 82% |
| `com.thealgorithms.divideandconquer` | 391 | 306 | 78 | 5 | 2 | 79% |
| `com.thealgorithms.geometry` | 601 | 404 | 155 | 23 | 19 | 70% |
| `com.thealgorithms.graph` | 836 | 604 | 171 | 18 | 43 | 77% |
| `com.thealgorithms.greedyalgorithms` | 160 | 138 | 20 | 0 | 2 | 88% |
| `com.thealgorithms.slidingwindow` | 169 | 161 | 7 | 0 | 1 | 96% |
| `com.thealgorithms.stacks` | 306 | 261 | 43 | 1 | 1 | 86% |
| `com.thealgorithms.strings` | 796 | 657 | 120 | 1 | 18 | 85% |

- Full PITest baseline before the latest backtracking tests: BUILD SUCCESS in 37:48 (mutation analysis 37:22); 6,217 generated, 4,817 `KILLED`, 1,098 `SURVIVED`, 167 `NO_COVERAGE`, and 135 `TIMED_OUT`. PITest's reported score was 80% (4,952/6,217, counting timeouts in its killed-score numerator); test strength 82%; 7,712 test executions.
- Targeted PITest rerun for `com.thealgorithms.backtracking` after the new tests: BUILD SUCCESS; 513 generated, 425 `KILLED`, 85 `SURVIVED`, 0 `NO_COVERAGE`, and 3 `TIMED_OUT`; reported score 83% (428/513, including timeouts). All 10 previously uncovered backtracking mutants were eliminated.
- Heap batch verification: `mvn "-Dtest=FibonacciHeapTest" test` passed (7 tests), full `mvn test` passed (538 tests), and targeted heap PITest completed successfully. Its XML contains 552 generated, 401 `KILLED`, 139 `SURVIVED`, 2 `NO_COVERAGE`, and 10 `TIMED_OUT`; PIT reports 411/552 (74%) when it counts timed-out mutants in its score numerator. The two remaining no-coverage mutants remove `toggleUp` calls during MaxHeap/MinHeap indexed deletion (`MaxHeap.java:216`, `MinHeap.java:239`); for a valid heap, the replacement is the old last element, which cannot violate the parent ordering in the direction needed to sift upward. These are behaviorally equivalent under the heap invariant. The new Fibonacci tests now execute prior cascade-related paths; review of all 139 heap survivors remains pending.
- Lists batch verification: focused tests passed (17 tests), full `mvn test` passed (540 tests), and targeted list PITest completed. The current XML has 522 generated, 403 `KILLED`, 74 `SURVIVED`, 43 `NO_COVERAGE`, and 2 `TIMED_OUT`; PIT reports 405/522 (78%) including timeouts. New behavior tests exercise true cycle detection, empty index lookup, nonempty absent deletion, and indexed tail insertion. Remaining no-coverage includes 28 `Link.main` mutations (its demo test is tagged due to its existing NPE), 12 `SkipList.BernoulliHeightStrategy.nodeHeight` mutations (uses unseeded `Random`, so deterministic test constraint prevents invoking it), `DoublyLinkedList(int[])` constructor, `CursorLinkedList.indexOf` final return, and `RandomNode.main` output (random selection). The new `LinkOperations.insertElementByIndex` suspected-bug case remains excluded by tag.
- Graph batch verification: focused graph tests passed; the final targeted PITest XML has 836 generated, 604 `KILLED`, 171 `SURVIVED`, 18 `NO_COVERAGE`, and 43 `TIMED_OUT`; PIT reports 647/836 (77%) including timeouts. The later full `mvn test` passed with 544 tests. Added coverage targets candidate ordering, equal-cost path tie-breaking, same-name account sorting, predecessor-neighbor starts, and disconnected Eulerian components. Remaining no-coverage paths include invariant-unreachable reverse traversal/rotation logic in `HierholzerEulerianPath`, the `dijkstra(src == dst)` fallback after an infinite distance, invalid-edge `pathCost`, impossible-longer-prefix `startsWith`, empty-connectivity private branch bypassed by its public caller, `appearsAnywhere`'s key branch bypassed by its caller, and the same-destination path-prefix comparison branch.
- Geometry batch verification: focused Bentley-Ottmann and ellipse tests passed; full `mvn test` passed with 551 tests, 0 failures/errors/skips. Latest JaCoCo reports 3,116/3,273 instructions, 295/340 branches, 508/532 lines, and 61/63 methods for geometry. The full-project PITest XML records 601 geometry mutants: 404 `KILLED`, 155 `SURVIVED`, 23 `NO_COVERAGE`, and 19 `TIMED_OUT`; PIT reports 423/601 (70%), counting timeouts. Added tests cover contained and touching collinear segments, a crossing discovered after an intervening segment ends, right-neighbor event scheduling, the segment string representation, and 3×2 / 5×3 ellipse lattice points. The 23 remaining no-coverage mutants are: 2 in `BentleyOttmann.areCollinear` and 13 in its private collinear-overlap branch in `getIntersection` (the public sweep records overlap boundaries at endpoint events before that neighbor helper is reached); 1 in `LineIntersection.intersects`'s final endpoint check (subsumed by the general crossing check or earlier collinear endpoint checks); and 7 in private `Event.equals`/`hashCode`, which `PriorityQueue`/the algorithm do not call.
- Latest full-project PITest: BUILD SUCCESS in 32:20; 6,217 generated, 4,923 `KILLED`, 1,051 `SURVIVED`, 103 `NO_COVERAGE`, and 140 `TIMED_OUT`; PIT reports 5,063/6,217 (81%), counting timeouts in the score numerator, with 8,306 test executions. Package breakdown is in the table above. This exceeds the 75% overall mutation target; remaining survivors and no-coverage mutants still require specific classification.
- Full-run no-coverage inventory has 103 mutants across 24 classes. In addition to the documented heaps/lists/geometry/graph cases above, current untested method locations include `DecimalToHexadecimal.removeLeadingZeros:32`, `IPv6Converter.ipv6ToIpv4:70` and `isValidIpv6MappedIpv4:87,96`, `WordsToNumber.handleConjunction:140`, `PriorityQueue.sink:91`, `ThreadSafeQueue.enqueue:58` / `dequeue:79`, `MedianOfTwoSortedArrays.findMedianSortedArrays:45`, `SkylineAlgorithm.produceFinalSkyLine:98,100`, `PostfixToInfix.isValidPostfixExpression:49`, and `Rotation.main:17`. These are open coverage gaps, not presumed equivalent.
- Largest surviving-mutant hotspots from the full XML, not yet individually triaged: `MaxHeap.toggleDown` (21), `MidpointEllipse.computeEllipsePoints` (21), `FloodFill.floodFill` (17), `HierholzerEulerianPath.rotateEulerianCircuitIfNeeded` (15), `ClosestPair.closestPair` (15) / `bruteForce` (14), `RgbHsvConversion.getRgbBySection` (12), `MaximumMinimumWindow.calculateMaxOfMin` (12), `HungarianAlgorithm.solve` (11), `BentleyOttmann.getIntersection` (11), and `KnightsTour.countNeighbors` (10).
## Test quality checks

- Latest test execution count: 551; failures 0; errors 0; skipped 0. Three consecutive full runs passed: run 1 551/0/0/0, run 2 551/0/0/0, run 3 551/0/0/0 (tests/failures/errors/skipped).
- 123 test source files; 22 `@ParameterizedTest` methods and 97 parameterized executions.
- 2,040 static assertion-entrypoint call sites (3.70 source call sites per executed test; structural count, not runtime assertion instrumentation).
- Test-name classification with precedence exception → negative → boundary → happy path: 1 exception, 95 negative, 154 boundary, 285 happy-path-labeled executions, and 16 names not matching those categories. This is a name-based heuristic, not semantic assertion analysis.
- `@Disabled` matches: 0. `@Tag("suspected-bug")` matches: 43. No test dependencies added.
## Current iteration

The backtracking package's no-coverage mutants have been eliminated with behavior tests and its targeted score rose to 83%. Heap, list, graph, and geometry batches now have current full-suite and full-project PITest metrics. All package line and branch coverage thresholds pass, the aggregate PITest score is 81%, and the 3-run stability gate passes. Remaining work is specific triage of 1,051 survivors and 103 no-coverage mutants; the no-coverage statuses are concentrated in 24 classes, while survivors span 178 classes. The remaining lists above are investigation queues, not explanations; a per-mutant cause/equivalence rationale remains incomplete, so the task has not reached every requested Definition-of-Done reporting condition.

Conversions follow-up: added `wordsToNumberAllowsConjunctionBeforeDecimalPoint`, asserting the public conversion of “one hundred and one point five” to 101.5. `mvn -Dtest=TextConversionsBehaviorTest test` passed (10 tests, 0 failures/errors/skips). The first targeted PITest invocation failed because PowerShell split unquoted `-DtargetClasses`/`-DtargetTests` wildcard arguments, yielding Maven's `Unknown lifecycle phase ".thealgorithms.conversions.*"`; quoting both properties fixed the invocation. Targeted conversions PITest then completed successfully: 745 generated, 635 killed, 93 survived, 6 no coverage, 11 timed out; reported score 87% when PIT counts timeouts in the score numerator. The new conjunction test removed the `WordsToNumber.handleConjunction:140` no-coverage mutant.

The six remaining conversions no-coverage mutants are now classified: five in `IPv6Converter` (`ipv6ToIpv4:70`, `isValidIpv6MappedIpv4:87,96`) lie on the mapped-address path reached only by the `@Tag("suspected-bug")` test for `::ffff:192.0.2.1`; the JDK address parser returns a four-byte IPv4 address, and production rejects it rather than extracting the mapped IPv4 address. The remaining `DecimalToHexadecimal.removeLeadingZeros:32` mutant is on a private null/empty-string guard that cannot be reached through the public integer-to-hexadecimal API. No reflection-only test was added. Conversions JaCoCo after the focused run reports instructions 6,101/6,240, branches 504/574, lines 965/976, methods 129/129, classes 41/41; these package totals still need a full-suite JaCoCo refresh after the latest test addition. The 93 conversions survivors remain to be examined individually; no equivalence claim is made for them.
