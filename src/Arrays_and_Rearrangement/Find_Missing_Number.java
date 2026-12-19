package Arrays_and_Rearrangement;

/*Given an integer array of size n containing distinct values in the range from 0 to n (inclusive),
 return the only number missing from the array within this range.

Example 1:
Input: nums = [0, 2, 3, 1, 4]

Output: 5

Explanation:

nums contains 0, 1, 2, 3, 4 thus leaving 5 as the only missing number in the range [0, 5]

Example 2:
Input: nums = [0, 1, 2, 4, 5, 6]

Output: 3

Explanation:

nums contains 0, 1, 2, 4, 5, 6 thus leaving 3 as the only missing number in the range [0, 6]*/

public class Find_Missing_Number {

    /*
     * Missing Number — Sum Formula (Gauss's Formula)
     * Approach:
     *   - Numbers should range from 0 to n (length of nums), with one missing.
     *   - Expected sum = n * (n + 1) / 2.
     *   - Subtract the actual sum of elements in nums from expectedSum to get the missing value.
     *   - Use long to avoid int overflow when n is large.
     *
     * Dry Run: nums = [3, 0, 1] (n = 3)
     *   - expectedSum = 3 * 4 / 2 = 6
     *   - actualSum   = 3 + 0 + 1 = 4
     *   - missing     = 6 - 4 = 2
     *
     * Complexity: Time O(n) | Space O(1)
     */

    public int missingNumber(int[] nums) {
        long n = nums.length;
        long expectedSum = n * (n + 1) / 2;
        long actualSum = 0;

        for (int num : nums) {
            actualSum += num;
        }

        return (int) (expectedSum - actualSum);
    }

}
