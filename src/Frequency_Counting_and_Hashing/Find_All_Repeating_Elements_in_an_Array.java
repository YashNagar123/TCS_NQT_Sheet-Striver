package Frequency_Counting_and_Hashing;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*Given an integer array nums, return all elements that appear more than once in the array. You may return the answer in any order.

Example 1:
Input: nums = [1, 1, 2, 3, 4, 4, 5, 2]

Output: [1, 2, 4]

Explanation: Elements 1, 2, and 4 appear more than once.

Example 2:
Input: nums = [1, 1, 0]

Output: [1]

Explanation: Only element 1 appears more than once.*/

public class Find_All_Repeating_Elements_in_an_Array {

    public List<Integer> findRepeatingElements(int[] nums) {

        Map<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        List<Integer> ans = new ArrayList<>();

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            if (entry.getValue() > 1) ans.add(entry.getKey());
        }

        return ans;

    }
}
