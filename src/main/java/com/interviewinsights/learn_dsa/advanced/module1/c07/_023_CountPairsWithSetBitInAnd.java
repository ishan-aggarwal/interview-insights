package com.interviewinsights.learn_dsa.advanced.module1.c07;

import java.util.Arrays;

/**
 * # 23. Count Pairs with a Set Bit in Their AND
 * <p>
 * Given an integer array {@code A} and an array of bit positions {@code B},
 * answer each query by counting how many index pairs {@code (i, j)} with
 * {@code i < j} have the {@code B[k]}-th bit set in
 * {@code A[i] & A[j]}.
 * <p>
 * For a bit to be set in the AND of two numbers, that bit must be set in both
 * numbers.
 * <p>
 * ## Examples
 *
 * <pre>
 * Input:  A = [1, 2, 3], B = [0, 1, 2]
 * Output: [1, 1, 0]
 *
 * Input:  A = [2, 5, 6, 7], B = [1, 2]
 * Output: [3, 3]
 * </pre>
 * <p>
 * ## Constraints
 * <p>
 * - {@code 1 <= A.length <= 10^5}.
 * - {@code 1 <= A[i] <= 10^9}.
 * - {@code 1 <= B.length <= 50}.
 * - {@code 0 <= B[i] <= 31}.
 * - The answer for every query fits in 32 bits.
 * <p>
 * ## Key insights
 * <p>
 * - A bit is set in {@code values[i] & values[j]} exactly when that bit is set
 *   in both values.
 * - If {@code K} values contain a queried bit, every choice of two of those
 *   values forms a valid pair. The number of pairs is
 *   {@code K * (K - 1) / 2}.
 * - Each query can be answered independently by counting values that contain
 *   its bit.
 * <p>
 * ## Complexity reasoning
 * <p>
 * Time: {@code O(NQ)}, where {@code N} is the number of values and {@code Q}
 * is the number of bit queries. Each query scans the values once.
 * <p>
 * Space: {@code O(Q)} for the returned answer array and {@code O(1)}
 * auxiliary space excluding the output.
 */
public class _023_CountPairsWithSetBitInAnd {

    private static int[] countPairsWithSetBitInAnd(int[] values, int[] bitQueries) {
        int[] ans = new int[bitQueries.length];
        int idx = 0;
        for (int bit : bitQueries) {

            int countOnes = 0;
            // Count values where the queried bit is set.
            for (int num : values) {
                if ((num & (1 << bit)) != 0) {
                    countOnes++;
                }
            }

            // Any two such values have this bit set in their AND. Cast before
            // multiplication so the intermediate value cannot overflow int.
            long result = (long) countOnes * (countOnes - 1) / 2;
            ans[idx++] = (int) result;
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] firstValues = {1, 2, 3};
        int[] firstQueries = {0, 1, 2};
        int[] secondValues = {2, 5, 6, 7};
        int[] secondQueries = {1, 2};

        // Implement countPairsWithSetBitInAnd, then uncomment the calls.
        // Expected output: [1, 1, 0]
        System.out.println(Arrays.toString(
                countPairsWithSetBitInAnd(firstValues, firstQueries)));
        // Expected output: [3, 3]
        System.out.println(Arrays.toString(
                countPairsWithSetBitInAnd(secondValues, secondQueries)));
    }
}
