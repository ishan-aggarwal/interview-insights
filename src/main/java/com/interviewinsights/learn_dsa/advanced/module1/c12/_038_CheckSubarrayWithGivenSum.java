package com.interviewinsights.learn_dsa.advanced.module1.c12;

import java.util.HashSet;
import java.util.Set;

/**
 * # 38. Check Subarray with Given Sum
 * <p>
 * Given an integer array and an integer {@code K}, check whether a non-empty
 * contiguous subarray has sum {@code K}.
 * <p>
 * Time: {@code O(N)} average, with one pass to build prefix sums and one pass
 * through the hash set.
 * <p>
 * Space: {@code O(N)} for the prefix-sum array and visited sums.
 */
public class _038_CheckSubarrayWithGivenSum {

    private static boolean hasSubarrayWithSum(int[] values, int k) {
        int n = values.length;
        int[] pSum = new int[n];
        pSum[0] = values[0];
        for (int i = 1; i < n; i++) {
            pSum[i] = values[i] + pSum[i - 1];
        }

        Set<Integer> visited = new HashSet<>();
        visited.add(0);
        for (int sum : pSum) {
            int need = sum - k;
            if (visited.contains(need)) {
                return true;
            }
            visited.add(sum);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] values = {2, 3, 9, -4, 1, 5, 6, 2, 5};
        int k = 11;

        // Implement hasSubarrayWithSum, then uncomment the call.
        // Expected output: true
        System.out.println(hasSubarrayWithSum(values, k));
    }
}
