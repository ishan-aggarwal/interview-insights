package com.interviewinsights.learn_dsa.advanced.module1.c11;

import java.util.HashMap;
import java.util.Map;

/**
 * # 33. Longest Zero-Sum Subarray
 * <p>
 * Given an integer array, return the length of the longest non-empty
 * contiguous subarray whose sum is zero.
 * <p>
 * ## Key insights
 * <p>
 * - If the same prefix sum occurs at indices {@code i} and {@code j}, the
 *   subarray between them has sum zero and length {@code j - i}.
 * - Store only the first index for each prefix sum. An earlier index always
 *   produces the longest subarray when the sum appears again.
 * - Store prefix sum zero at index {@code -1} so zero-sum subarrays beginning
 *   at index zero are measured correctly.
 * - A missing prefix sum is recorded, while a repeated sum updates the maximum
 *   length without replacing its first index.
 * <p>
 * ## Complexity reasoning
 * <p>
 * Time: {@code O(N)} average because the array is scanned once and hash-map
 * operations take constant time on average.
 * <p>
 * Space: {@code O(N)} in the worst case when all prefix sums are distinct.
 */
public class _033_LongestZeroSumSubarray {

    private static int longestZeroSumSubarray(int[] values) {
        Map<Long, Integer> firstIndexMap = new HashMap<>();

        // Prefix sum zero exists before index 0.
        firstIndexMap.put(0L, -1);

        long prefixSum = 0;
        int longest = 0;
        for (int index = 0; index < values.length; index++) {
            // Compute the prefix sum through the current index.
            prefixSum += values[index];
            Integer previousIndex = firstIndexMap.get(prefixSum);

            if (previousIndex != null) {
                // The repeated sum bounds a zero-sum subarray. Keep the first
                // occurrence to maximize the possible length.
                longest = Math.max(longest, index - previousIndex);
            } else {
                // Record only the first occurrence of this prefix sum.
                firstIndexMap.put(prefixSum, index);
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        int[] values = {1, -1, 2, -2, 3};

        // Expected output: 4
        System.out.println(longestZeroSumSubarray(values));
    }
}
