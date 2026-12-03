package com.interviewinsights.learn_dsa.advanced.module1.c04;

/**
 * # 13. Bitwise Operations
 * <p>
 * Reusable formulas for common bit-manipulation operations. Bit positions are
 * zero-based, with bit {@code 0} representing the least significant bit.
 */
public class _013_BitwiseOperations {

    /** Returns whether the bit at {@code position} is set to 1. */
    private static boolean isBitSet(int number, int position) {
        return (number & (1 << position)) != 0;
    }

    /** Sets the bit at {@code position} to 1. */
    private static int setBit(int number, int position) {
        return number | (1 << position);
    }

    /** Clears the bit at {@code position} by setting it to 0. */
    private static int clearBit(int number, int position) {
        return number & ~(1 << position);
    }

    /** Toggles the bit at {@code position}. */
    private static int toggleBit(int number, int position) {
        return number ^ (1 << position);
    }

    /** Returns the value with its rightmost set bit cleared. */
    private static int clearRightmostSetBit(int number) {
        return number & (number - 1);
    }

    /** Counts the set bits using Brian Kernighan's algorithm. */
    // The time complexity is: O(K)
    // where K is the number of set bits (1s) in number.
    // For a fixed-size Java int with 32 bits, K <= 32, so technically it is:
    // O(1) and Auxiliary space is: O(1)
    private static int countSetBits(int number) {
        int count = 0;
        while (number != 0) {
            // This formula is also useful for counting set bits:
            // Each iteration removes exactly one right most set bit.
            number = number & (number - 1);
            count++;
        }
        return count;
    }

    /** Returns whether {@code number} is a positive power of two. */
    private static boolean isPowerOfTwo(int number) {
        return number > 0 && (number & (number - 1)) == 0;
    }

    public static void main(String[] args) {
        int number = 10; // Binary: 1010
        int position = 2;

        System.out.println("Bit set: " + isBitSet(number, position));
        System.out.println("Set bit: " + setBit(number, position));
        System.out.println("Clear bit: " + clearBit(number, position));
        System.out.println("Toggle bit: " + toggleBit(number, position));
        System.out.println("Clear rightmost set bit: " + clearRightmostSetBit(number));
        System.out.println("Set-bit count: " + countSetBits(number));

        number = 8;
        System.out.println("Is power of two: " + isPowerOfTwo(number));
    }
}
