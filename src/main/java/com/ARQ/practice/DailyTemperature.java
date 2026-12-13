package com.ARQ.practice;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/*
    Given daily temperatures, return how many days each day must wait for a strictly warmer temperature. Return 0 if no warmer day follows.
    e.g. Input:  [73, 74, 75, 71, 69, 72, 76, 73]
Output: [ 1,  1,  4,  2,  1,  1,  0,  0]

I maintain a stack of unresolved day indices, with temperatures non-increasing from bottom to top.
Each new day resolves waiting days that are cooler, and the index difference gives their waiting time.

Complexity: O(n) time, because each index is pushed once and popped at most once. O(n) auxiliary space for the stack.

dailyTemperatures - O (n^2)
dailyTemperaturesV1 - O(n)
 */
public class DailyTemperature {

    public int[] dailyTemperatures(int[] temperatures){

        List<Integer> result = new ArrayList<>();
        if (temperatures.length == 0){
            return new int[]{};
        }else if (temperatures.length == 1){
            return new int[]{0};
        }

        for (int i =0 ; i < temperatures.length; i ++){

            int cnt = 0;
            for (int j= i+1; j < temperatures.length; j++){
                if (temperatures[i] < temperatures[j]){
                    cnt = j-i;
                    break;
                }
            }
            result.add(cnt);
        }

        return result.stream().mapToInt(e-> e.intValue()).toArray();
    }

    public int[] dailyTemperaturesV1(int[] temperatures){

        int[] result = new int[temperatures.length];

        //73 71 74
        Deque<Integer> waitingDays = new ArrayDeque<>();
        for (int i =0 ; i < temperatures.length; i ++){

            while  (!waitingDays.isEmpty()
                    && temperatures[i] > temperatures[waitingDays.peek()]){

                int previousDayIndex = waitingDays.pop();
                result[previousDayIndex] = i - previousDayIndex;
            }
            waitingDays.push(i);
        }

        return result;
    }
}
