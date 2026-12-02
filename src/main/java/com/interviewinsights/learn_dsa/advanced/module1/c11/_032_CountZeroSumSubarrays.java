package com.interviewinsights.learn_dsa.advanced.module1.c11;

import java.util.HashMap;
import java.util.Map;

/**
 * # 32. Count All Zero-Sum Subarrays
 * <p>
 * Given an integer array, return the number of non-empty contiguous subarrays
 * whose sum is zero.
 * <p>
 * If the same prefix sum has appeared {@code K} times, the current prefix sum
 * forms {@code K} new zero-sum subarrays.
 * <p>
 * ## Key insights
 * <p>
 * - A subarray sum is zero when two prefix sums at different positions are
 *   equal.
 * - The initial prefix sum {@code 0} represents the position before the first
 *   element and allows subarrays beginning at index zero to be counted.
 * - If the current prefix sum has appeared {@code K} times, each previous
 *   occurrence defines one zero-sum subarray ending at the current index.
 * - Store frequencies rather than only presence because repeated prefix sums
 *   contribute multiple subarrays.
 * <p>
 * ## Complexity reasoning
 * <p>
 * Time: {@code O(N)} average because each element performs constant-time
 * average hash-map operations.
 * <p>
 * Space: {@code O(N)} in the worst case when all prefix sums are distinct.
 */
public class _032_CountZeroSumSubarrays {

    private static long countZeroSumSubarrays(int[] values) {
        Map<Long, Integer> prefixFrequency = new HashMap<>();

        // Prefix sum zero occurs before the array starts.
        prefixFrequency.put(0L, 1);

        long prefixSum = 0;
        long result = 0;
        for (int value : values) {
            // Extend the prefix sum through the current element.
            prefixSum += value;

            // Every previous occurrence of this sum creates a zero-sum
            // subarray ending at the current index.
            int previousCount = prefixFrequency.getOrDefault(prefixSum, 0);
            result += previousCount;

            // Record this prefix sum for future subarrays.
            prefixFrequency.put(prefixSum, previousCount + 1);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] values = {1, -1, 2, -2};

        // Expected output: 3
        System.out.println(countZeroSumSubarrays(values));
    }
}
