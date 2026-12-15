package com.capitalone;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/*
    Given a 3D array representing the meeting schedules of multiple employees and a required meeting duration in minutes, find the earliest time slot when all employees are available simultaneously for the required duration.
    Assumptions:
    - Meeting times are represented as minutes from midnight.
    - Each employee can have multiple meetings.
    - Meetings may overlap and may not be sorted.
    - Working hours are 09:00–17:00.
    - Return [-1, -1] if no suitable slot exists.

    e.g. int[][][] schedule = {
        { {540, 600}, {720, 780} },  // Employee 1
        { {570, 630}, {840, 900} },  // Employee 2
        { {660, 690}, {780, 840} }   // Employee 3
    };

    int duration = 30;
    int dayStart = 540;  // 09:00
    int dayEnd = 1020;   // 17:00
Output -
    [630, 660]

    The key pattern remains the same as Merge Intervals:
    Flatten → Sort → Find gaps → Check duration.

    Where N is the total number of meetings across all employees:
Operation	Complexity
Flatten schedules	O(N)
Sort meetings	O(N log N)
Find free slots	O(N)
Overall time	O(N log N)
Auxiliary space	O(N)

 */
public class FindFreeSlot {

    public int[] findFreeSlot(int[][][] schedule,
                              int duration,
                              int dayStart,
                              int dayEnd) {

        List<int[]> meetings = new ArrayList<>();

        // Step 1: Flatten all employee schedules
        for (int[][] employee : schedule) {
            for (int[] meeting : employee) {
                meetings.add(meeting);
            }
        }

        // Step 2: Sort by meeting start time
        meetings.sort(Comparator.comparingInt(a -> a[0]));

        int previousEnd = dayStart;

        // Step 3: Find the earliest available gap
        for (int[] meeting : meetings) {

            int start = Math.max(meeting[0], dayStart);
            int end = Math.min(meeting[1], dayEnd);

            // Ignore meetings outside working hours
            if (start >= end) {
                continue;
            }

            if (start - previousEnd >= duration) {
                return new int[]{
                        previousEnd,
                        previousEnd + duration
                };
            }

            previousEnd = Math.max(previousEnd, end);   //update previous end.
        }

        // Step 4: Check after the last meeting
        if (dayEnd - previousEnd >= duration) {
            return new int[]{
                    previousEnd,
                    previousEnd + duration
            };
        }

        return new int[]{-1, -1};
    }
}
