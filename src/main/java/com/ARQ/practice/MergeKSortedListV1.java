package com.ARQ.practice;

import java.util.PriorityQueue;

public class MergeKSortedListV1 {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> queue = new PriorityQueue<>(
                (a, b)  -> Integer.compare(a.val, b.val)
        );

        for (ListNode head : lists){
            queue.offer(head);
        }

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        while (!queue.isEmpty()){

            ListNode smallestNode = queue.poll();

            if (smallestNode.next != null){
                queue.offer(smallestNode.next);
            }

            tail.next = smallestNode;
            tail = smallestNode;
        }
        return dummy.next;
    }
}

