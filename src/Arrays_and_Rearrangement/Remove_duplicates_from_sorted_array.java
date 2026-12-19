package Arrays_and_Rearrangement;

/*Given an integer array nums sorted in non-decreasing order,
remove all duplicates in-place so that each unique element appears only once.

Return the number of unique elements in the array.

If the number of unique elements be k, then,

Change the array nums such that the first k elements of nums contain the unique values in the order
that they were present originally.
The remaining elements, as well as the size of the array does not matter in terms of correctness.
The driver code will assess correctness by printing and checking only the first k elements of the modified array.
An array sorted in non-decreasing order is an array where every element to the right of
an element is either equal to or greater in value than that element.

Example 1:
Input: nums = [0, 0, 3, 3, 5, 6]

Output: 4

Explanation:

Resulting array = [0, 3, 5, 6, _, _]

There are 4 distinct elements in nums and the elements marked as _ can have any value.

Example 2:
Input: nums = [-2, 2, 4, 4, 4, 4, 5, 5]

Output: 4

Explanation:

Resulting array = [-2, 2, 4, 5, _, _, _, _]

There are 4 distinct elements in nums and the elements marked as _ can have any value.*/

public class Remove_duplicates_from_sorted_array {

    public int removeDuplicates(int[] nums) {

        if( nums.length == 1 ) return 1;

        int i = 0;
        int j = 1;

        while( j < nums.length ){

            if( nums[i] != nums[j]){

                int t = nums[i+1];// Swap nums[i+1] and nums[j]

                nums[i+1] = nums[j];
                nums[j] = t;

                i++;
            }

            j++;
        }

        return i + 1;

    }
}
