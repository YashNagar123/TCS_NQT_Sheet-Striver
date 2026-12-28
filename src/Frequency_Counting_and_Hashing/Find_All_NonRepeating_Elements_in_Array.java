package Frequency_Counting_and_Hashing;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*You are given an array nums consisting of n integers.

Return a list of all non-repeating elements in the array (i.e., elements that occur exactly once).

The output order does not matter.

Example 1:
Input: nums = [1, 2, -1, 1, 3, 1]

Output: [2, -1, 3]

Explanation: 1 appears 3 times. 2, -1, and 3 appear exactly once.

Example 2:
Input: nums = [1, 2, 3]

Output: [1, 2, 3]

Explanation: All elements appear exactly once.*/

public class Find_All_NonRepeating_Elements_in_Array {

    public List<Integer> findNonRepeatingElements(int[] nums) {

        /*
        • Time Complexity: O(n) — One pass to populate the map and one pass over the unique keys.

        • Space Complexity: O(n) — To store up to n unique elements in the HashMap.
        */

        Map<Integer,Integer> map = new HashMap<>();

        for(int num : nums){

            map.put(num , map.getOrDefault(num , 0) + 1);
        }

        List<Integer> ans = new ArrayList<>();

        for(Map.Entry<Integer,Integer> entry : map.entrySet()){

            if(entry.getValue() == 1){

                ans.add(entry.getKey());
            }
        }

        return ans;
    }
}
