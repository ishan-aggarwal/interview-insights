package com.interviewinsights.learn_dsa.advanced.module1.c05;

import java.util.Arrays;

/**
 * # 16. Find Two Unique Numbers
 * <p>
 * Given an integer array of size {@code N}, every element appears exactly
 * twice except for two elements that appear once. Find and return those two
 * unique elements.
 * <p>
 * ## Example
 *
 * <pre>
 * Input:  nums = [4, 5, 4, 1, 6, 6, 5, 2]
 * Output: [1, 2]
 * </pre>
 * <p>
 * The order of the two returned elements does not matter.
 * <p>
 * ## Constraints
 * <p>
 * - Exactly two elements appear once.
 * - Every other element appears exactly twice.
 * - The array may be unsorted.
 * - Target time complexity: {@code O(N)}.
 * - Target auxiliary space complexity: {@code O(1)}.
 * <p>
 * ## Key insights
 * <p>
 * - XORing the complete array cancels every paired value and leaves the XOR
 *   of the two unique values.
 * - Because the unique values are different, their XOR has at least one set
 *   bit. That bit is different between the two values.
 * - Partition the numbers by that differing bit. Each pair remains in the
 *   same group and cancels, while the two unique values go into separate
 *   groups.
 * - XORing each group independently produces the two unique values.
 * <p>
 * ## Complexity reasoning
 * <p>
 * Time: {@code O(N + 32 + N)} = {@code O(N)}. The array is scanned twice and
 * the 32-bit integer representation is scanned once.
 * <p>
 * Space: {@code O(1)} auxiliary space. Only a fixed number of integer
 * variables are used; the returned two-element array is output space.
 */
public class _016_FindTwoUniqueNumbers {

    private static int[] findTwoUniqueNumbers(int[] nums) {
        int xor = 0;

        // Paired values cancel because x ^ x = 0, leaving unique1 ^ unique2.
        for (int num : nums) {
            xor ^= num;
        }

        int setBit = -1;
        // Find a bit where the two unique values differ.
        for (int i = 0; i < 32; i++) {
            if ((xor & (1 << i)) != 0) {
                setBit = i;
                break;
            }
        }

        int num1 = 0;
        int num2 = 0;

        // The differing bit separates the two unique values into two groups.
        // Paired values stay in the same group and cancel independently.
        for (int num : nums) {
            if ((num & (1 << setBit)) != 0) {
                num1 ^= num;
            } else {
                num2 ^= num;
            }
        }

        // The order of the two unique values is not significant.
        return new int[]{num1, num2};
    }

    public static void main(String[] args) {
        int[] nums = {4, 5, 4, 1, 6, 6, 5, 2};

        // Expected output: [1, 2] in either order.
        System.out.println(Arrays.toString(findTwoUniqueNumbers(nums)));
    }
}
