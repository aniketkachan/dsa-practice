package com.ARQ.practice;

import java.util.PriorityQueue;

/*
    You’re given k linked lists, each sorted in ascending order. Merge them into one sorted linked list.

    Explanation -
    I maintain a min-heap containing one candidate node from each list.
    I repeatedly remove the smallest candidate, append it to the result and add its successor.
    This works because each input list is already sorted.

    The time complexity is O(N log k), because each node passes through a heap containing at most k candidates. Auxiliary space is O(k)
 */
public class MergeKSortedList {
    public ListNode mergeKLists(ListNode[] lists){
        PriorityQueue<ListNode> minHeap =
                new PriorityQueue<>(
                        (a, b) -> Integer.compare(a.val, b.val)
                );

        for (ListNode head : lists) {
            if (head != null) {
                minHeap.offer(head);
            }
        }
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        while (!minHeap.isEmpty()) {
            ListNode smallest = minHeap.poll();

            // Make the next node from this list available.
            if (smallest.next != null) {
                minHeap.offer(smallest.next);
            }

            // Append the smallest node to the result.
            tail.next = smallest;
            tail = smallest;
        }
        return dummy.next;
    }
}

class ListNode {
    int val;
    ListNode next;
    ListNode(int val) {
        this.val = val;
    }
}