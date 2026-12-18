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
     * ============================================================================
     * PROBLEM: Bitwise ORs of Subarrays (Distinct OR Values)
     * ============================================================================
     *
     * 1. CORE LOGIC (Rolling HashSet):
     *    - Brute force O(n^2) TLE dega, isliye hum har index par khatam hone wale
     *      subarrays ke distinct OR values ko track karte hain.
     *    - Current element `num` par khatam hone wale subarrays sirf 2 tarah ke honge:
     *        (a) Akele [num] -> `curr.add(num)`
     *        (b) Pichle index ke sabhi subarrays (`prev`) mein `num` ko jod kar
     *            -> `curr.add(val | num)`
     *    - Har step ke `curr` values ko global `ans` set mein daalte jao, aur
     *      next iteration ke liye `prev = curr` update kar do.
     *
     * 2. YE FAST KYUN HAI? — O(32 * n) ~ O(n) Time Complexity:
     *    - Bitwise OR (`|`) sirf `0` bit ko `1` banata hai, kabhi `1` ko `0` nahi karta.
     *    - Subarray badhane par set bits sirf badh sakte hain, ghat nahi sakte.
     *    - Ek 32-bit `int` mein max 32 bits hote hain, isliye kisi bhi index par
     *      `prev` set ka size kabhi bhi 32 se zyada nahi ho sakta.
     *
     * 3. DRY RUN (arr = [1, 2, 4]):
     *    - Index 0 (num = 1):
     *        curr = {1}
     *        ans  = {1}                  | prev = {1}
     *    - Index 1 (num = 2):
     *        curr = {2, (1|2)=3} = {2, 3}
     *        ans  = {1, 2, 3}            | prev = {2, 3}
     *    - Index 2 (num = 4):
     *        curr = {4, (2|4)=6, (3|4)=7} = {4, 6, 7}
     *        ans  = {1, 2, 3, 4, 6, 7}   | prev = {4, 6, 7}
     *    - Final Output: ans.size() = 6
     * ============================================================================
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
