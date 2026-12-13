package com.ARQ.practice;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MinStackTest {

    @Test
    void restoresPreviousMinimumAfterPop() {
        MinStack stack = new MinStack();
        stack.push(-2);
        stack.push(0);
        stack.push(-3);

        assertEquals(-3, stack.getMin());

        stack.pop();

        assertEquals(0, stack.top());
        assertEquals(-2, stack.getMin());
    }

    @Test
    void topAndMinBothReturnOneValue() {
        MinStack stack = new MinStack();
        stack.push(-2);

        assertEquals(-2, stack.getMin());
        assertEquals(-2, stack.top());
    }

    @Test
    void test1() {
        MinStack stack = new MinStack();
        stack.push(5);
        stack.push(3);
        stack.push(7);

        stack.pop();
        assertEquals(3, stack.getMin());
    }

    @Test
    void test2() {
        MinStack stack = new MinStack();
        stack.push(5);
        stack.push(3);

        stack.pop();
        assertEquals(5, stack.getMin());
    }

    @Test
    void test3() {
        MinStack stack = new MinStack();
        stack.push(2);
        stack.push(1);
        stack.push(1);

        stack.pop();
        assertEquals(1, stack.getMin());
    }

}
