package com.interviewinsights.learn_dsa.advanced.module1.c05;

/**
 * # 17. Maximum Pairwise Bitwise AND
 * <p>
 * Given an array of positive integers, find the maximum value of
 * {@code nums[i] & nums[j]} such that {@code i != j}.
 * <p>
 * The two numbers must come from different indices, even if their values are
 * equal.
 * <p>
 * ## Example
 *
 * <pre>
 * Input:  nums = [27, 18, 20]
 * Output: 18
 * </pre>
 * <p>
 * The pairwise values are {@code 27 & 18 = 18}, {@code 27 & 20 = 16}, and
 * {@code 18 & 20 = 0}; therefore, the maximum is {@code 18}.
 * <p>
 * ## Constraints
 * <p>
 * - The array contains positive integers.
 * - The array contains at least two elements.
 * - The indices used for the two numbers must be different.
 * - Target time complexity: {@code O(N)}.
 * - Target auxiliary space complexity: {@code O(1)}.
 * <p>
 * ## Key insights
 * <p>
 * - A larger bit has greater value than all lower bits combined, so process
 *   bits from the most significant bit to the least significant bit.
 * - A bit can be present in the AND of two numbers only if at least two
 *   candidate numbers contain that bit.
 * - When a bit is feasible, keep it in the answer and discard numbers that do
 *   not contain it. This preserves only candidates that can realize the
 *   answer's current prefix.
 * - The input array is modified by setting discarded candidates to zero.
 * <p>
 * ## Complexity reasoning
 * <p>
 * Time: {@code O(32N)}, which simplifies to {@code O(N)} for Java integers.
 * Each of the 32 bit positions scans the current candidate array twice in the
 * worst case: once to count and once to filter.
 * <p>
 * Space: {@code O(1)} auxiliary space because the candidate filtering is done
 * in the input array. The input array is therefore not preserved.
 */
public class _017_MaximumPairwiseBitwiseAnd {

    private static int maximumPairwiseAnd(int[] nums) {
        int ans = 0;

        // Try to maximize the answer lexicographically by considering larger
        // bit values first.
        for (int i = 31; i >= 0; i--) {
            int count = 0;

            // Count candidates that contain the current bit.
            for (int num : nums) {
                if ((num & (1 << i)) != 0) {
                    count++;
                }
            }

            // At least two candidates are required to form a pair with this
            // bit set. Otherwise, this bit cannot occur in the final AND.
            if (count >= 2) {
                ans = ans | (1 << i);

                // Keep only candidates that contain every accepted bit. Any
                // discarded candidate can no longer participate in the answer.
                for (int j = 0; j < nums.length; j++) {
                    if ((nums[j] & (1 << i)) == 0) {
                        nums[j] = 0;
                    }
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums = {27, 18, 20};

        // Implement maximumPairwiseAnd, then uncomment the call.
        // Expected output: 18
        System.out.println(maximumPairwiseAnd(nums));
    }
}
