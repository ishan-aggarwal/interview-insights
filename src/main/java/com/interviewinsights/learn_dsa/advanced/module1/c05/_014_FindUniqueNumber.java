package com.interviewinsights.learn_dsa.advanced.module1.c05;

/**
 * # 14. Find the Unique Number
 * <p>
 * Given an integer array in which every number appears exactly twice except
 * for one number that appears once, find and return the unique number.
 * <p>
 * ## Example
 *
 * <pre>
 * Input:  nums = [4, 5, 5, 1, 6, 4, 6]
 * Output: 1
 * </pre>
 * <p>
 * ## Constraints
 * <p>
 * - Exactly one number appears once.
 * - Every other number appears exactly twice.
 * - The array may be unsorted.
 * <p>
 * ## Key insights
 * <p>
 * - XOR is associative and commutative, so the order of the values does not
 *   matter.
 * - A number XORed with itself is zero, and a number XORed with zero is itself.
 *   Therefore, every paired value cancels and only the unique value remains.
 * - The XOR solution also works for negative integers because it operates on
 *   the complete bit representation of an {@code int}.
 * - The second method demonstrates the same idea by counting set bits at each
 *   position. It processes all 32 bits of a Java {@code int}.
 * <p>
 * ## Complexity reasoning
 * <p>
 * The XOR solution takes {@code O(N)} time because it visits each element once
 * and performs constant-time work for each element. It uses {@code O(1)}
 * auxiliary space because it stores only the running XOR value.
 * <p>
 * The bit-counting solution takes {@code O(32N)} time, which simplifies to
 * {@code O(N)} for Java integers, and {@code O(1)} auxiliary space.
 *
 * @see <a href="https://en.wikipedia.org/wiki/Bitwise_operation#XOR">XOR</a>
 */
public class _014_FindUniqueNumber {

    private static int findUniqueNumber(int[] nums) {
        int result = 0;
        for (int num : nums) {
            // Duplicate values cancel: x ^ x = 0, while 0 ^ unique = unique.
            result ^= num;
        }
        return result;
    }

    private static int findUniqueNumber2(int[] nums) {
        int ans = 0;
        // A Java int has 32 bits, including the sign bit at position 31.
        for (int i = 0; i < 32; i++) {
            int count = 0;
            for (int num : nums) {
                // Count how many numbers contain a 1 at this bit position.
                if ((num & (1 << i)) != 0) {
                    count++;
                }
            }
            if (count % 2 == 1) {
                // An odd count means the unique number has this bit set.
                ans = ans | (1 << i);
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums = {4, 5, 5, 1, 6, 4, 6};

        // Implement findUniqueNumber, then uncomment the call.
        // Expected output: 1
        System.out.println(findUniqueNumber(nums));
        System.out.println(findUniqueNumber2(nums));
    }
}
