package com.ARQ.practice;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class MergeKSortedListTest {

    private final MergeKSortedList solver = new MergeKSortedList();

    @Test
    void mergesMultipleSortedLists() {
        ListNode result = solver.mergeKLists(new ListNode[]{
                list(1, 4, 5),
                list(1, 3, 4),
                list(2, 6)
        });

        assertArrayEquals(
                new int[]{1, 1, 2, 3, 4, 4, 5, 6},
                toArray(result)
        );
    }

    @Test
    void returnsNullForEmptyArray() {
        assertNull(solver.mergeKLists(new ListNode[]{}));
    }

    @Test
    void returnsNullWhenAllListsAreEmpty() {
        assertNull(solver.mergeKLists(
                new ListNode[]{null, null}
        ));
    }

    @Test
    void ignoresEmptyListsAmongNonEmptyLists() {
        ListNode result = solver.mergeKLists(new ListNode[]{
                null,
                list(1, 3),
                null,
                list(2, 4)
        });

        assertArrayEquals(
                new int[]{1, 2, 3, 4},
                toArray(result)
        );
    }

    @Test
    void handlesSingleList() {
        ListNode result = solver.mergeKLists(new ListNode[]{
                list(1, 2, 3)
        });

        assertArrayEquals(
                new int[]{1, 2, 3},
                toArray(result)
        );
    }

    @Test
    void handlesNegativeAndDuplicateValues() {
        ListNode result = solver.mergeKLists(new ListNode[]{
                list(-3, -1, 2),
                list(-2, -1, 2)
        });

        assertArrayEquals(
                new int[]{-3, -2, -1, -1, 2, 2},
                toArray(result)
        );
    }

    @Test
    void handlesListsOfDifferentLengths() {
        ListNode result = solver.mergeKLists(new ListNode[]{
                list(5),
                list(1, 2, 3, 4, 6)
        });

        assertArrayEquals(
                new int[]{1, 2, 3, 4, 5, 6},
                toArray(result)
        );
    }

    @Test
    void handlesExtremeIntegerValues() {
        ListNode result = solver.mergeKLists(new ListNode[]{
                list(Integer.MIN_VALUE),
                list(0),
                list(Integer.MAX_VALUE)
        });

        assertArrayEquals(
                new int[]{Integer.MIN_VALUE, 0, Integer.MAX_VALUE},
                toArray(result)
        );
    }

    private ListNode list(int... values) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        for (int value : values) {
            tail.next = new ListNode(value);
            tail = tail.next;
        }

        return dummy.next;
    }

    private int[] toArray(ListNode node) {
        List<Integer> values = new ArrayList<>();

        while (node != null) {
            values.add(node.val);
            node = node.next;
        }

        return values.stream()
                .mapToInt(Integer::intValue)
                .toArray();
    }

}
