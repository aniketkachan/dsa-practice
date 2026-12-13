package com.capitalone;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/*
    Given an integer array nums and an integer k, return the k most frequently occurring elements.
    You may return the answer in any order.
    e.g.
    Input: nums = [1,1,1,2,2,3], k = 2
    Output: [1,2]

    Constraints
- 1 ≤ nums.length ≤ 100,000
- -10,000 ≤ nums[i] ≤ 10,000
- k is between 1 and the number of unique elements.
- The answer is guaranteed to be unique.
- The algorithm should be better than O(n log n) time.

Where n is the total number of elements and m is the number of unique elements:
Operation	Complexity
Frequency counting	O(n) expected
Heap insertion and removal	O(m log(k + 1))
Convert heap to array	O(k)
Overall time	O(n + m log(k + 1)) expected
Auxiliary space	O(m + k)

    HashMap and PriorityQueue (Min Heap).
 */
public class TopKFrequentElements {

    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> frequencies = new HashMap<>();

        // Step 1: Count frequencies
        for (int num : nums) {
            frequencies.merge(num, 1, Integer::sum);
        }

        // Step 2: Create a Min Heap based on frequency
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(
                (a, b) -> Integer.compare(
                        frequencies.get(a),
                        frequencies.get(b)
                )
        );

        // Step 3: Maintain the top K elements
        for (int key : frequencies.keySet()) {

            minHeap.offer(key);

            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        // Step 4: Convert to primitive int array
        return minHeap.stream()
                .mapToInt(Integer::intValue)
                .toArray();
    }
}
