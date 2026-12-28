// YE SARE SOLUTIONS STRIVER BHAI KE HAI, INME APNA KOI YOGDAN NAHI HAI

package Arrays_and_Rearrangement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*Given an integer array nums. Return all triplets such that:

i != j, i != k, and j != k
nums[i] + nums[j] + nums[k] == 0.

Notice that the solution set must not contain duplicate triplets. One element can be a part of multiple triplets.
The output and the triplets can be returned in any order.

Example 1:
Input: nums = [2, -2, 0, 3, -3, 5]

Output: [[-2, 0, 2], [-3, -2, 5], [-3, 0, 3]]

Explanation:

nums[1] + nums[2] + nums[0] = 0

nums[4] + nums[1] + nums[5] = 0

nums[4] + nums[2] + nums[3] = 0

Example 2:
Input: nums = [2, -1, -1, 3, -1]

Output: [[-1, -1, 2]]

Explanation:

nums[1] + nums[2] + nums[0] = 0

Note that we have used two -1s as they are separate elements with different indexes

But we have not used the -1 at index 4 as that would create a duplicate triplet*/

public class Three_3_Sum {

    public List<List<Integer>> threeSum(int[] nums) {

        /* Optimal Approach: Sorting and Two Pointers

         * Approach: Sorting + Two Pointers (3Sum)
         * - Sort the array to enable two-pointer traversal and easy duplicate skipping.
         * - Fix one element `nums[fixed]` (from 0 to n - 3) and find pairs in the remaining
         *   subarray [fixed + 1 ... n - 1] that sum to -nums[fixed].
         * - Move `left` right if sum < 0 (need larger value); move `right` left if sum > 0.
         * - On finding a valid triplet (sum == 0), record it and advance both pointers.
         *
         * Key Details:
         * - Duplicate Avoidance: Skip adjacent identical values for `fixed`, `left`, and `right`
         *   to ensure all returned triplets are unique without extra Set storage.
         * - Overflow Safety: Cast `nums[fixed]` to `long` before summing to prevent int overflow.
         * - Early Exit (Optional): Break outer loop if `nums[fixed] > 0` since remaining numbers
         *   are all positive and cannot sum to 0.
         *
         * Complexity:
         * - Time: O(n^2) — O(n log n) for sorting + O(n^2) for nested two-pointer scan.
         * - Space: O(1) auxiliary space (ignoring sorting stack space and output list).
         */


        int n = nums.length;
        List<List<Integer>> answer = new ArrayList<>();

        // Three different indices are required.
        if (n < 3) {
            return answer;
        }

        Arrays.sort(nums);

        for (int fixed = 0; fixed < n - 2; fixed++) {
            /*
             * Skip the same fixed value to avoid
             * generating duplicate triplets.
             */
            if (fixed > 0 && nums[fixed] == nums[fixed - 1]) {
                continue;
            }

            int left = fixed + 1;
            int right = n - 1;

            while (left < right) {
                long sum =
                        (long) nums[fixed] +
                                nums[left] +
                                nums[right];

                // A smaller sum needs a larger left value.
                if (sum < 0) {
                    left++;
                }
                // A larger sum needs a smaller right value.
                else if (sum > 0) {
                    right--;
                }
                else {
                    answer.add(Arrays.asList(
                            nums[fixed],
                            nums[left],
                            nums[right]
                    ));

                    left++;
                    right--;

                    /*
                     * Skip repeated values so the same
                     * triplet is not added again.
                     */
                    while (left < right &&
                            nums[left] == nums[left - 1]) {
                        left++;
                    }

                    while (left < right &&
                            nums[right] == nums[right + 1]) {
                        right--;
                    }
                }
            }
        }

        return answer;
    }
}
// Brute Force Approach: Triple Nested Loops

