package com.ARQ.practice;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

public class ValidParenthesesTest {

    @Test
    public void checkValid(){
        ValidParentheses solution = new ValidParentheses();

        Assertions.assertEquals(
                true,
                solution.isValid("()")
        );
    }

    @Test
    public void checkSequencialPair(){
        ValidParentheses solution = new ValidParentheses();

        Assertions.assertEquals(
                true,
                solution.isValid("()[]{}")
        );
    }

    @Test
    public void checkMixedValidPair(){
        ValidParentheses solution = new ValidParentheses();

        Assertions.assertEquals(
                true,
                solution.isValid("([])")
        );
    }

    @Test
    public void checkMixedWrongPair(){
        ValidParentheses solution = new ValidParentheses();

        Assertions.assertEquals(
                false,
                solution.isValid("(]")
        );
    }

    @Test
    public void checkMixedMultipleWrongPair(){
        ValidParentheses solution = new ValidParentheses();

        Assertions.assertEquals(
                false,
                solution.isValid("([)]")
        );
    }

    @Test
    public void checkSingle(){
        ValidParentheses solution = new ValidParentheses();

        Assertions.assertEquals(
                false,
                solution.isValid("(")
        );
    }

    @Test
    public void checkEmpty(){
        ValidParentheses solution = new ValidParentheses();

        Assertions.assertEquals(
                true,
                solution.isValid("")
        );
    }

    @Test
    void rejectsClosingBracketWithoutOpening() {
        ValidParentheses solver = new ValidParentheses();

        assertFalse(solver.isValid("]"));
        assertFalse(solver.isValid("())"));
    }
}
