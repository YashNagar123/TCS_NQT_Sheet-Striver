package Number_Representation_and_Bit_Manipulation;

/*Given an array of nums of n integers. Every integer in the array appears twice except one integer. Find the number that appeared once in the array.

Example 1:
Input : nums = [1, 2, 2, 4, 3, 1, 4]

Output : 3

Explanation : The integer 3 has appeared only once.

Example 2:
Input : nums = [5]

Output : 5

Explanation : The integer 5 has appeared only once.*/

public class Single_Number_1 {

    /*
     * Logic:
     * - XOR properties: a ^ a = 0 (duplicates cancel out) and a ^ 0 = a.
     * - Order doesn't matter, so all pairs reduce to 0, leaving the unique number.
     *
     * Dry Run (nums = [4, 1, 2, 1, 2]):
     * - Start: ans = 0
     * - num = 4: ans = 0 ^ 4 = 4
     * - num = 1: ans = 4 ^ 1 = 5
     * - num = 2: ans = 5 ^ 2 = 7
     * - num = 1: ans = 7 ^ 1 = 6  (the 1s cancel out: 4 ^ 2 = 6)
     * - num = 2: ans = 6 ^ 2 = 4  (the 2s cancel out: leaves 4)
     * - Returns 4
     */


    class Solution {
        public int singleNumber(int[] nums) {

            int ans = 0 ;

            for( int num : nums ){

                ans  ^= num ;
            }

            return ans ;

        }
    }
}