/*
 * Approach: Brute Force (Three Nested Loops + HashSet)
 * - Generate every possible triplet using three nested loops (first < second < third)
 *   to ensure three distinct indices are checked without repeating index combinations.
 * - For each triplet whose elements sum to 0:
 *     1. Place the three values into a List.
 *     2. Sort the 3-element list so permutations (e.g., [-1, 0, 1] and [0, 1, -1])
 *        share the exact same canonical order.
 *     3. Insert the sorted list into a HashSet to automatically filter out duplicates.
 * - Convert the HashSet back into an ArrayList for the final return value.
 *
 * Complexity:
 * - Time: O(n^3) — Three nested loops check O(n^3) triplets; sorting 3 elements takes O(1).
 * - Space: O(k) — Extra space for the HashSet storing `k` unique triplets.
 *
 * Dry Run: nums = [-1, 0, 1, 2, -1, -4] (n = 6)
 * - first = 0 (-1):
 *   - second = 1 (0), third = 2 (1) -> sum = -1 + 0 + 1 = 0
 *     -> sort([-1, 0, 1]) -> [-1, 0, 1] -> added to Set: {[-1, 0, 1]}
 *   - second = 2 (1), third = 4 (-1) -> sum = -1 + 1 + (-1) = -1 != 0 (skip)
 *   - second = 3 (2), third = 4 (-1) -> sum = -1 + 2 + (-1) = 0
 *     -> sort([-1, 2, -1]) -> [-1, -1, 2] -> added to Set: {[-1, 0, 1], [-1, -1, 2]}
 * - first = 1 (0):
 *   - second = 2 (1), third = 4 (-1) -> sum = 0 + 1 + (-1) = 0
 *     -> sort([0, 1, -1]) -> [-1, 0, 1] -> already in Set (ignored)
 * - Remaining combinations have no new zero-sum triplets.
 * - Final Output: [[-1, 0, 1], [-1, -1, 2]]
 */
/*class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;

        // Edge case: need at least 3 elements to form a triplet.
        if (n < 3) {
            return new ArrayList<>();
        }

        // HashSet automatically stores only unique triplets.
        Set<List<Integer>> uniqueTriplets = new HashSet<>();

        // Pick the 1st element (leave room for at least 2 elements after it).
        for (int first = 0; first < n - 2; first++) {
            // Pick the 2nd element strictly after `first` (leave room for 1 element after it).
            for (int second = first + 1; second < n - 1; second++) {
                // Pick the 3rd element strictly after `second`.
                for (int third = second + 1; third < n; third++) {
                    // Cast to `long` first to prevent 32-bit `int` overflow when adding large numbers.
                    long sum = (long) nums[first] + nums[second] + nums[third];

                    // Check if the three chosen numbers add up to zero.
                    if (sum == 0) {
                        // Bundle the three valid numbers into a fixed-size list.
                        List<Integer> triplet = new ArrayList<>(
                            Arrays.asList(nums[first], nums[second], nums[third])
                        );

                        // Sort the 3 elements so different orders of the same numbers become identical
                        // (e.g., [0, 1, -1] becomes [-1, 0, 1]) before adding to the HashSet.
                        Collections.sort(triplet);

                        // Add to HashSet; duplicates are automatically ignored.
                        uniqueTriplets.add(triplet);
                    }
                }
            }
        }

        // Convert the Set of unique triplets into the required List<List<Integer>> format.
        return new ArrayList<>(uniqueTriplets);
    }
}

public class Main {
    public static void main(String[] args) {
        // Sample input containing positive, negative, zero, and duplicate values.
        int[] nums = {-1, 0, 1, 2, -1, -4};

        // Instantiate Solution and compute all unique triplets that sum to 0.
        Solution solution = new Solution();
        List<List<Integer>> answer = solution.threeSum(nums);

        // Print each valid triplet to the console.
        for (List<Integer> triplet : answer) {
            System.out.println(triplet);
        }
    }
}
 */

// Better Approach: Hash Set Lookup

