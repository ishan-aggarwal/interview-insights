package com.interviewinsights.learn_dsa.advanced.module1.c12;

import java.util.HashSet;
import java.util.Set;

/**
 * # 36. Check Pair with Given Sum
 * <p>
 * Given an integer array and an integer {@code K}, determine whether there
 * exists a pair of different indices {@code (i, j)} such that
 * {@code values[i] + values[j] == K}.
 * <p>
 * The same value may be used twice only when it occurs at two different
 * indices.
 * <p>
 * ## Example
 *
 * <pre>
 * Input:  values = [8, 9, 1, -2, 4, 5, 11, -6, 4]
 *         K = 6
 * Output: true
 * Explanation: values[2] + values[4] = 1 + 5 = 6.
 *
 * Input:  values = [3, 5, 1, 2, 1, 2], K = 10
 * Output: false
 *
 * Input:  values = [3, 5, 1, 2, 1, 2], K = 7
 * Output: true
 * Explanation: values[1] + values[3] = 5 + 2 = 7.
 * </pre>
 * <p>
 * ## Key insight
 * <p>
 * For each value, look for its complement {@code K - value} among values
 * already visited. Add the current value only after checking its complement,
 * which guarantees that the two values come from different indices.
 * <p>
 * ## Complexity reasoning
 * <p>
 * Time: {@code O(N)} average because each value performs constant-time average
 * hash-set operations.
 * <p>
 * Space: {@code O(N)} in the worst case for the visited values.
 */
public class _036_CheckPairWithGivenSum {

    private static boolean hasPairWithSum(int[] values, int k) {
        Set<Integer> visited = new HashSet<>();
        for (int ele : values) {
            int find = k - ele;
            if (visited.contains(find)) {
                return true;
            }
            visited.add(ele);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] values = {3, 5, 1, 2, 1, 2};

        System.out.println(hasPairWithSum(values, 10)); // Expected output: false
        System.out.println(hasPairWithSum(values, 7));  // Expected output: true
    }
}
