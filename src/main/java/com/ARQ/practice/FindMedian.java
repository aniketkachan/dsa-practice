package com.ARQ.practice;

import java.util.Comparator;
import java.util.PriorityQueue;

/*
    Find Median from Data Stream
Numbers arrive one at a time. After each addition, return the median of all numbers received so far.
The median is the middle value when the numbers are sorted:


Odd count → take the middle value.
Even count → average the two middle values.

    Insertion takes O(log n), including rebalancing.
    Finding the median takes O(1), because the middle values are available at the heap tops.
    Total storage is O(n).

 */
public class FindMedian {

    private final PriorityQueue<Integer> lower =
            new PriorityQueue<>(Comparator.reverseOrder());

    private final PriorityQueue<Integer> upper =
            new PriorityQueue<>();

    public void addNum(int number){

        if (lower.isEmpty() || number < lower.peek()) {
            lower.add(number);
        }else{
            upper.add(number);
        }

        /* We’ll maintain two rules:
        1. Every value in lower is at most every value in upper.
        2. Their sizes are equal, or lower has one extra element. */

        if (upper.size() > lower.size() ){
            lower.offer(upper.poll());
        }else if (lower.size() > upper.size() +1 ){
            upper.offer(lower.poll());
        }
    }
    public double findMedian(){
        if(lower.size() == upper.size()) {
            return ((double) lower.peek() + upper.peek()) / 2.0;
        }
        return lower.peek();
    }

}
