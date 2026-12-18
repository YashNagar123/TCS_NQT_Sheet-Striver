package Number_Representation_and_Bit_Manipulation;

import java.util.HashSet;
import java.util.Set;

/*You are given an integer array arr.

For every non-empty contiguous subarray of arr, compute its bitwise OR.

Return the total number of distinct values obtained from all such subarrays.

A subarray is a contiguous sequence of one or more elements within the array.

The bitwise OR of a subarray is the result of applying the OR operation to all elements in that subarray.

Example 1:
Input: arr = [2, 2]

Output: 1

Explanation:

The non-empty subarrays are:

[2] → 2
[2] → 2
[2, 2] → 2
Only one distinct OR value is obtained: {2}.

So, the answer is 1.*/

public class Count_Distinct_Bitwise_OR_Values_of_Subarrays {

    /*
     * Logic:
     * - Track distinct ORs of subarrays ending at the current index (`curr`) using the previous index's set (`prev`).
     * - Bitwise OR only turns 0s into 1s (monotonically increasing), so a 32-bit int can produce at most 32 distinct ORs ending at any index -> O(32 * n) time.
     *
     * Dry Run (arr = [1, 2, 4]):
     * - num = 1: curr = {1} -> ans = {1}, prev = {1}
     * - num = 2: curr = {2, 1|2=3} = {2, 3} -> ans = {1, 2, 3}, prev = {2, 3}
     * - num = 4: curr = {4, 2|4=6, 3|4=7} = {4, 6, 7} -> ans = {1, 2, 3, 4, 6, 7}, prev = {4, 6, 7}
     * - Returns ans.size() = 6
     */


    public int subarrayBitwiseORs(int[] arr) {

        Set<Integer> ans = new HashSet<>();
        Set<Integer> prev = new HashSet<>();

        for (int num : arr) {
            Set<Integer> curr = new HashSet<>();

            // Subarray consisting only of the current element
            curr.add(num);

            // Extend all subarrays ending at the previous index with num
            for (int val : prev) {
                curr.add(val | num);
            }

            // Record all newly formed OR values and update prev
            ans.addAll(curr);
            prev = curr;
        }

        return ans.size();
    }
}
