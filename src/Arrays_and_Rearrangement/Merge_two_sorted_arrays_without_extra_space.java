package Arrays_and_Rearrangement;

/*Merge the two sorted sequences into nums1 in non-decreasing order, in place. The input already includes all placeholder zeros.

nums2 contains n sorted elements.

nums1 has length m + n. Its first m elements are sorted data, and its last n elements are zero placeholders.
Zeros in the first m positions are ordinary data.

Example 1:
Input: nums1 = [-5, -2, 4, 5, 0, 0, 0], nums2 = [-3, 1, 8]

Output: [-5, -3, -2, 1, 4, 5, 8]

Explanation:

The merged array is: [-5, -3, -2, 1, 4, 5, 8], where [-5, -2, 4, 5] are from nums1 and [-3, 1, 8] are from nums2

Example 2:
Input: nums1 = [0, 2, 7, 8, 0, 0, 0], nums2 = [-7, -3, -1]

Output: [-7, -3, -1, 0, 2, 7, 8]

Explanation:

The merged array is: [-7, -3, -1, 0, 2, 7, 8], where [0, 2, 7, 8] are from nums1 and [-7, -3, -1] are from nums2*/

public class Merge_two_sorted_arrays_without_extra_space {

    public void merge(int[] nums1, int m, int[] nums2, int n) {

        int i = m-1;
        int j = n-1;
        int k = (m+n) - 1;

        while(i >= 0 && j >= 0){

            if(nums1[i] > nums2[j]){

                nums1[k] = nums1[i];
                i--;
                k--;
            }else{

                nums1[k] = nums2[j];
                j--;
                k--;
            }
        }

        // Copy remaining elements from nums2, if any

        while (j >= 0) {
            nums1[k] = nums2[j];
            j--;
            k--;
        }

    }
}
