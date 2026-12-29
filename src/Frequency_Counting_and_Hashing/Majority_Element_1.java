package Frequency_Counting_and_Hashing;

import java.util.HashMap;
import java.util.Map;

/*Given an integer array nums of size n, return the majority element of the array.

The majority element of an array is an element that appears more than n/2 times in the array. The array is guaranteed to have a majority element.

Example 1:
Input: nums = [7, 0, 0, 1, 7, 7, 2, 7, 7]

Output: 7

Explanation:

The number 7 appears 5 times in the 9 sized array

Example 2:
Input: nums = [1, 1, 1, 2, 1, 2]

Output: 1

Explanation:

The number 1 appears 4 times in the 6 sized array*/

public class Majority_Element_1 {

    public int majorityElement(int[] nums) {

        Map<Integer,Integer> map = new HashMap<>();

        int n = nums.length;

        int ans = -1;

        for(int num : nums){

            map.put(num , map.getOrDefault(num , 0) + 1);
        }

        for(Map.Entry<Integer,Integer> e : map.entrySet()){

            if(e.getValue() > n/2) ans = e.getKey();
        }

        return ans;

    }
}
/*
 * OPTIMAL APPROACH: Boyer-Moore Voting Algorithm
 *
 * Time Complexity: O(n) - Single pass through the array.
 * Space Complexity: O(1) - Only uses two variables (candidate, count).
 *
 * CORE LOGIC:
 * - A majority element appears more than n/2 times, meaning its count exceeds
 *   the sum of all other elements combined.
 * - We maintain a `candidate` and a `count`.
 * - When `count == 0`, we pick the current element as the new `candidate`.
 * - If the next element matches `candidate`, increment `count` (+1).
 * - Otherwise, decrement `count` (-1) to "cancel out" a pair of different elements.
 * - Because the majority element is in the majority, it is guaranteed to survive
 *   all cancellations and remain as `candidate` at the end.
 *
 * DRY RUN: nums = [2, 2, 1, 1, 1, 2, 2] (n = 7, majority > 3)
 * -------------------------------------------------------------------------
 * Index | num | count == 0?      | candidate | Action         | new count
 * -------------------------------------------------------------------------
 *   0   |  2  | Yes -> cand = 2  |     2     | num == cand    |     1
 *   1   |  2  | No               |     2     | num == cand    |     2
 *   2   |  1  | No               |     2     | num != cand    |     1
 *   3   |  1  | No               |     2     | num != cand    |     0
 *   4   |  1  | Yes -> cand = 1  |     1     | num == cand    |     1
 *   5   |  2  | No               |     1     | num != cand    |     0
 *   6   |  2  | Yes -> cand = 2  |     2     | num == cand    |     1
 * -------------------------------------------------------------------------
 * Final Result: candidate = 2
 *
 * NOTE: If a majority element is NOT guaranteed to exist in the problem,
 * run a second O(n) pass to verify that `candidate` actually occurs > n/2 times.
 */
/*
class Solution {
    public int majorityElement(int[] nums) {
        int candidate = 0;
        int count = 0;

        for (int num : nums) {
            if (count == 0) {
                candidate = num;
            }
            count += (num == candidate) ? 1 : -1;
        }

        return candidate;
    }
}
*/