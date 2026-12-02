package com.interviewinsights.learn_dsa.advanced.module1.c11;

import java.util.HashMap;
import java.util.Map;

/**
 * # 35. Longest Subarray with Sum K
 * <p>
 * Given an integer array and an integer {@code K}, return the length of the
 * longest non-empty contiguous subarray whose sum is exactly {@code K}.
 * <p>
 * Unlike the zero-sum version, the target sum is a supplied value and may be
 * positive, negative, or zero.
 * <p>
 * ## Example
 *
 * <pre>
 * Input:  values = [1, -1, 5, -2, 3], K = 3
 * Output: 4
 *
 * Explanation: The longest matching subarray is [1, -1, 5, -2].
 * </pre>
 * <p>
 * ## Constraints
 * <p>
 * - The array may contain positive, negative, and zero values.
 * - The subarray must be non-empty and contiguous.
 * - If no subarray has sum {@code K}, return {@code 0}.
 * <p>
 * ## Key insights
 * <p>
 * - If the current prefix sum is {@code current} and an earlier prefix sum is
 *   {@code current - K}, the elements between them sum to {@code K}.
 * - Store the earliest index for every prefix sum. An earlier index always
 *   creates the longest possible subarray when the sum is seen again.
 * - Initialize prefix sum zero at index {@code -1} to handle subarrays that
 *   begin at index zero.
 * - Check for {@code current - K} and preserve the current prefix sum
 *   independently; the insertion must not depend on whether a matching sum
 *   was found.
 * <p>
 * ## Complexity reasoning
 * <p>
 * Time: {@code O(N)} average because each element performs constant-time
 * average hash-map operations.
 * <p>
 * Space: {@code O(N)} in the worst case when all prefix sums are distinct.
 * <p>
 * The current implementation uses {@code int} prefix sums. Use {@code long}
 * if cumulative sums may exceed the {@code int} range.
 */
public class _035_LongestSubarrayWithSumK {

    private static int longestSubarrayWithSumK(int[] values, int k) {

        Map<Integer, Integer> prefixSumMap = new HashMap<>();
        int curr = 0;
        prefixSumMap.put(0, -1);

        int ans = 0;

        for (int i = 0; i < values.length; i++) {
            // Compute the prefix sum through the current index.
            curr += values[i];
            int diff = curr - k;

            // A prior prefix sum of curr - k defines a subarray summing to k.
            if (prefixSumMap.containsKey(diff)) {
                ans = Math.max(ans, i - prefixSumMap.get(diff));
            }

            // Keep the earliest index so future matches produce the longest
            // possible subarray.
            prefixSumMap.putIfAbsent(curr, i);
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] values = {1, -1, 5, -2, 3};
        int k = 3;

        // Implement longestSubarrayWithSumK, then uncomment the call.
        // Expected output: 4
        System.out.println(longestSubarrayWithSumK(values, k));
    }
}
