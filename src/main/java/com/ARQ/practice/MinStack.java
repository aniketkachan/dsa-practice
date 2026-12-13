package com.ARQ.practice;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

/*
    The Min Stack problem asks you to design a stack data structure that supports standard stack operations (push, pop, top)
    plus getMin to return the smallest element, all in O(1) time complexity.

    I maintain two stacks. One stores the values; the other stores the minimum at each depth.
    Every push adds to both, and every pop removes from both.
    That lets me retrieve the current minimum without scanning.

    Complexity: push() is O(1) amortized with ArrayDeque; pop(), top() and getMin() are O(1). Total space is O(n).
 */
public class MinStack {
    Deque<Integer> values = new ArrayDeque<>();
    Deque<Integer> minStorage = new ArrayDeque<>();

    public void push(int value) {
        Integer peek = minStorage.peek();
        if (peek == null){
            minStorage.push(value);
        }else{
            minStorage.push(Math.min(value, peek));
        }
        values.push(value);
    }
    public void pop() {
        values.pop();
        minStorage.pop();
    }
    public int top() {
        return values.peek();
    }
    public int getMin() {
        return  minStorage.peek();
    }
}