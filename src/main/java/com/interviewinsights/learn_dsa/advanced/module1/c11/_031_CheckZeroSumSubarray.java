package com.interviewinsights.learn_dsa.advanced.module1.c11;

import java.util.HashMap;
import java.util.Map;

/**
 * # 31. Check for a Zero-Sum Subarray
 * <p>
 * Given an integer array, determine whether there exists a non-empty
 * contiguous subarray whose elements add up to zero.
 * <p>
 * ## Example
 *
 * <pre>
 * Input:  values = [2, 2, 1, -3, 4, 3, 1, -2, -3, 2]
 * Output: true
 *
 * Explanation: The subarray [2, 1, -3] has sum zero.
 * </pre>
 * <p>
 * ## Constraints
 * <p>
 * - {@code 1 <= values.length <= 10^5}.
 * - The array may contain positive, negative, and zero values.
 * - The subarray must be non-empty and contiguous.
 * <p>
 * ## Review notes
 * <p>
 * The current solution is correct for sums that fit within a Java
 * {@code int}. If the input values can produce a prefix sum outside the int
 * range, {@code current} should use {@code long} to avoid integer overflow.
 * The map can also be modeled as a {@code HashSet<Integer>}, since only key
 * existence is needed, but the current {@code HashMap} logic is correct.
 * <p>
 * ## Key insights
 * <p>
 * - Let {@code prefix[i]} be the sum from the start of the array through index
 * {@code i}. If two prefix sums are equal, the elements between those
 * positions form a non-empty subarray with sum zero.
 * - Store prefix sum zero before scanning so a zero-sum subarray beginning at
 * index zero is detected.
 * - A repeated prefix sum can be detected immediately, so the scan can return
 * early.
 * <p>
 * ## Complexity reasoning
 * <p>
 * Time: {@code O(N)} average because each value is processed once and hash-map
 * operations take constant time on average.
 * <p>
 * Space: {@code O(N)} in the worst case because all prefix sums may be
 * distinct and stored in the map.
 */
public class _031_CheckZeroSumSubarray {

    // Observation1: If the sum repeats in PrefixSum - it means subarray sum is 0
    // Observation2: If the PrefixSum is zero, that means we have a subarray.

    private static boolean hasZeroSumSubarray(int[] values) {

        Map<Integer, Boolean> map = new HashMap<>();
        int current = 0;

        // Prefix sum zero represents the position before the first element.
        map.put(current, true);

        for (int num : values) {
            // Extend the prefix sum through the current element.
            current += num;

            // A repeated prefix sum means the intervening subarray sums to 0.
            if (map.containsKey(current)) {
                return true;
            }

            // Remember this prefix sum for future comparisons
            map.put(current, true);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] values = {2, 2, 1, -3, 4, 3, 1, -2, -3, 2};

        // Expected output: true
        System.out.println(hasZeroSumSubarray(values));
    }
}
