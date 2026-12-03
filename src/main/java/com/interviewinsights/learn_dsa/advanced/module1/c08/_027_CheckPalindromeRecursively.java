package com.interviewinsights.learn_dsa.advanced.module1.c08;

/**
 * # 27. Check Palindrome Using Recursion
 * <p>
 * Given a string, determine whether it is a palindrome using recursion. A
 * palindrome reads the same from left to right and right to left.
 * <p>
 * ## Examples
 *
 * <pre>
 * Input:  s = "radar"
 * Output: true
 *
 * Input:  s = "area"
 * Output: false
 * </pre>
 * <p>
 * ## Constraints
 * <p>
 * - The string may be empty.
 * - Compare characters exactly as provided; no normalization is required.
 * - The solution must use recursion.
 * <p>
 * ## Key insights
 * <p>
 * - A palindrome is valid only when the characters at the left and right
 *   pointers match at every level.
 * - Once the pointers meet or cross, all character pairs have been checked and
 *   the string is a palindrome.
 * - A mismatch can return {@code false} immediately; there is no need to check
 *   the remaining characters.
 * - Move both pointers inward after a matching comparison.
 * <p>
 * ## Complexity reasoning
 * <p>
 * Time: {@code O(N)} in the worst case because at most half of the string's
 * characters are compared.
 * <p>
 * Space: {@code O(N)} auxiliary space in the worst case because the recursion
 * depth is approximately {@code N / 2}.
 */
public class _027_CheckPalindromeRecursively {

    private static boolean isPalindrome(String str, int l, int r) {
        // Base case: all mirrored character pairs have been checked.
        if (l >= r) {
            return true;
        }

        // A mismatch proves that the string is not a palindrome.
        if (str.charAt(l) != str.charAt(r)) {
            return false;
        }

        // The outer characters match, so recursively check the inner range.
        return isPalindrome(str, l + 1, r - 1);
    }

    public static void main(String[] args) {
        String firstExample = "radar";
        String secondExample = "area";

        // Expected output: true
        System.out.println(isPalindrome(firstExample, 0, firstExample.length() - 1));
        // Expected output: false
        System.out.println(isPalindrome(secondExample, 0, secondExample.length() - 1));
    }
}
