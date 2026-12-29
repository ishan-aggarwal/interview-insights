package com.interviewinsights.learn_dsa.advanced.module1.c12;

import java.util.HashMap;
import java.util.Map;

/**
 * # 37. Count Pairs with Given Sum
 * <p>
 * Given an integer array and an integer {@code K}, count the pairs of indices
 * {@code (i, j)} where {@code i < j} and {@code values[i] + values[j] == K}.
 * <p>
 * ## Complexity
 * <p>
 * Time: {@code O(N)} average, because each value performs constant-time
 * average hash-map operations.
 * <p>
 * Space: {@code O(N)} in the worst case when all values are distinct.
 */
public class _037_CountPairsWithGivenSum {

    private static int countPairsWithSum(int[] values, int k) {
        Map<Integer, Integer> fMap = new HashMap<>();
        int pairs = 0;
        for (int ele : values) {
            int need = k - ele;
            if (fMap.containsKey(need)) {
                pairs += fMap.get(need);
            }

            if (!fMap.containsKey(ele)) {
                fMap.put(ele, 1);
            } else {
                fMap.put(ele, fMap.get(ele) + 1);
            }
        }
        return pairs;
    }

    public static void main(String[] args) {
        int[] values = {3, 5, 1, 2, 1, 2};
        int k = 3;

        // Implement countPairsWithSum, then uncomment the call.
        // Expected output: 4
        System.out.println(countPairsWithSum(values, k));
    }
}
