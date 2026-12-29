package Frequency_Counting_and_Hashing;

import java.util.HashMap;
import java.util.Map;

/*Given an array of integers nums and an integer target. Return the indices(0 - indexed) of two elements in nums such that they add up to target.

Each input will have exactly one solution, and the same element cannot be used twice. Return the answer in any order.

Example 1:
Input: nums = [1, 6, 2, 10, 3], target = 7

Output: [0, 1]

Explanation:

nums[0] + nums[1] = 1 + 6 = 7

Example 2:
Input: nums = [1, 3, 5, -7, 6, -3], target = 0

Output: [1, 5]

Explanation:

nums[1] + nums[5] = 3 + (-3) = 0*/

public class Two_Sum {

    public int[] twoSum(int[] nums, int target) {

        /* BRUTEFORCE APPROACH

        int a = -1;
        int b = -1;

        for(int i = 0 ; i < nums.length ; i++){
            for(int j = i + 1 ; j < nums.length ; j++){

                if(nums[i] + nums[j] == target){

                    a = i;
                    b = j;
                }
            }
        }

        return new int[] { a , b };
        */

        Map<Integer,Integer> map = new HashMap<>();

        for(int i = 0 ; i < nums.length ; i++){

            int find = target - nums[i];

            if(map.containsKey(find)) return new int[] {map.get(find) , i};

            map.put(nums[i] , i);

        }

        return new int[] { -1 , -1 };

        // T.C = O(n)

    }
}
