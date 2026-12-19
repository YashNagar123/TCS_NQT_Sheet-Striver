package Arrays_and_Rearrangement;

/*Given an integer array nums and a non-negative integer k, rotate the array to the left by k steps.

Example 1:
Input: nums = [1, 2, 3, 4, 5, 6], k = 2

Output: nums = [3, 4, 5, 6, 1, 2]

Explanation:

rotate 1 step to the left: [2, 3, 4, 5, 6, 1]

rotate 2 steps to the left: [3, 4, 5, 6, 1, 2]

Example 2:
Input: nums = [3, 4, 1, 5, 3, -5], k = 8

Output: nums = [1, 5, 3, -5, 3, 4]

Explanation:

rotate 1 step to the left: [4, 1, 5, 3, -5, 3]

rotate 2 steps to the left: [1, 5, 3, -5, 3, 4]

rotate 3 steps to the left: [5, 3, -5, 3, 4, 1]

rotate 4 steps to the left: [3, -5, 3, 4, 1, 5]

rotate 5 steps to the left: [-5, 3, 4, 1, 5, 3]

rotate 6 steps to the left: [3, 4, 1, 5, 3, -5]

rotate 7 steps to the left: [4, 1, 5, 3, -5, 3]

rotate 8 steps to the left: [1, 5, 3, -5, 3, 4]*/

public class Left_Rotate_Array_by_K_Places {

    public void swap( int i , int j , int[] arr ){

        while( i < j ){

            int t = arr[i];
            arr[i] = arr[j];
            arr[j] = t;

            i++;
            j--;
        }
    }

    public void rotateArray(int[] nums, int k) {

        // int n = nums.length;
        // if (n == 0) return;
        // k %= n;

        // int[] arr = nums.clone();

        // for (int i = 0; i < k; i++) {

        //     nums[n - k + i] = arr[i];
        // }
        // for (int i = 0; i < n - k; i++) {

        //     nums[i] = arr[k + i];
        // }

        int n = nums.length;
        if (n == 0) return;

        k %= n; // Wrap k to [0, n - 1] to skip full cycles and avoid out-of-bounds indices

        swap(0 , k-1 , nums);

        swap(k , n-1 , nums);

        swap(0 , n-1 , nums);

    }
}
