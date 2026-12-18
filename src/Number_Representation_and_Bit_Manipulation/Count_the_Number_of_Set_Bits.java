package Number_Representation_and_Bit_Manipulation;

/* Given an integer n, return the number of set bits (1s) in its binary representation.

Can you solve it in O(log n) time complexity?

Example 1:
Input: n = 5

Output: 2

Explanation: The binary representation of 5 is 101, which has 2 set bits.

Example 2:
Input: n = 15

Output: 4

Explanation: The binary representation of 15 is 1111, which has 4 set bits.*/

public class Count_the_Number_of_Set_Bits {

    class Solution {

        public int countSetBits(int n) {

            String binary = Integer.toBinaryString(n);

            int count = 0;

            for (int i = 0; i < binary.length(); i++) {

                if (binary.charAt(i) == '1') {

                    count++;
                }
            }

            return count;
        }
    }
}
/*
class Solution {
    public int countSetBits(int n) {
        return Integer.bitCount(n);
    }
}

Bitwise Manipulation (Optimal — O(number of set bits))

Instead of converting to a string or number, use Brian Kernighan’s Algorithm.
The operation n & (n - 1) directly drops the lowest set bit (1) in every iteration until n becomes 0.

class Solution {
    public int countSetBits(int n) {
        int count = 0;
        while (n != 0) {
            n = n & (n - 1);
            count++;
        }
        return count;
    }
*/