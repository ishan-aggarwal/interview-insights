package com.interviewinsights.learn_dsa.advanced.module1.c11;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * # 28. Frequency of Query Elements
 * <p>
 * Given an integer array and a list of queries, return the frequency of each
 * queried value in the array.
 * <p>
 * ## Example
 *
 * <pre>
 * Input:  values = [2, 6, 3, 8, 2, 8, 2, 3, 8, 10, 6]
 *         queries = [2, 8, 10, 5]
 * Output: [3, 3, 1, 0]
 * </pre>
 * <p>
 * ## Constraints
 * <p>
 * - {@code 1 <= values.length <= 10^6}.
 * - {@code 1 <= queries.length <= 10^5}.
 * - {@code 1 <= values[i] <= 10^9}.
 * - A query may refer to a value that does not occur in the array.
 * <p>
 * ## Key insights
 * <p>
 * - Count each value once during a preprocessing pass and store the counts in
 *   a hash map.
 * - Each query can then be answered with a constant-time average hash-map
 *   lookup.
 * - Missing values naturally have frequency zero through {@code getOrDefault}.
 * - The result array preserves the original query order, including duplicate
 *   queries.
 * <p>
 * ## Complexity reasoning
 * <p>
 * Time: {@code O(N + Q)} average, where {@code N} is the number of values and
 * {@code Q} is the number of queries. Each pass performs constant-time average
 * hash-map operations.
 * <p>
 * Space: {@code O(U + Q)}, where {@code U <= N} is the number of distinct
 * values. The map uses {@code O(U)} space and the output uses {@code O(Q)}.
 */
public class _028_FrequencyOfQueryElements {

    private static int[] frequencies(int[] values, int[] queries) {
        int[] ans = new int[queries.length];
        Map<Integer, Integer> freqMap = new HashMap<>();

        // Build the frequency table in one pass over the input values.
        for (int num : values) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        // Answer each query without scanning the values again.
        for (int i = 0; i < queries.length; i++) {
            ans[i] = freqMap.getOrDefault(queries[i], 0);
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] values = {2, 6, 3, 8, 2, 8, 2, 3, 8, 10, 6};
        int[] queries = {2, 8, 10, 5};

        // Implement frequencies, then uncomment the call.
        // Expected output: [3, 3, 1, 0]
        System.out.println(Arrays.toString(frequencies(values, queries)));
    }
}
