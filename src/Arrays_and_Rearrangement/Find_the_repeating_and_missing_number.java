package Arrays_and_Rearrangement;

/*Given an integer array nums of size n containing values from [1, n] and each value appears exactly once in the array,
except for A, which appears twice and B which is missing.

Return the values A and B, as an array of size 2, where A appears in the 0-th index and B in the 1st index.

Note: You are not allowed to modify the original array.

Example 1:
Input: nums = [3, 5, 4, 1, 1]

Output: [1, 2]

Explanation:

1 appears two times in the array and 2 is missing from nums

Example 2:
Input: nums = [1, 2, 3, 6, 7, 5, 7]

Output: [7, 4]

Explanation:

7 appears two times in the array and 4 is missing from nums.*/

public class Find_the_repeating_and_missing_number {

    public int[] findMissingRepeatingNumbers(int[] nums) {

        //Complexity: O(n) time and O(n) extra space.

        int n = nums.length;

        int A = 0;
        int B = 0;

        int freq[] = new int[n + 1];

        for(int num : nums){

            freq[num]++;;
        }

        for(int i = 1 ; i <= n ; i++){

            if(freq[i] == 2) A = i;
            else if(freq[i] == 0) B = i;

            if(A != 0 && B != 0) break;
        }

        return new int[] {A , B};

    }
}
/* OPTIMAL APPROACH

class Solution {
    public int[] findMissingRepeatingNumbers(int[] nums) {
        long n = nums.length;

        // Expected sum and sum of squares from 1 to n
        long expectedSum = n * (n + 1) / 2;
        long expectedSqSum = n * (n + 1) * (2 * n + 1) / 6;

        long actualSum = 0;
        long actualSqSum = 0;

        for (int num : nums) {
            actualSum += num;
            actualSqSum += (long) num * num;
        }

        // diff1 = A - B
        long diff1 = actualSum - expectedSum;
        // diff2 = A^2 - B^2 = (A - B)(A + B)
        long diff2 = actualSqSum - expectedSqSum;

        // sumAB = A + B
        long sumAB = diff2 / diff1;

        long A = (diff1 + sumAB) / 2;
        long B = A - diff1;

        return new int[] {(int) A, (int) B};
    }
}


 * Approach: Mathematical Equations (Sum & Sum of Squares)
 * - Let A = repeating number, B = missing number.
 * - diff1 = actualSum - expectedSum = A - B
 * - diff2 = actualSqSum - expectedSqSum = A^2 - B^2 = (A - B)(A + B)
 * - Divide diff2 / diff1 to get sumAB = A + B.
 * - Solve simultaneous equations:
 *     A = (diff1 + sumAB) / 2
 *     B = A - diff1
 *
 * Key Details:
 * - Use `long` for intermediate sums to prevent integer overflow during squaring.
 * - Non-destructive: Does not modify the input array.
 *
 * Complexity:
 * - Time: O(n) — single pass to compute actual sums.
 * - Space: O(1) — only constant extra variables used.
 */
