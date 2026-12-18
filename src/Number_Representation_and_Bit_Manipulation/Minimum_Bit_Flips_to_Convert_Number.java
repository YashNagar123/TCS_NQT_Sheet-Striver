package Number_Representation_and_Bit_Manipulation;

/*Given two integers start and goal. Flip the minimum number of bits of start integer to convert it into goal integer.

A bits flip in the number val is to choose any bit in binary representation of val and flipping it from either 0 to 1 or 1 to 0.

Example 1:
Input : start = 10 , goal = 7

Output : 3

Explanation : The binary representation of 10 is "1010".

The binary representation of 7 is "111".

If we flip the underlined bits in binary representation of 10 then we will obtain our goal.

Example 2:*/

public class Minimum_Bit_Flips_to_Convert_Number {

    /*

    Why XOR Works

    The XOR (^) operator compares two numbers bit-by-bit and outputs 1 only
    where the bits differ (and 0 where they are the same).
    Therefore, the number of 1s in start ^ goal equals the exact number of
    positions that need to be flipped.

     * Logic:
     * 1. XOR (start ^ goal) produces 1s only at positions where bits differ.
     * 2. Count those 1s using Brian Kernighan's algorithm: xor & (xor - 1) drops the rightmost 1 in each step.
     *
     * Dry Run (start = 10, goal = 7):
     * - start = 1010 (10), goal = 0111 (7)
     * - xor = 1010 ^ 0111 = 1101 (13) -> 3 differing bits
     * - Step 1: 1101 & 1100 = 1100 (count = 1)
     * - Step 2: 1100 & 1011 = 1000 (count = 2)
     * - Step 3: 1000 & 0111 = 0000 (count = 3) -> loop ends, returns 3
     */


    class Solution {
        public int minBitFlips(int start, int goal) {
            int xor = start ^ goal;
            int count = 0;

            while (xor != 0) {
                xor = xor & (xor - 1);
                count++;
            }

            return count;
        }
    }

}
