package com.capco;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MeetingRoomsIITest {

    MeetingRoomsII solution;

    @BeforeEach
    public void setup(){
        solution = new MeetingRoomsII();
    }
    @Test
    public void shouldWorkWithMultipleOverlappingMeetings (){


        assertEquals(
                2,
                solution.minMeetingRooms(new int[][]{{0,30}, {5,10},{15,20}})
        );
    }

    @Test
    public void shouldWorkWithMultipleDistinctMeetings (){
        //MeetingRoomsII solution = new MeetingRoomsII();

        assertEquals(
                1,
                solution.minMeetingRooms(new int[][]{{7,10}, {2,4}})
        );
    }

    @Test
    public void shouldWorkWithAllOverlappingMeetings (){
        MeetingRoomsII solution = new MeetingRoomsII();

        assertEquals(
                3,
                    solution.minMeetingRooms(new int[][]{{1,5}, {2,6},{3,7}})
        );
    }

    @Test
    void shouldReuseAvailableMeetingRoom() {

        int[][] intervals = {
                {0, 30}, {5, 10}, {15, 20}
        };

        assertEquals(2, solution.minMeetingRooms(intervals));
    }

    @Test
    void shouldHandleNonOverlappingMeetings() {

        int[][] intervals = {
                {7, 10}, {2, 4}
        };

        assertEquals(1, solution.minMeetingRooms(intervals));
    }

    @Test
    void shouldReuseRoomWhenMeetingsTouch() {

        int[][] intervals = {
                {1, 5}, {5, 10}
        };

        assertEquals(1, solution.minMeetingRooms(intervals));
    }

    @Test
    void shouldAllocateThreeRoomsForOverlappingMeetings() {

        int[][] intervals = {
                {1, 5}, {2, 6}, {3, 7}
        };

        assertEquals(3, solution.minMeetingRooms(intervals));
    }

    @Test
    void shouldHandleEmptyInput() {

        assertEquals(0, solution.minMeetingRooms(new int[][]{}));
    }
}
