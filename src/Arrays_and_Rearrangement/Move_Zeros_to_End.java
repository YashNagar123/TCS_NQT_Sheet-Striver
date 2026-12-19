package Arrays_and_Rearrangement;

/*Given an integer array nums, move all the 0's to the end of the array. The relative order of the other elements must remain the same.

This must be done in place, without making a copy of the array.

Example 1:
Input: nums = [0, 1, 4, 0, 5, 2]

Output: [1, 4, 5, 2, 0, 0]

Explanation:

Both the zeroes are moved to the end and the order of the other elements stay the same

Example 2:
Input: nums = [0, 0, 0, 1, 3, -2]

Output: [1, 3, -2, 0, 0, 0]

Explanation:

All 3 zeroes are moved to the end and the order of the other elements stay the same*/

public class Move_Zeros_to_End {

    public void moveZeroes(int[] nums) {

        if(nums.length < 2 ) return;

        int i = 0;
        int j = 1;

        while( j < nums.length ){

            if( nums[i] == 0 && nums[j] != 0){

                int t = nums[i];
                nums[i] = nums[j];
                nums[j] = t;

                i++;
                j++;

            }else if( nums[j] == 0){

                if (nums[i] != 0) i++;
                j++;

            }else {

                i++;
                j++;
            }
        }

        /*
            public void moveZeroes(int[] nums) {
                int i = 0;
                for (int j = 0; j < nums.length; j++) {
                    if (nums[j] != 0) {
                        int t = nums[i];
                        nums[i] = nums[j];
                        nums[j] = t;
                        i++;
                    }
                }
            }
        */
    }
}
