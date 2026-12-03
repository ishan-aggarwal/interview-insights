package com.interviewinsights.learn_dsa.advanced.module1.c08;

/**
 * # 25. Print an Array Using Recursion
 * <p>
 * Given an integer array, write a recursive function to print every element
 * of the array in its original order.
 * <p>
 * ## Examples
 *
 * <pre>
 * Input:  values = [1, 2, 3, 4, 5]
 * Output: 1 2 3 4 5
 *
 * Input:  values = [10, 2, 1, 9, 6]
 * Output: 10 2 1 9 6
 * </pre>
 * <p>
 * ## Constraints
 * <p>
 * - The array may contain positive, negative, or zero values.
 * - The elements must be printed in their original order.
 * - The solution must use recursion.
 * <p>
 * ## Key insights
 * <p>
 * - The recursive index represents the next array element to print.
 * - Print the current element before recursing so the original left-to-right
 *   order is preserved.
 * - Stop when the index reaches the array length; this also handles an empty
 *   array without accessing an invalid position.
 * <p>
 * ## Complexity reasoning
 * <p>
 * Time: {@code O(N)} because each array element is printed exactly once.
 * <p>
 * Space: {@code O(N)} auxiliary space because the recursion stack can contain
 * one frame for each array element.
 */
public class _025_PrintArrayRecursively {

    private static void printArray(int[] nums, int index) {
        // Base case: all elements have been processed.
        if (index >= nums.length) {
            System.out.println();
            return;
        }

        // Print before recursing to preserve the array's original order.
        System.out.print(nums[index] + " ");

        // Advance to the next array index.
        printArray(nums, index + 1);
    }

    public static void main(String[] args) {
        int[] firstExample = {1, 2, 3, 4, 5};
        int[] secondExample = {10, 2, 1, 9, 6};

        // Expected output: 1 2 3 4 5
        printArray(firstExample, 0);
        // Expected output: 10 2 1 9 6
        printArray(secondExample, 0);
    }
}
