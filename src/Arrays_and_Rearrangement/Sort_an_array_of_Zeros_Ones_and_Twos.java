package Arrays_and_Rearrangement;

/*Given an array nums consisting of only 0, 1, or 2. Sort the array in non-decreasing order.

The sorting must be done in-place, without making a copy of the original array.

Example 1:
Input: nums = [1, 0, 2, 1, 0]

Output: [0, 0, 1, 1, 2]

Explanation:

The nums array in sorted order has 2 zeroes, 2 ones and 1 two

Example 2:
Input: nums = [0, 0, 1, 1, 1]

Output: [0, 0, 1, 1, 1]

Explanation:

The nums array in sorted order has 2 zeroes, 3 ones and zero twos*/

public class Sort_an_array_of_Zeros_Ones_and_Twos {

    public void swap( int i , int j , int[] arr){

        int t = arr[i];
        arr[i] = arr[j];
        arr[j] = t;
    }

    public void sortZeroOneTwo(int[] nums) {

        int n = nums.length;

        int i = 0;
        int k = 0;
        int j = n-1;

        while(k <= j){

            if(nums[k] == 0){

                swap(i , k , nums);
                i++;
                k++;
            }else if(nums[k] == 2){

                swap(j , k , nums);
                j--;
            }else{

                k++;
            }
        }

    }
}
/*
 * Dutch National Flag Algorithm — Sort 0s, 1s, and 2s in O(n) Time, O(1) Space
 *
 * Pointer Roles (Invariant):
 *   - [0 ... i-1]   -> All 0s (sorted)
 *   - [i ... k-1]   -> All 1s (sorted)
 *   - [k ... j]     -> Unsorted / unknown elements under inspection
 *   - [j+1 ... n-1] -> All 2s (sorted)
 *
 * Key Transitions:
 *   - nums[k] == 0: Swap with nums[i], increment both i and k.
 *                   (Safe to increment k because nums[i] was already inspected and can only be 0 or 1).
 *   - nums[k] == 1: Already in the middle section, just increment k.
 *   - nums[k] == 2: Swap with nums[j], decrement j ONLY.
 *                   (Do NOT increment k because the element swapped from j is uninspected).
 *
 * Dry Run: nums = [2, 0, 2, 1, 1, 0]
 *   Init: i = 0, k = 0, j = 5
 *   1. k=0: nums[0]==2 -> swap(0, 5), j=4        => [0, 0, 2, 1, 1, 2]
 *   2. k=0: nums[0]==0 -> swap(0, 0), i=1, k=1   => [0, 0, 2, 1, 1, 2]
 *   3. k=1: nums[1]==0 -> swap(1, 1), i=2, k=2   => [0, 0, 2, 1, 1, 2]
 *   4. k=2: nums[2]==2 -> swap(2, 4), j=3        => [0, 0, 1, 1, 2, 2]
 *   5. k=2: nums[2]==1 -> k=3                    => [0, 0, 1, 1, 2, 2]
 *   6. k=3: nums[3]==1 -> k=4                    => [0, 0, 1, 1, 2, 2]
 *   End: k (4) > j (3) -> Loop terminates. Result: [0, 0, 1, 1, 2, 2]
 */