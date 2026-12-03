package com.interviewinsights.learn_dsa.advanced.module1.c08;

/**
 * # 24. Calculate Power Using Recursion
 * <p>
 * Given two positive integers {@code a} and {@code n}, calculate
 * {@code a^n} using recursion.
 * <p>
 * The recursive solution should reduce the exponent by half whenever
 * possible:
 *
 * <pre>
 * a^n = (a^(n / 2)) * (a^(n / 2))                 when n is even
 * a^n = (a^(n / 2)) * (a^(n / 2)) * a             when n is odd
 * </pre>
 * <p>
 * ## Examples
 *
 * <pre>
 * Input:  a = 2, n = 3
 * Output: 8
 *
 * Input:  a = 3, n = 3
 * Output: 27
 *
 * Input:  a = 2, n = 5
 * Output: 32
 * </pre>
 * <p>
 * ## Constraints
 * <p>
 * - {@code a > 0}.
 * - {@code n >= 0}.
 * <p>
 * ## Key insights
 * <p>
 * - The base case {@code n == 0} returns {@code 1}, because {@code a^0 = 1}.
 * - {@code power} reduces the exponent by one, making it a direct but linear
 *   recursive solution.
 * - {@code powerOptimised} computes the result for {@code n / 2} once and
 *   squares it. If {@code n} is odd, it multiplies by one additional {@code a}.
 * - Halving the exponent avoids recomputing the same recursive subproblem and
 *   reduces the time complexity from {@code O(N)} to {@code O(log N)}.
 * <p>
 * ## Complexity reasoning
 * <p>
 * The direct {@code power} method takes {@code O(N)} time and {@code O(N)}
 * recursion-stack space. The optimized {@code powerOptimised} method takes
 * {@code O(log N)} time and {@code O(log N)} recursion-stack space.
 */
public class _024_PowerUsingRecursion {

    private static long power(int a, int n) {
        // Base case: a^0 = 1.
        if (n == 0) {
            return 1;
        }

        // Reduce the exponent by one: a^n = a * a^(n - 1).
        return a * power(a, n - 1);
    }

    private static long powerOptimised(int a, int n) {
        // Base case: a^0 = 1.
        if (n == 0) {
            return 1;
        }

        // Compute a^(n / 2) once and reuse it for both factors.
        long halfPower = powerOptimised(a, n / 2);
        if (n % 2 == 1) {
            // Odd exponent: a^n = a * a^(n / 2) * a^(n / 2).
            return a * halfPower * halfPower;
        } else {
            // Even exponent: a^n = a^(n / 2) * a^(n / 2).
            return halfPower * halfPower;
        }
    }

    public static void main(String[] args) {
        int a = 2;
        int n = 5;

        System.out.println(power(a, n));

        System.out.println(powerOptimised(a, n));
    }
}
