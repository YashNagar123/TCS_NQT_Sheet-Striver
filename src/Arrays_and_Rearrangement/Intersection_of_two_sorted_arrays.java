package Arrays_and_Rearrangement;

import java.util.ArrayList;
import java.util.List;

/*Given two sorted arrays, nums1 and nums2, return an array containing the intersection of these two arrays. Each element in the result must appear as many times as it appears in both arrays; that is, if an element appears x times in nums1 and y times in nums2, it should appear min(x, y) times in the result.

The intersection of two arrays is an array where all values are present in both arrays. Since both input arrays are sorted, the resulting intersection array should also be in sorted order.

Example 1:
Input: nums1 = [1, 2, 2, 3, 5], nums2 = [1, 2, 7]

Output: [1, 2]

Explanation:

The elements 1, 2 are the only elements present in both nums1 and nums2

Example 2:
Input: nums1 = [1, 2, 2, 3, 3, 3], nums2 = [2, 3, 3, 4, 5, 7]

Output: [2, 3, 3]

Explanation:

The element 2 appears in both arrays only one time.

The element 3 appears in both arrays two times so we add element 3 equal to its number of occurrences.*/

public class Intersection_of_two_sorted_arrays {

    public int[] intersectionArray(int[] nums1, int[] nums2) {

        List<Integer> list = new ArrayList<>();

        int i = 0 ;
        int j = 0;

        int n = nums1.length;
        int m = nums2.length;

        while(i < n && j < m){

            if (nums1[i] < nums2[j]) {

                i++;
            } else if (nums1[i] > nums2[j]) {

                j++;
            } else {

                list.add(nums1[i]);
                i++;
                j++;
            }
        }

        /*
         * Finds the sorted intersection of two sorted arrays (including duplicates, min(x, y) times).
         * - nums1[i] < nums2[j] -> i++ (advance smaller pointer)
         * - nums1[i] > nums2[j] -> j++ (advance smaller pointer)
         * - nums1[i] == nums2[j] -> add match and advance BOTH i++ and j++
         * (Avoids unconditional i++, which leaves j stuck when nums2 has extra/smaller elements.)
         * Time: O(n + m) | Space: O(min(n, m))
         */


        int[] ans = new int[list.size()];
        int k = 0;

        for(int num : list){

            ans[k++] = num;
        }

        return ans;
    }
}
