package com.interviewinsights.learn_dsa.advanced.module1.c11;

import java.util.HashMap;
import java.util.Map;

/**
 * # 29. First Non-Repeating Element
 * <p>
 * Given an integer array, find and return the first element whose frequency
 * is exactly one. The order of the array must be respected when selecting the
 * result.
 * <p>
 * ## Examples
 *
 * <pre>
 * Input:  values = [1, 2, 3, 1, 2, 5]
 * Output: 3
 *
 * Input:  values = [4, 3, 3, 2, 5, 6, 4, 5]
 * Output: 2
 *
 * Input:  values = [2, 6, 8, 4, 7, 2, 9]
 * Output: 6
 * </pre>
 * <p>
 * ## Constraints
 * <p>
 * - {@code 1 <= values.length <= 10^6}.
 * - {@code 1 <= values[i] <= 10^9}.
 * - If no non-repeating element exists, return {@code -1}.
 * <p>
 * ## Key insights
 * <p>
 * - A value's frequency must be known before deciding whether it is
 *   non-repeating, so use a first pass to build a frequency map.
 * - A second left-to-right pass preserves the original order and returns the
 *   first value whose frequency is exactly one.
 * - If the second pass finishes without finding such a value, return
 *   {@code -1}.
 * <p>
 * ## Complexity reasoning
 * <p>
 * Time: {@code O(N)} average because the array is traversed twice and hash-map
 * operations take constant time on average.
 * <p>
 * Space: {@code O(U)}, where {@code U} is the number of distinct values and
 * {@code U <= N}.
 */
public class _029_FirstNonRepeatingElement {

    private static int firstNonRepeating(int[] values) {

        Map<Integer, Integer> freqMap = new HashMap<>();

        // First pass: count the frequency of every distinct value.
        for (int num : values) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        // Second pass: scan from left to right to preserve input order.
        for (int num : values) {
            if (freqMap.get(num) == 1) {
                return num;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] firstExample = {1, 2, 3, 1, 2, 5};
        int[] secondExample = {4, 3, 3, 2, 5, 6, 4, 5};
        int[] thirdExample = {2, 6, 8, 4, 7, 2, 9};

        // Expected output: 3
        System.out.println(firstNonRepeating(firstExample));
        // Expected output: 2
        System.out.println(firstNonRepeating(secondExample));
        // Expected output: 6
        System.out.println(firstNonRepeating(thirdExample));
    }
}
