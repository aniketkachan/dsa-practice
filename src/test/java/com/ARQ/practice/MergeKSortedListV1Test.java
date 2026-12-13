package com.ARQ.practice;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class MergeKSortedListV1Test {

    private final MergeKSortedListV1 solver = new MergeKSortedListV1();

    @Test
    void mergesMultipleSortedLists() {
        ListNode result = solver.mergeKLists(
                new ListNode[]{
                        list(1, 4, 5),
                        list(1, 3, 4),
                        list(2, 6),
                }
        );

        Assertions.assertArrayEquals(
                new int[]{1,1,2,3,4,4,5,6},
                toArray(result)

        );

    }

    ListNode list (int... values){
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int val : values){
            tail.next = new ListNode(val);
            tail = tail.next;
        }
        return dummy.next;
    }

    int[] toArray (ListNode result){
        List<Integer> values = new ArrayList<>();

        while (result != null){

            values.add(result.val);
            result = result.next;
        }

        return  values.stream().mapToInt(Integer::intValue).toArray();
    }




}
