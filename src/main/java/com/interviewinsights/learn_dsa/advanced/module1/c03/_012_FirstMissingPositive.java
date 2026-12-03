package com.interviewinsights.learn_dsa.advanced.module1.c03;

/**
 * # 12. First Missing Positive
 * <p>
 * ## Problem statement
 * <p>
 * Given an unsorted integer array, find and return the smallest positive
 * integer that does not occur in the array.
 * <p>
 * The solution should handle positive, negative, and zero values, and should
 * run in linear time using constant extra space.
 * <p>
 * ## Examples
 *
 * <pre>
 * Input:  nums = [3, 4, -1, 1]
 * Output: 2
 *
 * Input:  nums = [-8, 7, 2, 5, 3]
 * Output: 1
 *
 * Input:  nums = [4, 1, 3, 2]
 * Output: 5
 *
 * Input:  nums = [-9, 2, 6, 4, -8, 1, 3]
 * Output: 5
 *
 * Input:  nums = [1, 2, 5, 6, 4, 3]
 * Output: 7
 *
 * Input:  nums = [-4, 8, 3, -1, 0]
 * Output: 1
 * </pre>
 * <p>
 * ## Constraints
 * <p>
 * - {@code 0 <= nums.length <= 10^5}
 * - {@code -10^9 <= nums[i] <= 10^9}
 * - The array may contain duplicate values.
 * <p>
 * ## Expected result
 * <p>
 * Return the smallest positive integer that is absent from the input array.
 * <p>
 * ## Key insights
 * <p>
 * - The first missing positive is always in the range {@code 1..N + 1}, where
 *   {@code N} is the array length. Values outside this range are not useful
 *   for identifying the answer.
 * - Replace non-positive values with a value outside the useful range so they
 *   cannot be mistaken for a valid positive number during marking.
 * - Use the array itself as a presence map: for a value {@code x} in
 *   {@code 1..N}, mark index {@code x - 1} as visited by making its value
 *   negative.
 * - The first positive value remaining at index {@code i} means that
 *   {@code i + 1} is missing. If every position is marked, the answer is
 *   {@code N + 1}.
 * <p>
 * ## Complexity reasoning
 * <p>
 * Time: {@code O(N)}. The algorithm makes three linear passes over the array:
 * sanitizing values, marking present positives, and finding the first
 * unmarked position. Therefore, the total time is {@code O(N)}.
 * <p>
 * Auxiliary space: {@code O(1)}, excluding the input array, because presence
 * information is stored by modifying the input array in place.
 */
public class _012_FirstMissingPositive {

    private static int firstMissingPositive(int[] nums) {
        int n = nums.length;

        // Non-positive values cannot be the answer. Replace them with a value
        // outside 1..n so they do not affect the in-place presence marking.
        for (int i = 0; i < n; i++) {
            if (nums[i] <= 0) {
                nums[i] = n + 2;
            }
        }

        // For every value x in 1..n, use index x - 1 as its presence marker.
        // A negative value means that the corresponding positive integer was
        // found. The check prevents out-of-range values from being marked.
        for (int i = 0; i < n; i++) {
            int idx = Math.abs(nums[i]) - 1;
            if (idx >= 0 && idx < nums.length) {
                if (nums[idx] > 0) {
                    nums[idx] = -1 * nums[idx];
                }
            }
        }

        // The first unmarked index represents the smallest missing positive.
        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                return i + 1;
            }
        }

        // Every value from 1..n is present.
        return n + 1;

    }

    public static void main(String[] args) {
        int[][] testCases = {
                {3, 4, -1, 1},
                {-8, 7, 2, 5, 3},
                {4, 1, 3, 2},
                {-9, 2, 6, 4, -8, 1, 3},
                {1, 2, 5, 6, 4, 3},
                {-4, 8, 3, -1, 0}
        };

        // Expected output: 2, 1, 5, 5, 7, 1
        for (int[] testCase : testCases) {
            System.out.println(firstMissingPositive(testCase));
        }
    }
}
