package com.capco;

import java.util.Arrays;
import java.util.PriorityQueue;

/*
    Given an array of meeting intervals, determine the minimum number of conference rooms required to accommodate all meetings.
    e,g Input: [[0,30], [5,10], [15,20]]            Output: 2

    This problem combines two concepts we've already covered: Merge Intervals and PriorityQueue.
    Sort meetings by their start times. Use a min-heap to track the end times of meetings occupying conference rooms.
    Think about when the earliest available room can be reused.

    Operation	    Complexity
    Sort intervals	O(N log N)
    Iterate through intervals	O(N)
    queue.peek()	O(1)
    queue.poll()	O(log N)
    queue.offer()	O(log N)
    Overall time complexity	O(N log N)
    Auxiliary space complexity	O(N)

    Pattern - Whenever you need to repeatedly retrieve the minimum or maximum element efficiently
    while dynamically inserting and removing elements, consider a PriorityQueue.

 */
public class MeetingRoomsII {

    public int minMeetingRooms(int[][] intervals) {

        Arrays.sort(intervals, (o1, o2) -> Integer.compare(o1[0], o2[0]));  //// Sort meetings by start time
        //// Min-heap containing meeting end times
        PriorityQueue<Integer> queue = new PriorityQueue<>();

        for (int[] interval : intervals) {

            int startTime = interval[0];
            int endTime = interval[1];

            // Reuse a room if it is available
            if (!queue.isEmpty() && startTime >= queue.peek()) {
                queue.poll();
            }

            //// Update existing room or allocate a new room
            queue.offer(endTime);
        }

        return queue.size();
    }

}
