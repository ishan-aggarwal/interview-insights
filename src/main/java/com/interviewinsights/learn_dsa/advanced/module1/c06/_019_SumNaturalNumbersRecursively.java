package com.interviewinsights.learn_dsa.advanced.module1.c06;

/**
 * # 19. Sum of Natural Numbers Using Recursion
 * <p>
 * Given a non-negative integer {@code N}, calculate the sum of all integers
 * from {@code 1} through {@code N} using recursion.
 * <p>
 * ## Example
 *
 * <pre>
 * Input:  N = 5
 * Output: 15
 *
 * Explanation: 1 + 2 + 3 + 4 + 5 = 15
 * </pre>
 * <p>
 * ## Constraints
 * <p>
 * - {@code 0 <= N}.
 * - The base case is {@code N == 0}, whose sum is {@code 0}.
 * - The recursive relation is {@code sum(N) = sum(N - 1) + N}.
 * <p>
 * ## Key insights
 * <p>
 * - The sum from {@code 1} through {@code N} can be reduced to the smaller
 *   problem {@code sum(N - 1)} plus the current value {@code N}.
 * - The recursion must stop at {@code N == 0}; otherwise, {@code N} would
 *   continue decreasing indefinitely.
 * - Each recursive call contributes one value, so the call stack grows with
 *   {@code N}.
 * <p>
 * ## Complexity reasoning
 * <p>
 * Time: {@code O(N)} because one recursive call is made for every value from
 * {@code N} down to {@code 0}.
 * <p>
 * Space: {@code O(N)} auxiliary space because there can be {@code N + 1}
 * active stack frames before the base case returns.
 */
public class _019_SumNaturalNumbersRecursively {

    private static int sum(int n) {
        // Base case: the sum of no positive numbers is zero.
        if (n == 0) {
            return 0;
        }

        // Reduce sum(n) to the smaller subproblem sum(n - 1).
        return n + sum(n - 1);
    }

    public static void main(String[] args) {
        int n = 5;

        // Expected output: 15
        System.out.println(sum(n));
    }
}
