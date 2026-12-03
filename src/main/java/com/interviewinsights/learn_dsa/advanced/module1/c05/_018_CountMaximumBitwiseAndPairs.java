package com.interviewinsights.learn_dsa.advanced.module1.c05;

/**
 * # 18. Count Pairs with Maximum Bitwise AND
 * <p>
 * Given an array of positive integers, find the total number of index pairs
 * {@code (i, j)} such that {@code i < j} and {@code nums[i] & nums[j]} is
 * maximum among all possible pairs.
 * <p>
 * ## Example
 *
 * <pre>
 * Input:  nums = [26, 26, 27]
 * Output: 3
 *
 * Explanation:
 * 26 & 26 = 26, 26 & 27 = 26, and 26 & 27 = 26.
 * All three pairs produce the maximum value, so the answer is 3.
 * </pre>
 * <p>
 * Pairs are counted by indices, so equal values at different indices form
 * different pairs.
 * <p>
 * ## Constraints
 * <p>
 * - The array contains positive integers.
 * - The array contains at least two elements.
 * - Pair indices must satisfy {@code i < j}.
 * - Return type should support up to {@code N * (N - 1) / 2} pairs.
 * - Target time complexity: {@code O(N)}.
 * - Target auxiliary space complexity: {@code O(1)}.
 * <p>
 * ## Key insights
 * <p>
 * - Process bits from most significant to least significant so that each
 *   accepted bit improves the maximum possible AND value.
 * - A bit can belong to a pair's AND only when at least two current candidates
 *   contain that bit. Remove candidates that do not contain every accepted
 *   bit.
 * - After all bits are processed, every remaining candidate has the same
 *   maximum-compatible bit pattern. Every pair among them produces the maximum
 *   AND value.
 * - If {@code K} candidates remain, the number of index pairs is
 *   {@code K * (K - 1) / 2}. A {@code long} prevents overflow in the result.
 * <p>
 * ## Complexity reasoning
 * <p>
 * Time: {@code O(32N + N)}, which simplifies to {@code O(N)} for Java
 * integers. The array is scanned for each of the 32 bits and once more to
 * count the remaining candidates.
 * <p>
 * Space: {@code O(1)} auxiliary space because candidates are filtered in the
 * input array. The input array is modified.
 */
public class _018_CountMaximumBitwiseAndPairs {

    private static long countMaximumAndPairs(int[] nums) {

        // Greedily preserve the highest bit pattern that can be shared by at
        // least two numbers.
        for (int i = 31; i >= 0; i--) {
            int count = 0;

            // Count candidates containing the current bit.
            for (int num : nums) {
                if ((num & (1 << i)) != 0) {
                    count++;
                }
            }
            if (count >= 2) {
                // Only numbers containing this accepted bit can form a pair
                // that achieves the best possible AND prefix.
                for (int j = 0; j < nums.length; j++) {
                    if ((nums[j] & (1 << i)) == 0) {
                        nums[j] = 0;
                    }
                }
            }
        }

        int count = 0;
        // Any pair among the remaining candidates produces the maximum AND.
        for (int num : nums) {
            if (num != 0) {
                count++;
            }
        }

        // Select two different indices from count candidates.
        return (long) count * (count - 1) / 2;

    }

    public static void main(String[] args) {
        int[] nums = {26, 26, 27};

        // Implement countMaximumAndPairs, then uncomment the call.
        // Expected output: 3
        System.out.println(countMaximumAndPairs(nums));
    }
}
