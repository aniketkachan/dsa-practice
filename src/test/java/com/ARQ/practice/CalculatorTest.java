package com.ARQ.practice;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CalculatorTest {

    @Test
    public void checkForEmptyInput(){
        Calculator solution = new Calculator();

        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> solution.evaluate(new String[]{})
        );
    }

    @Test
    public void checkSimpleCalculation(){
        Calculator solution = new Calculator();

        Assertions.assertEquals(
                5,
                solution.evaluate(new String[]{"2", "3", "+"})
        );
    }
    @Test
    public void checkSubtraction(){
        Calculator solution = new Calculator();

        Assertions.assertEquals(
                1,
                solution.evaluate(new String[]{"3", "2", "-"})
        );
    }
    @Test
    public void checkMul(){
        Calculator solution = new Calculator();

        Assertions.assertEquals(
                6,
                solution.evaluate(new String[]{"2", "3", "*"})
        );
    }
    @Test
    public void checkDiv(){
        Calculator solution = new Calculator();

        Assertions.assertEquals(
                1,
                solution.evaluate(new String[]{"3", "2", "/"})
        );
    }

    @Test
    public void testSingleOperand(){
        Calculator solution = new Calculator();

        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> solution.evaluate(new String[]{ "2", "/"})
        );
    }

    @Test
    public void checkForNull(){
        Calculator solution = new Calculator();

        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> solution.evaluate(null)
        );
    }
    @Test
    public void testForSingleNumber(){
        Calculator solution = new Calculator();

        Assertions.assertEquals(
                43,
                solution.evaluate(new String[]{"43"})
        );
    }

    @Test
    public void testNestedInput(){
        Calculator solution = new Calculator();

        Assertions.assertEquals(
                10,
                solution.evaluate(new String[]{"4", "3", "2","*","+"})
        );
    }

    @Test
    public void testNegate(){
        Calculator solution = new Calculator();

        Assertions.assertEquals(
                -4,
                solution.evaluate(new String[]{"4","neg"})
        );
    }

    @Test
    public void testSimpleABS(){
        Calculator solution = new Calculator();

        Assertions.assertEquals(
                5,
                solution.evaluate(new String[]{"-5","abs"})
        );
    }

    @Test
    public void testBinaryAndUnary(){
        Calculator solution = new Calculator();

        Assertions.assertEquals(
                -5,
                solution.evaluate(new String[]{"2", "3","+","neg"})
        );
    }

    @Test
    public void testDoubleNeg(){
        Calculator solution = new Calculator();

        Assertions.assertEquals(
                2,
                solution.evaluate(new String[]{"2", "neg", "neg"})
        );
    }

    @Test
    public void testAbsMul(){
        Calculator solution = new Calculator();

        Assertions.assertEquals(
                6,
                solution.evaluate(new String[]{"2", "-3", "abs", "*"})
        );
    }

    @Test
    public void checkOnlyNeg(){
        Calculator solution = new Calculator();

        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> solution.evaluate(new String[]{"neg"})
        );
    }

    @Test
    public void testDupOperator(){
        Calculator solution = new Calculator();

        Assertions.assertEquals(
                9,
                solution.evaluate(new String[]{"3","dup","*"})
        );
    }

    @Test
    public void testDropOperator(){
        Calculator solution = new Calculator();

        Assertions.assertEquals(
                2,
                solution.evaluate(new String[]{"2","9","drop"})
        );
    }

    @Test
    public void testSwapOperator(){
        Calculator solution = new Calculator();

        Assertions.assertEquals(
                -5,
                solution.evaluate(new String[]{"8","3","swap","-"})
        );
    }

    @Test
    public void check3(){
        Calculator solution = new Calculator();

        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> solution.evaluate(new String[]{"2","dup"})
        );
    }


}
