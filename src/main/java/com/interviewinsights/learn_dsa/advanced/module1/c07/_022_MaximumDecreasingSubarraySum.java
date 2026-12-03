package com.interviewinsights.learn_dsa.advanced.module1.c07;

/**
 * # 22. Maximum Sum of a Decreasing Subarray
 * <p>
 * Given an array of non-negative integers representing ingredient weights,
 * find the maximum possible sum of a contiguous subarray whose adjacent
 * values are in strictly decreasing order.
 * <p>
 * A single element is considered a valid decreasing subarray.
 * <p>
 * ## Examples
 *
 * <pre>
 * Input:  weights = [3, 2, 1]
 * Output: 6
 *
 * Input:  weights = [3, 3, 5, 0, 1]
 * Output: 5
 * </pre>
 * <p>
 * ## Constraints
 * <p>
 * - {@code 1 <= weights.length <= 10^5}.
 * - {@code 0 <= weights[i] <= 10^5}.
 * - The sum of all elements is at most {@code 10^9}.
 * <p>
 * ## Key insights
 * <p>
 * - A valid subarray must satisfy {@code weights[i - 1] > weights[i]} for
 *   every adjacent pair. Equality breaks the strictly decreasing condition.
 * - If the order breaks, the current decreasing run cannot continue, so start
 *   a new run at the current element.
 * - Since all weights are non-negative, keeping only the current run sum is
 *   sufficient; there is no benefit in carrying an earlier broken run.
 * - Track the largest run sum seen while scanning the array once.
 * <p>
 * ## Complexity reasoning
 * <p>
 * Time: {@code O(N)} because each element is inspected once.
 * <p>
 * Space: {@code O(1)} auxiliary space because only the current sum and the
 * best sum are stored.
 */
public class _022_MaximumDecreasingSubarraySum {

    private static int maximumDecreasingSubarraySum(int[] weights) {

        // The first element is a valid one-element decreasing subarray.
        int current = weights[0];
        int ans = weights[0];
        for (int i = 1; i < weights.length; i++) {
            // Equality or an increase breaks the strictly decreasing run.
            if (weights[i - 1] <= weights[i]) {
                current = 0;
            }

            // Add the current value to the active decreasing run.
            current += weights[i];

            // Preserve the maximum sum found so far.
            ans = Math.max(ans, current);
        }
        return ans;

    }

    public static void main(String[] args) {
        int[] firstExample = {3, 2, 1};
        int[] secondExample = {3, 3, 5, 0, 1};

        // Implement maximumDecreasingSubarraySum, then uncomment the calls.
        // Expected output: 6
        System.out.println(maximumDecreasingSubarraySum(firstExample));
        // Expected output: 5
        System.out.println(maximumDecreasingSubarraySum(secondExample));
    }
}
