package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.EmptyStackException;
import java.util.NoSuchElementException;
import java.util.Stack;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class StacksBehaviorTest {

    @Test
    void balancedBracketsRecognizesPairsNestingAndInvalidSequences() {
        assertThat(BalancedBrackets.isPaired('(', ')')).isTrue();
        assertThat(BalancedBrackets.isPaired('[', ']')).isTrue();
        assertThat(BalancedBrackets.isPaired('{', '}')).isTrue();
        assertThat(BalancedBrackets.isPaired('<', '>')).isTrue();
        assertThat(BalancedBrackets.isPaired('(', ']')).isFalse();
        assertThat(BalancedBrackets.isBalanced("")).isTrue();
        assertThat(BalancedBrackets.isBalanced("()[]{}<>")).isTrue();
        assertThat(BalancedBrackets.isBalanced("{[()<>]}")).isTrue();
        assertThat(BalancedBrackets.isBalanced("([)]")).isFalse();
        assertThat(BalancedBrackets.isBalanced("(()")).isFalse();
        assertThat(BalancedBrackets.isBalanced("()x")).isFalse();
        assertThatThrownBy(() -> BalancedBrackets.isBalanced(null)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void celebrityFinderIdentifiesCandidateAndRejectsNoCelebrity() {
        assertThat(CelebrityFinder.findCelebrity(new int[][] {{0, 1, 1}, {0, 0, 1}, {0, 0, 0}})).isEqualTo(2);
        assertThat(CelebrityFinder.findCelebrity(new int[][] {{0, 1}, {1, 0}})).isEqualTo(-1);
        assertThat(CelebrityFinder.findCelebrity(new int[][] {{0}})).isZero();
    }

    @ParameterizedTest
    @CsvSource({"0,2,0", "10,2,1010", "255,16,FF", "31,16,1F", "100,10,100"})
    void decimalToAnyBaseConvertsRepresentativeValues(int number, int radix, String expected) {
        assertThat(DecimalToAnyUsingStack.convert(number, radix)).isEqualTo(expected);
    }

    @Test
    void decimalToAnyBaseValidatesNumberAndRadixBounds() {
        assertThatThrownBy(() -> DecimalToAnyUsingStack.convert(-1, 10)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> DecimalToAnyUsingStack.convert(1, 1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> DecimalToAnyUsingStack.convert(1, 17)).isInstanceOf(IllegalArgumentException.class);
        assertThat(DecimalToAnyUsingStack.convert(1, 2)).isEqualTo("1");
        assertThat(DecimalToAnyUsingStack.convert(15, 16)).isEqualTo("F");
    }

    @Test
    void duplicateBracketsDetectsRedundantAndNecessaryParentheses() {
        assertThat(DuplicateBrackets.check("((a+b))")).isTrue();
        assertThat(DuplicateBrackets.check("(a+b)+(c*d)")).isFalse();
        assertThat(DuplicateBrackets.check("()")).isTrue();
        assertThat(DuplicateBrackets.check("a+b")).isFalse();
        assertThatThrownBy(() -> DuplicateBrackets.check(null)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void greatestElementStackTracksMaximumAcrossPushAndPop() {
        GreatestElementConstantTime stack = new GreatestElementConstantTime();
        assertThat(stack.getMaximumElement()).isNull();
        stack.push(3);
        stack.push(8);
        stack.push(4);
        assertThat(stack.getMaximumElement()).isEqualTo(8);
        stack.pop();
        assertThat(stack.getMaximumElement()).isEqualTo(8);
        stack.pop();
        assertThat(stack.getMaximumElement()).isEqualTo(3);
        stack.pop();
        assertThat(stack.getMaximumElement()).isNull();
        assertThatThrownBy(stack::pop).isInstanceOf(NoSuchElementException.class);
    }

    @Test
    @Tag("suspected-bug")
    void greatestElementStackShouldRetainMaximumAfterPoppingDuplicateMaximum() {
        GreatestElementConstantTime stack = new GreatestElementConstantTime();
        stack.push(5);
        stack.push(5);
        stack.pop();
        assertThat(stack.getMaximumElement()).isEqualTo(5);
    }

    @Test
    void infixToPostfixHonorsPrecedenceAndParentheses() {
        assertThat(InfixToPostfix.infix2PostFix("a+b*c")).isEqualTo("abc*+");
        assertThat(InfixToPostfix.infix2PostFix("(a+b)*c")).isEqualTo("ab+c*");
        assertThat(InfixToPostfix.infix2PostFix("a^b*c-d/e")).isEqualTo("ab^c*de/-");
        assertThatThrownBy(() -> InfixToPostfix.infix2PostFix("(a+b")).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @Tag("suspected-bug")
    void infixToPostfixShouldTreatExponentiationAsRightAssociative() {
        assertThat(InfixToPostfix.infix2PostFix("a^b^c")).isEqualTo("abc^^");
    }

    @Test
    void infixToPrefixHonorsPrecedenceParenthesesAndEmptyInput() {
        assertThat(InfixToPrefix.infix2Prefix("a+b*c")).isEqualTo("+a*bc");
        assertThat(InfixToPrefix.infix2Prefix("(a+b)*c")).isEqualTo("*+abc");
        assertThat(InfixToPrefix.infix2Prefix(" a-b ")).isEqualTo("-ab");
        assertThat(InfixToPrefix.infix2Prefix("  ")).isEmpty();
        assertThatThrownBy(() -> InfixToPrefix.infix2Prefix("(a+b")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> InfixToPrefix.infix2Prefix(null)).isInstanceOf(NullPointerException.class);
    }

    @Test
    void largestRectangleHandlesEmptyFlatAndMixedHistograms() {
        assertThat(LargestRectangle.largestRectangleHistogram(new int[0])).isEqualTo("0");
        assertThat(LargestRectangle.largestRectangleHistogram(new int[] {0, 0})).isEqualTo("0");
        assertThat(LargestRectangle.largestRectangleHistogram(new int[] {2, 2, 2})).isEqualTo("6");
        assertThat(LargestRectangle.largestRectangleHistogram(new int[] {2, 1, 5, 6, 2, 3})).isEqualTo("10");
    }

    @Test
    void maximumMinimumWindowComputesMaximumOfMinimaForEachSize() {
        assertThat(MaximumMinimumWindow.calculateMaxOfMin(new int[] {10, 20, 30, 50, 10, 70, 30}, 7))
            .containsExactly(0, 70, 30, 20, 10, 10, 10, 10);
        assertThat(MaximumMinimumWindow.calculateMaxOfMin(new int[] {4}, 1)).containsExactly(0, 4);
        assertThat(MaximumMinimumWindow.calculateMaxOfMin(new int[0], 0)).containsExactly(0);
    }

    @Test
    void singleStackMinStackTracksTopAndMinimumAndDefinesEmptyBehavior() {
        MinStackUsingSingleStack stack = new MinStackUsingSingleStack();
        assertThatThrownBy(stack::top).isInstanceOf(EmptyStackException.class);
        assertThatThrownBy(stack::getMin).isInstanceOf(EmptyStackException.class);
        stack.pop();
        stack.push(5);
        stack.push(2);
        stack.push(3);
        assertThat(stack.top()).isEqualTo(3);
        assertThat(stack.getMin()).isEqualTo(2);
        stack.pop();
        stack.pop();
        assertThat(stack.top()).isEqualTo(5);
        assertThat(stack.getMin()).isEqualTo(5);
    }

    @Test
    void singleStackMinStackShouldRetainMinimumAfterPoppingDuplicateMinimum() {
        MinStackUsingSingleStack stack = new MinStackUsingSingleStack();
        stack.push(2);
        stack.push(2);
        stack.pop();
        assertThat(stack.getMin()).isEqualTo(2);
    }

    @Test
    void twoStackMinStackSupportsDuplicatesAndRestoresPriorMinimum() {
        MinStackUsingTwoStacks stack = new MinStackUsingTwoStacks();
        stack.push(4);
        stack.push(2);
        stack.push(2);
        stack.push(7);
        assertThat(stack.top()).isEqualTo(7);
        assertThat(stack.getMin()).isEqualTo(2);
        stack.pop();
        stack.pop();
        assertThat(stack.getMin()).isEqualTo(2);
        stack.pop();
        assertThat(stack.getMin()).isEqualTo(4);
        stack.pop();
        assertThatThrownBy(stack::top).isInstanceOf(EmptyStackException.class);
        assertThatThrownBy(stack::getMin).isInstanceOf(EmptyStackException.class);
    }

    @Test
    void nextGreaterElementsUsesFirstGreaterValueToTheRightAndZeroWhenAbsent() {
        assertThat(NextGreaterElement.findNextGreaterElements(new int[] {2, 7, 3, 5, 4, 6, 8}))
            .containsExactly(7, 8, 5, 6, 6, 8, 0);
        assertThat(NextGreaterElement.findNextGreaterElements(new int[] {4, 4, 1})).containsExactly(0, 0, 0);
        assertThat(NextGreaterElement.findNextGreaterElements(new int[0])).isEmpty();
        assertThatThrownBy(() -> NextGreaterElement.findNextGreaterElements(null)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void nextSmallerElementsFindsNearestSmallerValueOnTheLeft() {
        assertThat(NextSmallerElement.findNextSmallerElements(new int[] {2, 7, 3, 5, 4, 6, 8}))
            .containsExactly(-1, 2, 2, 3, 3, 4, 6);
        assertThat(NextSmallerElement.findNextSmallerElements(new int[] {3, 3, 2})).containsExactly(-1, -1, -1);
        assertThat(NextSmallerElement.findNextSmallerElements(new int[0])).isEmpty();
        assertThatThrownBy(() -> NextSmallerElement.findNextSmallerElements(null)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void palindromeWithStackIgnoresCaseAndHandlesEmptyAndRepeatedCalls() {
        PalindromeWithStack checker = new PalindromeWithStack();
        assertThat(checker.checkPalindrome("RaceCar")).isTrue();
        assertThat(checker.checkPalindrome("stack")).isFalse();
        assertThat(checker.checkPalindrome("")).isTrue();
        assertThat(checker.checkPalindrome("level")).isTrue();
    }

    @Test
    void postfixEvaluatorEvaluatesArithmeticAndRejectsInvalidStackShapes() {
        assertThat(PostfixEvaluator.evaluatePostfix("5 6 + 2 *")).isEqualTo(22);
        assertThat(PostfixEvaluator.evaluatePostfix("20 5 - 3 /")).isEqualTo(5);
        assertThat(PostfixEvaluator.evaluatePostfix("8 3 /")).isEqualTo(2);
        assertThatThrownBy(() -> PostfixEvaluator.evaluatePostfix("1 2")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> PostfixEvaluator.evaluatePostfix("1 +")).isInstanceOf(EmptyStackException.class);
        assertThatThrownBy(() -> PostfixEvaluator.evaluatePostfix("1 x +")).isInstanceOf(NumberFormatException.class);
    }

    @Test
    void postfixToInfixValidatesAndConvertsOperandsAndOperators() {
        assertThat(PostfixToInfix.isOperator('+')).isTrue();
        assertThat(PostfixToInfix.isOperator('^')).isTrue();
        assertThat(PostfixToInfix.isOperator('a')).isFalse();
        assertThat(PostfixToInfix.isValidPostfixExpression("a")).isTrue();
        assertThat(PostfixToInfix.isValidPostfixExpression("ab+c*")).isTrue();
        assertThat(PostfixToInfix.isValidPostfixExpression("ab+*")).isFalse();
        assertThat(PostfixToInfix.getPostfixToInfix("")).isEmpty();
        assertThat(PostfixToInfix.getPostfixToInfix("ab+c*")).isEqualTo("((a+b)*c)");
        assertThatThrownBy(() -> PostfixToInfix.getPostfixToInfix("ab+*")).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void prefixEvaluatorPreservesOperandOrderAndRejectsInvalidStackShapes() {
        assertThat(PrefixEvaluator.evaluatePrefix("+ * 2 3 4")).isEqualTo(10);
        assertThat(PrefixEvaluator.evaluatePrefix("- 20 5")).isEqualTo(15);
        assertThat(PrefixEvaluator.evaluatePrefix("/ 8 3")).isEqualTo(2);
        assertThatThrownBy(() -> PrefixEvaluator.evaluatePrefix("1 2")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> PrefixEvaluator.evaluatePrefix("+ 1")).isInstanceOf(EmptyStackException.class);
        assertThatThrownBy(() -> PrefixEvaluator.evaluatePrefix("+ 1 x")).isInstanceOf(NumberFormatException.class);
    }

    @Test
    void prefixToInfixHandlesValidEmptyAndMalformedExpressions() {
        assertThat(PrefixToInfix.isOperator('-')).isTrue();
        assertThat(PrefixToInfix.isOperator('x')).isFalse();
        assertThat(PrefixToInfix.getPrefixToInfix("")).isEmpty();
        assertThat(PrefixToInfix.getPrefixToInfix("*+abc")).isEqualTo("((a+b)*c)");
        assertThatThrownBy(() -> PrefixToInfix.getPrefixToInfix(null)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> PrefixToInfix.getPrefixToInfix("+a")).isInstanceOf(EmptyStackException.class);
        assertThatThrownBy(() -> PrefixToInfix.getPrefixToInfix("abc")).isInstanceOf(ArithmeticException.class);
    }

    @Test
    void smallestElementStackTracksMinimumAndReturnsNullWhenEmptied() {
        SmallestElementConstantTime stack = new SmallestElementConstantTime();
        assertThat(stack.getMinimumElement()).isNull();
        stack.push(5);
        stack.push(2);
        stack.push(3);
        assertThat(stack.getMinimumElement()).isEqualTo(2);
        stack.pop();
        stack.pop();
        assertThat(stack.getMinimumElement()).isEqualTo(5);
        stack.pop();
        assertThat(stack.getMinimumElement()).isNull();
        assertThatThrownBy(stack::pop).isInstanceOf(NoSuchElementException.class);
    }

    @Test
    @Tag("suspected-bug")
    void smallestElementStackShouldRetainMinimumAfterPoppingDuplicateMinimum() {
        SmallestElementConstantTime stack = new SmallestElementConstantTime();
        stack.push(2);
        stack.push(2);
        stack.pop();
        assertThat(stack.getMinimumElement()).isEqualTo(2);
    }

    @Test
    void sortStackPlacesLargestAtTopAndHandlesEmptyInput() {
        Stack<Integer> stack = new Stack<>();
        SortStack.sortStack(stack);
        assertThat(stack).isEmpty();
        stack.push(3);
        stack.push(-1);
        stack.push(2);
        stack.push(2);
        SortStack.sortStack(stack);
        assertThat(stack).containsExactly(-1, 2, 2, 3);
    }

    @Test
    void stackPostfixNotationEvaluatesAllOperatorsAndRejectsMalformedExpressions() {
        assertThat(StackPostfixNotation.postfixEvaluate("5 6 + 2 *")).isEqualTo(22);
        assertThat(StackPostfixNotation.postfixEvaluate("20 5 -")).isEqualTo(15);
        assertThat(StackPostfixNotation.postfixEvaluate("20 5 /")).isEqualTo(4);
        assertThatThrownBy(() -> StackPostfixNotation.postfixEvaluate("1 +")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> StackPostfixNotation.postfixEvaluate("1 2")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> StackPostfixNotation.postfixEvaluate("1 2 ?")).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void twoQueueStackMaintainsLifoSizeAndEmptyBehavior() {
        StackUsingTwoQueues stack = new StackUsingTwoQueues();
        assertThat(stack.isEmpty()).isTrue();
        assertThat(stack.peek()).isNull();
        assertThat(stack.size()).isZero();
        assertThatThrownBy(stack::pop).isInstanceOf(NoSuchElementException.class);
        stack.push(1);
        stack.push(2);
        assertThat(stack.peek()).isEqualTo(2);
        assertThat(stack.size()).isEqualTo(2);
        assertThat(stack.pop()).isEqualTo(2);
        assertThat(stack.pop()).isEqualTo(1);
        assertThat(stack.isEmpty()).isTrue();
    }

    @Test
    void stockSpanHandlesIncreasingDecreasingAndEqualPrices() {
        assertThat(StockSpanProblem.calculateSpan(new int[] {100, 80, 60, 70, 60, 75, 85}))
            .containsExactly(1, 1, 1, 2, 1, 4, 6);
        assertThat(StockSpanProblem.calculateSpan(new int[] {2, 3, 4})).containsExactly(1, 2, 3);
        assertThat(StockSpanProblem.calculateSpan(new int[] {4, 3, 2})).containsExactly(1, 1, 1);
        assertThat(StockSpanProblem.calculateSpan(new int[] {5, 5, 5})).containsExactly(1, 2, 3);
        assertThat(StockSpanProblem.calculateSpan(new int[0])).isEmpty();
        assertThatThrownBy(() -> StockSpanProblem.calculateSpan(null)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void trappingRainwaterCountsBasinsAndHandlesFlatOrEmptyArrays() {
        assertThat(TrappingRainwater.trap(new int[] {4, 2, 0, 3, 2, 5})).isEqualTo(9);
        assertThat(TrappingRainwater.trap(new int[] {3, 0, 2})).isEqualTo(2);
        assertThat(TrappingRainwater.trap(new int[] {1, 2, 3})).isZero();
        assertThat(TrappingRainwater.trap(new int[0])).isZero();
    }

    @Test
    void validParenthesesAcceptsCorrectNestingAndRejectsInvalidInputs() {
        assertThat(ValidParentheses.isValid("")).isTrue();
        assertThat(ValidParentheses.isValid("()[]{}")).isTrue();
        assertThat(ValidParentheses.isValid("{[()]}")).isTrue();
        assertThat(ValidParentheses.isValid("(]")).isFalse();
        assertThat(ValidParentheses.isValid("([)]")).isFalse();
        assertThat(ValidParentheses.isValid("(()")).isFalse();
        assertThat(ValidParentheses.isValid("ab")).isFalse();
        assertThat(ValidParentheses.isValid(null)).isFalse();
    }
}
