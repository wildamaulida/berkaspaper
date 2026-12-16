package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigInteger;
import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class BitManipulationBehaviorTest {

    @ParameterizedTest
    @CsvSource({"0,0", "7,7", "1234,4660", "9999,39321"})
    void bcdConversionMatchesDecimalDigits(int decimal, int expectedBcd) {
        assertThat(BcdConversion.decimalToBcd(decimal)).isEqualTo(expectedBcd);
        assertThat(BcdConversion.bcdToDecimal(expectedBcd)).isEqualTo(decimal);
    }

    @Test
    void bcdConversionRejectsInvalidDigitsAndOutOfRangeDecimalValues() {
        assertThatThrownBy(() -> BcdConversion.bcdToDecimal(0x1A)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> BcdConversion.decimalToBcd(-1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> BcdConversion.decimalToBcd(10000)).isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @CsvSource({"0,true", "1,true", "9,true", "10,false", "17,true", "18,false"})
    void binaryPalindromeCheckUsesSignificantBinaryDigits(int value, boolean expected) {
        assertThat(BinaryPalindromeCheck.isBinaryPalindrome(value)).isEqualTo(expected);
    }

    @Test
    void bitRotationsPreserveAllThirtyTwoBitsAndNormalizeShifts() {
        assertThat(BitRotate.rotateLeft(0x80000001, 1)).isEqualTo(3);
        assertThat(BitRotate.rotateRight(3, 1)).isEqualTo(0x80000001);
        assertThat(BitRotate.rotateLeft(0x12345678, 0)).isEqualTo(0x12345678);
        assertThat(BitRotate.rotateRight(0x12345678, 32)).isEqualTo(0x12345678);
        assertThat(BitRotate.rotateLeft(1, 33)).isEqualTo(2);
        assertThatThrownBy(() -> BitRotate.rotateLeft(1, -1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> BitRotate.rotateRight(1, -1)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void bitSwapExchangesSelectedBitsAndChecksPositions() {
        assertThat(BitSwap.bitSwap(0b1001, 0, 3)).isEqualTo(0b1001);
        assertThat(BitSwap.bitSwap(0b0001, 0, 3)).isEqualTo(0b1000);
        assertThat(BitSwap.bitSwap(0, 0, 1)).isZero();
        assertThat(BitSwap.bitSwap(0x80000000, 31, 0)).isEqualTo(1);
        assertThat(BitSwap.bitSwap(5, 2, 2)).isEqualTo(5);
        assertThatThrownBy(() -> BitSwap.bitSwap(0, -1, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> BitSwap.bitSwap(0, 32, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> BitSwap.bitSwap(0, 0, -1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> BitSwap.bitSwap(0, 0, 32)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void bitwiseGcdHandlesSignedInputsOverloadsAndFullRangeApi() {
        assertThat(BitwiseGCD.gcd(48L, 18L)).isEqualTo(6);
        assertThat(BitwiseGCD.gcd(-48L, 18L)).isEqualTo(6);
        assertThat(BitwiseGCD.gcd(18L, -48L)).isEqualTo(6);
        assertThat(BitwiseGCD.gcd(0L, -7L)).isEqualTo(7);
        assertThat(BitwiseGCD.gcd(0L, 0L)).isZero();
        assertThat(BitwiseGCD.gcd(12L, 0L)).isEqualTo(12);
        assertThat(BitwiseGCD.gcd(Long.MIN_VALUE, 2L)).isEqualTo(2);
        assertThat(BitwiseGCD.gcd(2L, Long.MIN_VALUE)).isEqualTo(2);
        assertThat(BitwiseGCD.gcd(12, 8)).isEqualTo(4);
        assertThat(BitwiseGCD.gcd(18L, 24L, 30L)).isEqualTo(6);
        assertThat(BitwiseGCD.gcd(7L, 9L, 11L)).isEqualTo(1);
        assertThat(BitwiseGCD.gcd((long[]) null)).isZero();
        assertThat(BitwiseGCD.gcd()).isZero();
        assertThat(BitwiseGCD.gcdBig(-48L, 18L)).isEqualTo(BigInteger.valueOf(6));
        assertThat(BitwiseGCD.gcdBig(BigInteger.valueOf(Long.MIN_VALUE), BigInteger.ZERO))
            .isEqualTo(BigInteger.ONE.shiftLeft(63));
        assertThatThrownBy(() -> BitwiseGCD.gcd(Long.MIN_VALUE, 0L)).isInstanceOf(ArithmeticException.class);
        assertThatThrownBy(() -> BitwiseGCD.gcdBig((BigInteger) null, BigInteger.ONE))
            .isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> BitwiseGCD.gcdBig(BigInteger.ONE, null)).isInstanceOf(NullPointerException.class);
    }

    @Test
    void booleanGatesEvaluateTruthTablesAndEmptyInputs() {
        var and = new BooleanAlgebraGates.ANDGate();
        var or = new BooleanAlgebraGates.ORGate();
        var not = new BooleanAlgebraGates.NOTGate();
        var xor = new BooleanAlgebraGates.XORGate();
        var nand = new BooleanAlgebraGates.NANDGate();
        var nor = new BooleanAlgebraGates.NORGate();
        assertThat(and.evaluate(List.of(true, true))).isTrue();
        assertThat(and.evaluate(List.of(true, false))).isFalse();
        assertThat(or.evaluate(List.of(false, false))).isFalse();
        assertThat(or.evaluate(List.of(false, true))).isTrue();
        assertThat(not.evaluate(true)).isFalse();
        assertThat(not.evaluate(false)).isTrue();
        assertThat(xor.evaluate(List.of(true, false, true))).isFalse();
        assertThat(xor.evaluate(List.of(true, false))).isTrue();
        assertThat(nand.evaluate(List.of(true, true))).isFalse();
        assertThat(nand.evaluate(List.of(true, false))).isTrue();
        assertThat(nor.evaluate(List.of(false, false))).isTrue();
        assertThat(nor.evaluate(List.of(false, true))).isFalse();
        assertThat(and.evaluate(List.of())).isTrue();
        assertThat(or.evaluate(List.of())).isFalse();
        assertThat(xor.evaluate(List.of())).isFalse();
    }

    @Test
    void clearLeftmostSetBitRemovesOnlyTheMostSignificantOne() {
        assertThat(ClearLeftmostSetBit.clearLeftmostSetBit(26)).isEqualTo(10);
        assertThat(ClearLeftmostSetBit.clearLeftmostSetBit(1)).isZero();
        assertThat(ClearLeftmostSetBit.clearLeftmostSetBit(0)).isZero();
        assertThat(ClearLeftmostSetBit.clearLeftmostSetBit(0x80000005)).isEqualTo(5);
    }

    @Test
    void bitFlipCountsMatchIndependentBitCount() {
        assertThat(CountBitsFlip.countBitsFlip(10, 20)).isEqualTo(4);
        assertThat(CountBitsFlip.countBitsFlip(7, 7)).isZero();
        assertThat(CountBitsFlip.countBitsFlip(Long.MIN_VALUE, 0)).isEqualTo(1);
        assertThat(CountBitsFlip.countBitsFlipAlternative(-1, 0)).isEqualTo(64);
        assertThat(CountBitsFlip.countBitsFlipAlternative(0x55, 0xAA)).isEqualTo(Long.bitCount(0x55 ^ 0xAA));
    }

    @Test
    void leadingZeroCountCoversZeroSignBitAndOrdinaryValues() {
        assertThat(CountLeadingZeros.countLeadingZeros(0)).isEqualTo(32);
        assertThat(CountLeadingZeros.countLeadingZeros(5)).isEqualTo(29);
        assertThat(CountLeadingZeros.countLeadingZeros(1)).isEqualTo(31);
        assertThat(CountLeadingZeros.countLeadingZeros(Integer.MIN_VALUE)).isZero();
        assertThat(CountLeadingZeros.countLeadingZeros(-1)).isZero();
    }

    @Test
    void totalSetBitCountsAgreeWithStraightforwardReference() {
        assertThat(CountSetBits.countSetBits(0)).isZero();
        assertThat(CountSetBits.countSetBits(5)).isEqualTo(7);
        assertThat(CountSetBits.countSetBits(17)).isEqualTo(35);
        assertThat(CountSetBits.countSetBitsNaive(17)).isEqualTo(35);
        assertThat(CountSetBits.countSetBitsNaive(0)).isZero();
        assertThatThrownBy(() -> CountSetBits.countSetBits(-1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> CountSetBits.countSetBitsNaive(-1)).isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @CsvSource({"5,1,1", "5,2,0", "5,3,1"})
    void nthBitUsesOneBasedPositions(int number, int position, int expected) {
        assertThat(FindNthBit.findNthBit(number, position)).isEqualTo(expected);
    }

    @Test
    void nthBitRejectsPositionsBelowOne() {
        assertThatThrownBy(() -> FindNthBit.findNthBit(5, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> FindNthBit.findNthBit(5, -1)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @Tag("suspected-bug")
    void thirtySecondNthBitShouldBeZeroOrOneForSignedIntegers() {
        assertThat(FindNthBit.findNthBit(Integer.MIN_VALUE, 32)).isEqualTo(1);
    }

    @Test
    void firstDifferentBitReturnsTrailingDifferenceIndexIncludingEqualInputs() {
        assertThat(FirstDifferentBit.firstDifferentBit(10, 12)).isEqualTo(1);
        assertThat(FirstDifferentBit.firstDifferentBit(0, 1)).isZero();
        assertThat(FirstDifferentBit.firstDifferentBit(Integer.MIN_VALUE, 0)).isEqualTo(31);
        assertThat(FirstDifferentBit.firstDifferentBit(42, 42)).isEqualTo(32);
    }

    @Test
    void generatedSubsetsContainExpectedElementsAndEmptySubset() {
        assertThat(GenerateSubsets.generateSubsets(new int[0])).containsExactly(List.of());
        assertThat(GenerateSubsets.generateSubsets(new int[] {1, 2}))
            .containsExactly(List.of(), List.of(1), List.of(2), List.of(1, 2));
        assertThatThrownBy(() -> GenerateSubsets.generateSubsets(null)).isInstanceOf(NullPointerException.class);
    }

    @Test
    void grayCodeConversionUsesKnownValuesAndRoundTripsNonnegativeInputs() {
        assertThat(GrayCodeConversion.binaryToGray(7)).isEqualTo(4);
        assertThat(GrayCodeConversion.binaryToGray(0)).isZero();
        assertThat(GrayCodeConversion.grayToBinary(4)).isEqualTo(7);
        assertThat(GrayCodeConversion.grayToBinary(0)).isZero();
        for (int value = 0; value <= 255; value++) {
            assertThat(GrayCodeConversion.grayToBinary(GrayCodeConversion.binaryToGray(value))).isEqualTo(value);
        }
    }

    @Test
    void hammingDistanceCountsEveryDifferingBit() {
        assertThat(HammingDistance.hammingDistance(1, 4)).isEqualTo(2);
        assertThat(HammingDistance.hammingDistance(0, 0)).isZero();
        assertThat(HammingDistance.hammingDistance(-1, 0)).isEqualTo(32);
    }

    @Test
    void neighboringPowersOfTwoHandleBoundsAndExactPowers() {
        assertThat(HigherLowerPowerOfTwo.nextHigherPowerOfTwo(-3)).isEqualTo(1);
        assertThat(HigherLowerPowerOfTwo.nextHigherPowerOfTwo(1)).isEqualTo(1);
        assertThat(HigherLowerPowerOfTwo.nextHigherPowerOfTwo(9)).isEqualTo(16);
        assertThat(HigherLowerPowerOfTwo.nextLowerPowerOfTwo(-3)).isZero();
        assertThat(HigherLowerPowerOfTwo.nextLowerPowerOfTwo(1)).isEqualTo(1);
        assertThat(HigherLowerPowerOfTwo.nextLowerPowerOfTwo(15)).isEqualTo(8);
        assertThat(HigherLowerPowerOfTwo.nextLowerPowerOfTwo(Integer.MAX_VALUE)).isEqualTo(1 << 30);
    }

    @Test
    void highestSetBitIsOptionalForZeroAndRejectsNegativeInput() {
        assertThat(HighestSetBit.findHighestSetBit(0)).isEmpty();
        assertThat(HighestSetBit.findHighestSetBit(18)).contains(4);
        assertThat(HighestSetBit.findHighestSetBit(Integer.MAX_VALUE)).contains(30);
        assertThatThrownBy(() -> HighestSetBit.findHighestSetBit(-1)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void rightmostSetBitIndexHandlesZeroPositiveAndNegativeValues() {
        assertThat(IndexOfRightMostSetBit.indexOfRightMostSetBit(0)).isEqualTo(-1);
        assertThat(IndexOfRightMostSetBit.indexOfRightMostSetBit(40)).isEqualTo(3);
        assertThat(IndexOfRightMostSetBit.indexOfRightMostSetBit(-12)).isEqualTo(2);
        assertThat(IndexOfRightMostSetBit.indexOfRightMostSetBit(Integer.MIN_VALUE)).isEqualTo(31);
    }

    @ParameterizedTest
    @CsvSource({"0,true", "2,true", "-4,true", "1,false", "-3,false"})
    void evenCheckUsesTheLeastSignificantBit(int number, boolean expected) {
        assertThat(IsEven.isEven(number)).isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource({"1,true", "2,true", "1024,true", "0,false", "-2,false", "12,false"})
    void powerOfTwoCheckRequiresOnePositiveSetBit(int number, boolean expected) {
        assertThat(IsPowerTwo.isPowerTwo(number)).isEqualTo(expected);
    }

    @Test
    void lowestSetBitCanBeIsolatedOrCleared() {
        assertThat(LowestSetBit.isolateLowestSetBit(18)).isEqualTo(2);
        assertThat(LowestSetBit.clearLowestSetBit(18)).isEqualTo(16);
        assertThat(LowestSetBit.isolateLowestSetBit(0)).isZero();
        assertThat(LowestSetBit.clearLowestSetBit(0)).isZero();
        assertThat(LowestSetBit.isolateLowestSetBit(-12)).isEqualTo(4);
        assertThat(LowestSetBit.clearLowestSetBit(-12)).isEqualTo(-16);
    }

    @Test
    void moduloPowerOfTwoMasksExpectedLowBitsAndValidatesExponent() {
        assertThat(ModuloPowerOfTwo.moduloPowerOfTwo(29, 3)).isEqualTo(5);
        assertThat(ModuloPowerOfTwo.moduloPowerOfTwo(8, 3)).isZero();
        assertThat(ModuloPowerOfTwo.moduloPowerOfTwo(-5, 2)).isEqualTo(3);
        assertThatThrownBy(() -> ModuloPowerOfTwo.moduloPowerOfTwo(1, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ModuloPowerOfTwo.moduloPowerOfTwo(1, -1)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @Tag("suspected-bug")
    void moduloPowerOfTwoShouldSupportTheFullIntegerWidthExponent() {
        assertThat(ModuloPowerOfTwo.moduloPowerOfTwo(5, 32)).isEqualTo(5);
    }

    @Test
    void nextHigherSameBitCountFindsSuccessorForRepresentativePatterns() {
        assertThat(NextHigherSameBitCount.nextHigherSameBitCount(6)).isEqualTo(9);
        assertThat(NextHigherSameBitCount.nextHigherSameBitCount(11)).isEqualTo(13);
        assertThat(Integer.bitCount(NextHigherSameBitCount.nextHigherSameBitCount(0b101101)))
            .isEqualTo(Integer.bitCount(0b101101));
    }

    @Test
    void xorBasedUniqueFindersSupportEmptyArraysAndSignedValues() {
        assertThat(NonRepeatingNumberFinder.findNonRepeatingNumber(new int[] {2, 3, 5, 2, 3})).isEqualTo(5);
        assertThat(NonRepeatingNumberFinder.findNonRepeatingNumber(new int[] {-8, 4, 4})).isEqualTo(-8);
        assertThat(NonRepeatingNumberFinder.findNonRepeatingNumber(new int[0])).isZero();
        assertThat(NumberAppearingOddTimes.findOddOccurrence(new int[] {1, 2, 1, 2, 3})).isEqualTo(3);
        assertThat(NumberAppearingOddTimes.findOddOccurrence(new int[] {-4, 7, 7})).isEqualTo(-4);
        assertThat(NumberAppearingOddTimes.findOddOccurrence(new int[0])).isZero();
        assertThat(SingleElement.findSingleElement(new int[] {4, 1, 2, 1, 2})).isEqualTo(4);
        assertThat(SingleElement.findSingleElement(new int[] {-1, 9, 9})).isEqualTo(-1);
        assertThat(SingleElement.findSingleElement(new int[0])).isZero();
        assertThatThrownBy(() -> NonRepeatingNumberFinder.findNonRepeatingNumber(null))
            .isInstanceOf(NullPointerException.class);
    }

    @ParameterizedTest
    @CsvSource({"-1,1,true", "1,-1,true", "1,2,false", "-1,-2,false", "0,-1,true", "0,1,false"})
    void differentSignsUsesSignBits(int first, int second, boolean expected) {
        assertThat(NumbersDifferentSigns.differentSigns(first, second)).isEqualTo(expected);
    }

    @Test
    void oneBitDifferenceRequiresExactlyOneChangedBit() {
        assertThat(OneBitDifference.differByOneBit(1, 2)).isFalse();
        assertThat(OneBitDifference.differByOneBit(1, 3)).isTrue();
        assertThat(OneBitDifference.differByOneBit(7, 3)).isTrue();
        assertThat(OneBitDifference.differByOneBit(3, 3)).isFalse();
        assertThat(OneBitDifference.differByOneBit(1, 4)).isFalse();
        assertThat(OneBitDifference.differByOneBit(Integer.MIN_VALUE, 0)).isTrue();
    }

    @Test
    void onesComplementInvertsBitsAndRejectsInvalidStrings() {
        assertThat(OnesComplement.onesComplement("1010")).isEqualTo("0101");
        assertThat(OnesComplement.onesComplement("0")).isEqualTo("1");
        assertThatThrownBy(() -> OnesComplement.onesComplement("")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OnesComplement.onesComplement("10x1")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OnesComplement.onesComplement(null)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void parityCheckClassifiesNonnegativeValuesByPopulationCount() {
        assertThat(ParityCheck.checkParity(0)).isTrue();
        assertThat(ParityCheck.checkParity(5)).isTrue();
        assertThat(ParityCheck.checkParity(7)).isFalse();
        assertThat(ParityCheck.checkParity(8)).isFalse();
    }

    @Test
    @Tag("suspected-bug")
    void parityCheckShouldCountSetBitsInNegativeTwoComplementValues() {
        assertThat(ParityCheck.checkParity(-3)).isFalse();
    }

    @Test
    void reverseBitsMatchesKnownThirtyTwoBitVectors() {
        assertThat(ReverseBits.reverseBits(43261596)).isEqualTo(964176192);
        assertThat(ReverseBits.reverseBits(1)).isEqualTo(Integer.MIN_VALUE);
        assertThat(ReverseBits.reverseBits(0)).isZero();
        assertThat(ReverseBits.reverseBits(-1)).isEqualTo(-1);
    }

    @Test
    void singleBitOperationsSetClearFlipAndReadLowAndHighPositions() {
        assertThat(SingleBitOperations.flipBit(3, 1)).isEqualTo(1);
        assertThat(SingleBitOperations.flipBit(1, 1)).isEqualTo(3);
        assertThat(SingleBitOperations.setBit(4, 0)).isEqualTo(5);
        assertThat(SingleBitOperations.setBit(5, 2)).isEqualTo(5);
        assertThat(SingleBitOperations.clearBit(7, 1)).isEqualTo(5);
        assertThat(SingleBitOperations.clearBit(5, 1)).isEqualTo(5);
        assertThat(SingleBitOperations.getBit(6, 1)).isEqualTo(1);
        assertThat(SingleBitOperations.getBit(6, 0)).isZero();
        assertThat(SingleBitOperations.getBit(Integer.MIN_VALUE, 31)).isEqualTo(1);
    }

    @Test
    void adjacentBitSwapMovesBothBitParitiesAndIsAnInvolution() {
        assertThat(SwapAdjacentBits.swapAdjacentBits(2)).isEqualTo(1);
        assertThat(SwapAdjacentBits.swapAdjacentBits(43)).isEqualTo(23);
        assertThat(SwapAdjacentBits.swapAdjacentBits(0x40000000)).isEqualTo(0x80000000);
        assertThat(SwapAdjacentBits.swapAdjacentBits(SwapAdjacentBits.swapAdjacentBits(0x12345678)))
            .isEqualTo(0x12345678);
    }

    @Test
    @Tag("suspected-bug")
    void adjacentBitSwapShouldNotSignExtendTheHighestBit() {
        assertThat(SwapAdjacentBits.swapAdjacentBits(Integer.MIN_VALUE)).isEqualTo(0x40000000);
    }

    @Test
    void twosComplementHandlesCarriesWidthAndInvalidInput() {
        assertThat(TwosComplement.twosComplement("1010")).isEqualTo("0110");
        assertThat(TwosComplement.twosComplement("1111")).isEqualTo("0001");
        assertThat(TwosComplement.twosComplement("0000")).isEqualTo("10000");
        assertThat(TwosComplement.twosComplement("1")).isEqualTo("1");
        assertThatThrownBy(() -> TwosComplement.twosComplement("10x1")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> TwosComplement.twosComplement("")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> TwosComplement.twosComplement(null)).isInstanceOf(NullPointerException.class);
    }

    @ParameterizedTest
    @CsvSource({"0,0", "1,4", "1234,17767", "9999,52428"})
    void excessThreeConversionsMatchPerDigitEncoding(int decimal, int expectedXs3) {
        assertThat(Xs3Conversion.binaryToXs3(decimal)).isEqualTo(expectedXs3);
        if (decimal != 0) {
            assertThat(Xs3Conversion.xs3ToBinary(expectedXs3)).isEqualTo(decimal);
        }
    }

    @Test
    @Tag("suspected-bug")
    void excessThreeEncodingShouldRepresentZeroAsOneDigitThree() {
        assertThat(Xs3Conversion.binaryToXs3(0)).isEqualTo(3);
    }
}
