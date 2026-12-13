package com.ARQ.practice;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class RpnCalculatorTestV1 {

    @Test
    void evaluatesSingleNumber() {
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertEquals(42, calculator.evaluate(new String[]{"42"}));
    }

    @Test
    void evaluatesAddNumber() {
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertEquals(5, calculator.evaluate(new String[]{"2","3","+"}));
    }

    @Test
    void evaluatesSubtraction() {
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertEquals(5, calculator.evaluate(new String[]{"8","3","-"}));
    }

    @Test
    void evaluatesMultiplication() {
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertEquals(-6, calculator.evaluate(new String[]{"-3","2","*"}));
    }

    @Test
    void evaluatesDivision() {
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertEquals(4, calculator.evaluate(new String[]{"8","2","/"}));
    }

    @Test
    void evaluatesTruncation() {
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertEquals(-2, calculator.evaluate(new String[]{"-7","3","/"}));
    }

    @Test
    void evaluatesCombinedOperations() {
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertEquals(9, calculator.evaluate(new String[]{"2","1","+","3","*"}));
    }

    @Test
    void evaluatesZeroResult() {
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertEquals(0, calculator.evaluate(new String[]{"3","3","-"}));
    }

    @Test
    void evaluatesNestedExpression() {
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertEquals(14, calculator.evaluate(new String[]{"2", "3", "4", "*", "+"}));
    }

    @Test
    void evaluatesZeroOperand() {
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertEquals(3, calculator.evaluate(
                new String[]{"0", "3", "+"}
        ));
    }

    @Test
    void usesZeroIntermediateResult() {
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertEquals(0, calculator.evaluate(
                new String[]{"3", "3", "-", "2", "*"}
        ));
    }

    @Test
    void rejectsInsufficientOperands() {
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.evaluate(new String[]{"2", "+"})
        );
    }

    @Test
    void invalidInput() {
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.evaluate(new String[]{})
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.evaluate(null)

        );
        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.evaluate(new String[]{"abc"})

        );
    }

    @Test
    void rejectsLeftOverOperands() {
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.evaluate(new String[]{"2", "3"})
        );
    }

    @Test
    void rejectsDivisionByZero() {
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertThrows(
                ArithmeticException.class,
                () -> calculator.evaluate(new String[]{"2", "0","/"})
        );
    }

    @Test
    void rejectsLeftoverOperandsAfterOperation() {
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.evaluate(
                        new String[]{"2", "3", "+", "4"}
                )
        );
    }

    @Test
    void validateNegate(){
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertEquals(
                -5, calculator.evaluate(new String[]{"5","neg"})
        );
    }

    @Test
    void validateNegateTest1(){
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertEquals(
                5, calculator.evaluate(new String[]{"-5","neg"})
        );
    }
    @Test
    void validateNegateTest2(){
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertEquals(
                0, calculator.evaluate(new String[]{"0","neg"})
        );
    }

    @Test
    void validateNegateTest3(){
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertEquals(
                5, calculator.evaluate(new String[]{"5","neg","neg"})
        );
    }
    @Test
    void validateNegateTest4(){
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertEquals(
                -5, calculator.evaluate(new String[]{"2","3","+","neg"})
        );
    }

    @Test
    void validateNegateTest5(){
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertEquals(
                -6, calculator.evaluate(new String[]{"2","3","neg","*"})
        );
    }
    @Test
    void validateNegateTest6(){
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.evaluate(
                        new String[]{"neg"}
                )
        );
    }

    @Test
    void rejectsNegationBeforeAnyOperand() {
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.evaluate(new String[]{"neg", "5"})
        );
    }

    @Test
    void identifyMax() {
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertEquals(
                7,
                calculator.evaluate(new String[]{"3", "7", "max"})
        );
    }

    @Test
    void identifyMaxWithBothNegative() {
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertEquals(
                -3,
                calculator.evaluate(new String[]{"-3", "-7", "max"})
        );
    }

    @Test
    void identifyMaxWithNagation() {
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertEquals(
                -5,
                calculator.evaluate(new String[]{"2", "5", "max", "neg"})
        );
    }

    @Test
    void testIllgalArgumentForMax() {
        RpnCalculatorV1 calculator = new RpnCalculatorV1();

        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.evaluate(new String[]{"2", "max"})
        );
    }
}

