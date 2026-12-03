package com.interviewinsights.learn_dsa.advanced.module1.c05;

/**
 * # 15. Find the Unique Number Among Triplicates
 * <p>
 * Given an integer array of size {@code N}, every element appears exactly
 * three times except for one element that appears once. Find and return that
 * unique element.
 * <p>
 * ## Example
 *
 * <pre>
 * Input:  nums = [4, 5, 5, 4, 11, 6, 6, 4, 5, 6]
 * Output: 11
 * </pre>
 * <p>
 * ## Constraints
 * <p>
 * - {@code 1 <= N <= 10^6}
 * - Exactly one element appears once.
 * - Every other element appears exactly three times.
 * - The array may be unsorted.
 * <p>
 * ## Key insights
 * <p>
 * - Count set bits independently at each of the 32 bit positions of a Java
 *   {@code int}.
 * - Repeated values contribute their bits three times, so those bit counts are
 *   divisible by three.
 * - A bit count not divisible by three belongs to the unique value.
 * - Processing all 32 bits also handles negative integers and the sign bit.
 * <p>
 * ## Complexity reasoning
 * <p>
 * Time: {@code O(32N)}, which is {@code O(N)} because Java integers always
 * contain 32 bits. Space: {@code O(1)} auxiliary space because only counters
 * and the answer are maintained.
 */
public class _015_FindUniqueNumberAmongTriplicates {

    private static int findUniqueNumber(int[] nums) {
        int ans = 0;

        // Examine every bit position, including the sign bit at position 31.
        for (int i = 0; i < 32; i++) {
            int count = 0;

            // Count values that contain a 1 at the current bit position.
            for (int num : nums) {
                if ((num & (1 << i)) != 0) {
                    count++;
                }
            }

            // Triplicated values contribute multiples of three. A remainder
            // means this bit belongs to the unique value.
            if (count % 3 != 0) {
                ans = ans | (1 << i);
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums = {4, 5, 5, 4, 11, 6, 6, 4, 5, 6};

        // Implement findUniqueNumber, then uncomment the call.
        // Expected output: 11
        System.out.println(findUniqueNumber(nums));
    }
}