/*
 * Approach: Better (Fixing 1 Element + HashSet Lookup)
 * - Fix the 1st element `nums[first]` in the outer loop (0 to n - 3).
 * - Use a fresh `HashSet` (`seenValues`) for each `first` to track elements seen
 *   between `first + 1` and `second - 1`.
 * - For each `second`, compute the required complement `thirdValue = -(nums[first] + nums[second])`.
 * - If `thirdValue` is already in `seenValues`, we have found three distinct indices
 *   (`first`, the index of `thirdValue`, and `second`) summing to 0:
 *     1. Sort the 3-element list so duplicate triplets share the same order.
 *     2. Add the sorted triplet to `uniqueTriplets` to filter duplicates.
 * - Add `nums[second]` to `seenValues` *after* checking so the same index is never reused.
 *
 * Complexity:
 * - Time: O(n^2) — Outer loop runs O(n) times, inner loop runs O(n) times with O(1) HashSet lookups.
 * - Space: O(n + k) — O(n) for `seenValues` per outer iteration + O(k) for `uniqueTriplets` (`k` unique triplets).
 *
 * Dry Run: nums = [-1, 0, 1, 2, -1, -4] (n = 6)
 * - first = 0 (-1), seenValues = {}:
 *   - second = 1 (0): thirdValue = -(-1 + 0) = 1. In set? No. -> seenValues = {0}
 *   - second = 2 (1): thirdValue = -(-1 + 1) = 0. In set? Yes!
 *     -> sort([-1, 1, 0]) -> [-1, 0, 1] -> uniqueTriplets = {[-1, 0, 1]}. -> seenValues = {0, 1}
 *   - second = 3 (2): thirdValue = -(-1 + 2) = -1. In set? No. -> seenValues = {0, 1, 2}
 *   - second = 4 (-1): thirdValue = -(-1 + -1) = 2. In set? Yes!
 *     -> sort([-1, -1, 2]) -> [-1, -1, 2] -> uniqueTriplets = {[-1, 0, 1], [-1, -1, 2]}. -> seenValues = {0, 1, 2, -1}
 *   - second = 5 (-4): thirdValue = -(-1 + -4) = 5. In set? No. -> seenValues = {0, 1, 2, -1, -4}
 * - first = 1 (0), seenValues = {}:
 *   - second = 2 (1): thirdValue = -1. In set? No. -> seenValues = {1}
 *   - second = 3 (2): thirdValue = -2. In set? No. -> seenValues = {1, 2}
 *   - second = 4 (-1): thirdValue = 1. In set? Yes!
 *     -> sort([0, -1, 1]) -> [-1, 0, 1] -> already in uniqueTriplets (ignored).
 * - Remaining iterations produce no new triplets.
 * - Final Output: [[-1, 0, 1], [-1, -1, 2]]
 */
/*class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;

        // Edge case: at least 3 elements are required to form a triplet.
        if (n < 3) {
            return new ArrayList<>();
        }

        // Stores unique sorted triplets so duplicate combinations are automatically ignored.
        Set<List<Integer>> uniqueTriplets = new HashSet<>();

        // Fix the 1st element of the triplet.
        for (int first = 0; first < n - 2; first++) {
            // Reset the lookup set for each new `first` element; uses Long to avoid overflow issues.
            Set<Long> seenValues = new HashSet<>();

            // Scan remaining elements to find pairs summing to -nums[first].
            for (int second = first + 1; second < n; second++) {
                // Calculate the exact 3rd value needed to make the triplet sum to 0.
                long thirdValue = -((long) nums[first] + nums[second]);

                // If `thirdValue` was already seen between `first` and `second`, we found a valid triplet.
                if (seenValues.contains(thirdValue)) {
                    List<Integer> triplet = new ArrayList<>(
                        Arrays.asList(
                            nums[first],
                            nums[second],
                            (int) thirdValue
                        )
                    );

                    // Sort the 3 elements into canonical order before inserting into the Set.
                    Collections.sort(triplet);
                    uniqueTriplets.add(triplet);
                }

                // Record `nums[second]` after the lookup so the current element isn't paired with itself.
                seenValues.add((long) nums[second]);
            }
        }

        // Convert the Set of unique triplets into the required List format.
        return new ArrayList<>(uniqueTriplets);
    }
}

public class Main {
    public static void main(String[] args) {
        // Sample input containing positive, negative, zero, and duplicate values.
        int[] nums = {-1, 0, 1, 2, -1, -4};

        // Instantiate Solution and find all unique zero-sum triplets.
        Solution solution = new Solution();
        List<List<Integer>> answer = solution.threeSum(nums);

        // Print each valid triplet.
        for (List<Integer> triplet : answer) {
            System.out.println(triplet);
        }
    }
}*/