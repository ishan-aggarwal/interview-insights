package com.interviewinsights.learn_dsa.advanced.module1.c06;

/**
 * # 20. Print Numbers in Increasing Order
 * <p>
 * Given a positive integer {@code N}, print all numbers from {@code 1} to
 * {@code N} in increasing order using recursion.
 * <p>
 * ## Example
 *
 * <pre>
 * Input:  N = 5
 * Output: 1 2 3 4 5
 * </pre>
 * <p>
 * ## Constraints
 * <p>
 * - {@code N >= 1}.
 * - The numbers must be printed in increasing order.
 * - The solution must use recursion.
 * <p>
 * ## Key insights
 * <p>
 * - In {@code printIncreasing}, recurse before printing. The deepest call
 *   prints {@code 1} first, and the stack unwinds in increasing order.
 * - In {@code printDecreasing}, print before recursing, so values are emitted
 *   while the calls move from {@code N} down to {@code 1}.
 * - Printing both before and after the recursive call produces a decreasing
 *   sequence followed by an increasing sequence.
 * - The base case {@code n == 0} stops recursion before the argument becomes
 *   negative.
 * <p>
 * ## Complexity reasoning
 * <p>
 * Each method makes {@code N} recursive calls, so its time complexity is
 * {@code O(N)}. The recursion stack contains at most {@code N + 1} frames, so
 * auxiliary space complexity is {@code O(N)}.
 */
public class _020_PrintNumbersInOrder {

    private static void printIncreasing(int n) {
        // Stop once all values from 1 through n have been reached.
        if (n == 0) return;

        // Print during stack unwinding: 1, 2, ..., n.
        printIncreasing(n - 1);
        System.out.print(n + " ");
    }

    private static void printDecreasing(int n) {
        // Print before recursion: n, n - 1, ..., 1.
        if (n == 0) return;
        System.out.print(n + " ");
        printDecreasing(n - 1);
    }

    private static void printDecreasingIncreasing(int n) {
        if (n == 0) return;

        // First print while descending through the calls.
        System.out.print(n + " ");
        printDecreasingIncreasing(n - 1);

        // Then print again while unwinding back up the call stack.
        System.out.print(n + " ");
    }

    public static void main(String[] args) {
        int n = 5;

        printIncreasing(n);
        System.out.println();
        printDecreasing(n);
        System.out.println();
        printDecreasingIncreasing(n);
    }
}
