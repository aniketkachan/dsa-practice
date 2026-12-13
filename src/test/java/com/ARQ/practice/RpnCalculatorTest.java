package com.ARQ.practice;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class RpnCalculatorTest {

    @Test
    void evaluatesSingleNumber() {
        RpnCalculator calculator = new RpnCalculator();

        assertEquals(42, calculator.evaluate(new String[]{"42"}));
    }

    @Test
    void evaluatesAddNumber() {
        RpnCalculator calculator = new RpnCalculator();

        assertEquals(5, calculator.evaluate(new String[]{"2","3","+"}));
    }

    @Test
    void evaluatesSubtraction() {
        RpnCalculator calculator = new RpnCalculator();

        assertEquals(5, calculator.evaluate(new String[]{"8","3","-"}));
    }

    @Test
    void evaluatesMultiplication() {
        RpnCalculator calculator = new RpnCalculator();

        assertEquals(-6, calculator.evaluate(new String[]{"-3","2","*"}));
    }

    @Test
    void evaluatesDivision() {
        RpnCalculator calculator = new RpnCalculator();

        assertEquals(4, calculator.evaluate(new String[]{"8","2","/"}));
    }

    @Test
    void evaluatesTruncation() {
        RpnCalculator calculator = new RpnCalculator();

        assertEquals(-2, calculator.evaluate(new String[]{"-7","3","/"}));
    }

    @Test
    void evaluatesCombinedOperations() {
        RpnCalculator calculator = new RpnCalculator();

        assertEquals(9, calculator.evaluate(new String[]{"2","1","+","3","*"}));
    }

    @Test
    void evaluatesZeroResult() {
        RpnCalculator calculator = new RpnCalculator();

        assertEquals(0, calculator.evaluate(new String[]{"3","3","-"}));
    }

    @Test
    void evaluatesNestedExpression() {
        RpnCalculator calculator = new RpnCalculator();

        assertEquals(14, calculator.evaluate(new String[]{"2", "3", "4", "*", "+"}));
    }

    @Test
    void evaluatesZeroOperand() {
        RpnCalculator calculator = new RpnCalculator();

        assertEquals(3, calculator.evaluate(
                new String[]{"0", "3", "+"}
        ));
    }

    @Test
    void usesZeroIntermediateResult() {
        RpnCalculator calculator = new RpnCalculator();

        assertEquals(0, calculator.evaluate(
                new String[]{"3", "3", "-", "2", "*"}
        ));
    }

    @Test
    void rejectsInsufficientOperands() {
        RpnCalculator calculator = new RpnCalculator();

        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.evaluate(new String[]{"2", "+"})
        );
    }

    @Test
    void invalidInput() {
        RpnCalculator calculator = new RpnCalculator();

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
        RpnCalculator calculator = new RpnCalculator();

        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.evaluate(new String[]{"2", "3"})
        );
    }

    @Test
    void rejectsDivisionByZero() {
        RpnCalculator calculator = new RpnCalculator();

        assertThrows(
                ArithmeticException.class,
                () -> calculator.evaluate(new String[]{"2", "0","/"})
        );
    }

    @Test
    void rejectsLeftoverOperandsAfterOperation() {
        RpnCalculator calculator = new RpnCalculator();

        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.evaluate(
                        new String[]{"2", "3", "+", "4"}
                )
        );
    }
}

