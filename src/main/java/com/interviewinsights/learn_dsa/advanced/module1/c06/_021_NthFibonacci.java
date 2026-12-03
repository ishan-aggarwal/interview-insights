package com.interviewinsights.learn_dsa.advanced.module1.c06;

/**
 * # 21. Nth Fibonacci Number
 * <p>
 * Given a non-negative integer {@code N}, return the {@code N}th Fibonacci
 * number using a recursive function.
 * <p>
 * The Fibonacci sequence is defined as:
 *
 * <pre>
 * F(0) = 0, F(1) = 1, and F(N) = F(N - 1) + F(N - 2)
 * </pre>
 * <p>
 * ## Example
 *
 * <pre>
 * Input:  N = 10
 * Output: 55
 * </pre>
 * <p>
 * ## Constraints
 * <p>
 * - {@code N >= 0}.
 * - Use the indexing convention where {@code F(0) = 0} and {@code F(1) = 1}.
 * <p>
 * ## Key insights
 * <p>
 * - {@code F(0)} and {@code F(1)} are the base cases and can be returned
 *   directly.
 * - Every larger Fibonacci number is the sum of the two preceding numbers, so
 *   the problem branches into {@code fibonacci(n - 1)} and
 *   {@code fibonacci(n - 2)}.
 * - The naive recursive approach recomputes the same smaller Fibonacci values
 *   many times; memoization or iteration can improve the time complexity.
 * <p>
 * ## Complexity reasoning
 * <p>
 * Time: {@code O(2^N)} because each non-base call creates two recursive calls
 * and the same subproblems are recalculated repeatedly.
 * <p>
 * Space: {@code O(N)} auxiliary space because the deepest recursive call chain
 * contains at most {@code N} active stack frames.
 */
public class _021_NthFibonacci {

    private static int fibonacci(int n) {
        // Base cases: F(0) = 0 and F(1) = 1.
        if (n == 0 || n == 1) {
            return n;
        }

        // Recursive relation: F(n) = F(n - 1) + F(n - 2).
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        int n = 10;

        // Expected output: 55
        System.out.println(fibonacci(n));
    }
}
