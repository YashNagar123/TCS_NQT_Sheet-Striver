package Frequency_Counting_and_Hashing;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/*You are given an unsorted array arr[] of integers that may contain duplicates. Your task is to remove the duplicate elements, keeping only the first occurrence of each element, and return the resulting array.

Example 1:
Input: arr = [1, 2, 3, 1, 4, 2]

Output: [1, 2, 3, 4]

Explanation:

1 and 2 are repeated; only their first occurrence is kept.

Example 2:
Input: arr = [1, 2, 3, 4]

Output: [1, 2, 3, 4]

Explanation:

No duplicate elements found.*/

public class Remove_Duplicates_from_Unsorted_Array {

    public List<Integer> removeDuplicates(List<Integer> arr) {

        Set<Integer> seen = new HashSet<>();

        List<Integer> ans = new ArrayList<>();

        for (int num : arr) {

            if (!seen.contains(num)) {

                seen.add(num);

                ans.add(num);
            }
        }

        return ans;

    }
}
/*
 * Approach: Hashing with Order Preservation (Explicit Check)
 * - A HashSet ('seen') checks if an element has appeared before in O(1) average time.
 * - An ArrayList ('ans') stores unique elements in their original first-occurrence order.
 * - For each element, if it is not in 'seen', we add it to both 'seen' and 'ans'.
 *   If it is already in 'seen', we simply skip it.
 *
 * Dry Run: arr = [4, 2, 4, 5, 2, 1]
 * - Init: seen = {}, ans = []
 * - num = 4 -> !seen.contains(4) is true  -> seen.add(4), ans.add(4) -> seen = {4},          ans = [4]
 * - num = 2 -> !seen.contains(2) is true  -> seen.add(2), ans.add(2) -> seen = {4, 2},       ans = [4, 2]
 * - num = 4 -> !seen.contains(4) is false -> skip (already in seen)
 * - num = 5 -> !seen.contains(5) is true  -> seen.add(5), ans.add(5) -> seen = {4, 2, 5},    ans = [4, 2, 5]
 * - num = 2 -> !seen.contains(2) is false -> skip (already in seen)
 * - num = 1 -> !seen.contains(1) is true  -> seen.add(1), ans.add(1) -> seen = {4, 2, 5, 1}, ans = [4, 2, 5, 1]
 * - Return ans = [4, 2, 5, 1]
 *
 * Complexity:
 * - Time:  O(n) — single pass over 'arr' with O(1) average contains() and add() operations.
 * - Space: O(n) — auxiliary space for the HashSet in the worst case (all unique).
 */