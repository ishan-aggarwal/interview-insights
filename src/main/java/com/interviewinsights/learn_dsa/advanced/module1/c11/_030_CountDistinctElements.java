package com.interviewinsights.learn_dsa.advanced.module1.c11;

import java.util.HashMap;
import java.util.Map;

/**
 * # 30. Count Distinct Elements
 * <p>
 * Given an integer array, return the number of distinct values present in the
 * array.
 * <p>
 * ## Examples
 *
 * <pre>
 * Input:  values = [3, 5, 6, 5, 4]
 * Output: 4
 *
 * Input:  values = [3, 3, 3]
 * Output: 1
 *
 * Input:  values = [1, 1, 1, 2, 2]
 * Output: 2
 * </pre>
 * <p>
 * ## Constraints
 * <p>
 * - The array may contain positive, negative, or zero values.
 * - Duplicate values should be counted only once.
 * - An empty array has zero distinct elements.
 * <p>
 * ## Key insights
 * <p>
 * - A hash map stores one entry per distinct value, regardless of how many
 *   times that value appears.
 * - The map's size is therefore exactly the number of distinct elements.
 * - The frequency values are not needed for the final result; a
 *   {@code HashSet} would be a simpler alternative when only uniqueness is
 *   required.
 * <p>
 * ## Complexity reasoning
 * <p>
 * Time: {@code O(N)} average because each array value is inserted or looked up
 * once in the hash map.
 * <p>
 * Space: {@code O(U)}, where {@code U} is the number of distinct values and
 * {@code U <= N}.
 */
public class _030_CountDistinctElements {

    private static int countDistinct(int[] values) {
        Map<Integer, Integer> freqMap = new HashMap<>();

        // Each map key represents one distinct value. The value stores its
        // frequency, although only the final map size is needed here.
        for (int num : values) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        // The number of keys equals the number of distinct array values.
        return freqMap.size();
    }

    public static void main(String[] args) {
        int[] firstExample = {3, 5, 6, 5, 4};
        int[] secondExample = {3, 3, 3};
        int[] thirdExample = {1, 1, 1, 2, 2};

        // Expected output: 4
        System.out.println(countDistinct(firstExample));
        // Expected output: 1
        System.out.println(countDistinct(secondExample));
        // Expected output: 2
        System.out.println(countDistinct(thirdExample));
    }
}
