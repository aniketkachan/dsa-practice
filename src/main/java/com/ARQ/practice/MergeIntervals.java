package com.ARQ.practice;

import java.util.Arrays;
import java.util.LinkedList;

/*
    After sorting by start, I compare each interval with the last merged interval.
    If they overlap, I extend its end to the larger endpoint. Otherwise, I append a new interval.

    Complexity: O(n log n) time for sorting plus an O(n) scan, with O(n) space for the result and sorting workspace.

    Remember its key rule: compare the current interval with the last merged interval, not the previous input interval.
 */
public class MergeIntervals {
    // 0, 1
    //{1, 3},
    //{2, 6},
    //{8, 10}
    public int[][] merge(int[][] intervals){

        if (intervals.length == 0){
            return new int[][]{};
        }

        Arrays.sort(intervals, (a,  b) -> Integer.compare(a[0], b[0]) );

        LinkedList<int[]> result = new LinkedList<>();
        result.add(intervals[0].clone());

        for (int i = 1; i< intervals.length; i++){

            int[] currentInterval = intervals[i];
            int[] lastMergedInterval = result.getLast();

            if (lastMergedInterval[1]>=currentInterval[0]){
                lastMergedInterval[1] = Math.max(currentInterval[1], lastMergedInterval[1]);
            }else{
                result.add(currentInterval.clone());
            }
        }

        return result.toArray( new int[result.size()][]);
    }
}
