package Arrays_and_Rearrangement;

import java.util.ArrayList;
import java.util.List;

/*Given two sorted arrays nums1 and nums2, return an array that contains the union of these two arrays.
The elements in the union must be in ascending order.

The union of two arrays is an array where all values are distinct and are present in either the first array, the second array, or both.

Example 1:
Input: nums1 = [1, 2, 3, 4, 5], nums2 = [1, 2, 7]

Output: [1, 2, 3, 4, 5, 7]

Explanation:

The elements 1, 2 are common to both, 3, 4, 5 are from nums1 and 7 is from nums2

Example 2:
Input: nums1 = [3, 4, 6, 7, 9, 9], nums2 = [1, 5, 7, 8, 8]

Output: [1, 3, 4, 5, 6, 7, 8, 9]

Explanation:

The element 7 is common to both, 3, 4, 6, 9 are from nums1 and 1, 5, 8 is from nums2*/

public class Union_of_two_sorted_arrays {

    //BRUTEFORCE APPROACH

    /*
    public int[] unionArray(int[] nums1, int[] nums2) {
        // TreeSet stores unique elements in sorted (ascending) order
        Set<Integer> set = new TreeSet<>();

        // Add all elements from nums1
        for (int num : nums1) {
            set.add(num);
        }

        // Add all elements from nums2
        for (int num : nums2) {
            set.add(num);
        }

        // Convert the Set<Integer> into int[]
        int[] ans = new int[set.size()];
        int k = 0;
        for (int num : set) {
            ans[k++] = num;
        }

        return ans;
    }*/

    // OPTIMAL APPROACH

    public int[] unionArray(int[] nums1, int[] nums2) {

        int n = nums1.length;
        int m = nums2.length;

        List<Integer> list = new ArrayList<>();

        int i = 0;
        int j = 0;

        while(i < n && j < m){

            if(nums1[i] <= nums2[j]){

                if( list.isEmpty() || list.get(list.size() - 1) != nums1[i]){
                    list.add(nums1[i]);
                }
                i++;

            }else{

                if( list.isEmpty() || list.get(list.size() - 1) != nums2[j]){
                    list.add(nums2[j]);
                }
                j++;
            }
        }

        while(i < n){

            if( list.isEmpty() || list.get(list.size() - 1) != nums1[i]){
                list.add(nums1[i]);
            }
            i++;
        }

        while(j < m){

            if( list.isEmpty() || list.get(list.size() - 1) != nums2[j]){
                list.add(nums2[j]);
            }
            j++;
        }

        int k = 0;
        int[] ans = new int[list.size()];

        for(int num : list){

            ans[k++] = num;
        }

        return ans;
    }
}
/*
 * Computes the sorted union of two sorted integer arrays (nums1 and nums2)
 * without duplicates using a two-pointer merge approach.
 *
 * Key Implementation Details:
 * 1. Two-Pointer Comparison:
 *    - Maintain pointers i (for nums1) and j (for nums2).
 *    - While (i < n && j < m), compare nums1[i] and nums2[j] and process the
 *      smaller element (ties go to nums1).
 *
 * 2. Duplicate Check -> list.isEmpty() || list.get(list.size() - 1) != val:
 *    - list.isEmpty(): Safely allows the very first element to be added
 *      without triggering an IndexOutOfBoundsException on list.get(...).
 *    - list.get(list.size() - 1) != nums1[i] (or nums2[j]): Because both input
 *      arrays are sorted, any duplicate of the current value will always match
 *      the last element added to the list. Checking only the tail takes O(1)
 *      time instead of O(N) with list.contains().
 *
 * 3. Unconditional Pointer Increment (i++ / j++ after the inner if):
 *    - i++ and j++ are placed OUTSIDE the duplicate-check `if` block.
 *    - Even when an element is a duplicate and skipped, its pointer still
 *      advances, preventing an infinite loop.
 *
 * 4. Remaining Elements & Conversion:
 *    - Drain leftover elements from nums1 and nums2 using the exact same
 *      isEmpty() / last-element check and unconditional increment.
 *    - Convert the List<Integer> into a primitive int[] and return it.
 *
 * Dry Run Example:
 *   nums1 =, nums2 = [2, 3, 5]
 *   - i=0, j=0: 1 <= 2 -> list is empty -> add 1, i++ (i=1)
 *   - i=1, j=0: 2 <= 2 -> last(1) != 2  -> add 2, i++ (i=2)
 *   - i=2, j=0: 2 <= 2 -> last(2) == 2  -> skip add, i++ (i=3)
 *   - i=3, j=0: 4 > 2  -> last(2) != 2  -> skip add, j++ (j=1)
 *   - i=3, j=1: 4 > 3  -> last(2) != 3  -> add 3, j++ (j=2)
 *   - i=3, j=2: 4 <= 5 -> last(3) != 4  -> add 4, i++ (i=4, loop ends)
 *   - Drain j:  j=2    -> last(4) != 5  -> add 5, j++ (j=3)
 *   - Output: [1, 2, 3, 4, 5]
 *
 * Complexity:
 * - Time:  O(n + m) — each element is visited once; tail check is O(1).
 * - Space: O(n + m) — auxiliary ArrayList plus the output int[] array.
 */
