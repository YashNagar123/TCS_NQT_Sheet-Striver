package Arrays_and_Rearrangement;

public class Second_Largest_Element {

    /*Given an array of integers nums, return the second-largest element in the array.
     If the second-largest element does not exist, return -1.

Example 1:
Input: nums = [8, 8, 7, 6, 5]

Output: 7

Explanation:

The largest value in nums is 8, the second largest is 7

Example 2:
Input: nums = [10, 10, 10, 10, 10]

Output: -1

Explanation:

The only value in nums is 10, so there is no second largest value, thus -1 is returned*/

    public int secondLargestElement(int[] nums) {

        if ( nums.length < 2 ) {

            return -1;
        }

        int max = nums[0];
        int smax = Integer.MIN_VALUE;

        for( int i = 1 ; i < nums.length ; i++ ){

            if( nums[i] > max ){

                smax = max ;
                max = nums[i];

            }else if( nums[i] > smax && nums[i] != max ){

                smax = nums[i];
            }

        }

        //if all elements were equal, smax was never updated

        return (smax == Integer.MIN_VALUE) ? -1 : smax;
    }
}
