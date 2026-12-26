package Arrays_and_Rearrangement;

/*Given an integer array nums, find three numbers whose product is maximum and return the maximum product.

Example 1:
Input: nums = [1, 2, 3]

Output: 6

Explanation: 1 × 2 × 3 = 6

Example 2:
Input: nums = [1, 2, 3, 4]

Output: 24

Explanation: 2 × 3 × 4 = 24*/

public class Maximum_Product_of_Three_Numbers {

    public int maximumProduct(int[] nums) {

        int max1 = Integer.MIN_VALUE, max2 = Integer.MIN_VALUE, max3 = Integer.MIN_VALUE;
        int min1 = Integer.MAX_VALUE, min2 = Integer.MAX_VALUE;

        for (int n : nums) {
            // Update top 3 maximums
            if (n > max1) {
                max3 = max2;
                max2 = max1;
                max1 = n;
            } else if (n > max2) {
                max3 = max2;
                max2 = n;
            } else if (n > max3) {
                max3 = n;
            }

            // Update bottom 2 minimums
            if (n < min1) {
                min2 = min1;
                min1 = n;
            } else if (n < min2) {
                min2 = n;
            }
        }

        return Math.max(max1 * max2 * max3, min1 * min2 * max1);

    }
}

/*
 * Maximum Product of Three Numbers — O(n) Time, O(1) Space
 *
 * Core Idea:
 *   Only two combinations can ever produce the maximum product of 3 numbers:
 *     1. max1 * max2 * max3  (three largest values)
 *     2. min1 * min2 * max1  (two smallest/most-negative values * largest value)
 *
 * State Tracked:
 *   - max1 >= max2 >= max3 : top three elements seen so far
 *   - min1 <= min2         : bottom two elements seen so far
 *
 * Dry Run: nums = [-10, -10, 5, 2]
 *   Init: max1=MIN, max2=MIN, max3=MIN, min1=MAX, min2=MAX
 *   1. n = -10: max1=-10; min1=-10
 *   2. n = -10: max2=-10; min2=-10
 *   3. n =   5: max3=max2=-10, max2=max1=-10, max1=5 (mins stay -10, -10)
 *   4. n =   2: max3=max2=-10, max2=2, max1=5          (mins stay -10, -10)
 *   Result: max(5 * 2 * -10, -10 * -10 * 5) = max(-100, 500) = 500
 */