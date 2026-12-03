package com.interviewinsights.learn_dsa.advanced.module1.c08;

/**
 * # 26. Return the Maximum Array Element Using Recursion
 * <p>
 * Given an integer array, find and return its maximum element using a
 * recursive function.
 * <p>
 * ## Example
 *
 * <pre>
 * Input:  values = [5, 8, 2, 10, 3]
 * Output: 10
 * </pre>
 * <p>
 * ## Constraints
 * <p>
 * - The array contains at least one element.
 * - The array may contain positive, negative, or zero values.
 * - The solution must use recursion.
 * <p>
 * ## Key insights
 * <p>
 * - The recursive state is the current array index, and each call solves the
 *   maximum problem for the suffix beginning at that index.
 * - The last element is the base case because a one-element suffix has that
 *   element as its maximum.
 * - On the way back from recursion, compare the current element with the
 *   maximum of the remaining suffix.
 * <p>
 * ## Complexity reasoning
 * <p>
 * Time: {@code O(N)} because each array element is inspected once.
 * <p>
 * Space: {@code O(N)} auxiliary space because the recursion stack can contain
 * one frame for each array element.
 */
public class _026_ReturnMaxElementRecursively {

    private static int maxElement(int[] nums, int index) {
        // Base case: the suffix contains only one element.
        if (index == nums.length - 1) {
            return nums[index];
        }

        // Find the maximum in the remaining suffix recursively.
        int result = maxElement(nums, index + 1);

        // Compare the current element with the suffix maximum while unwinding.
        return Math.max(nums[index], result);
    }

    public static void main(String[] args) {
        int[] nums = {5, 8, 2, 10, 3};

        // Expected output: 10
        System.out.println(maxElement(nums, 0));
    }
}
