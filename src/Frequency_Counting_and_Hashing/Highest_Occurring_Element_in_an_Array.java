package Frequency_Counting_and_Hashing;

import java.util.HashMap;
import java.util.Map;

/*Given an array nums of n integers, find the most frequent element in it i.e.,
the element that occurs the maximum number of times.

If there are multiple elements that appear a maximum number of times, find the smallest of them.

Example 1:
Input: nums = [1, 2, 2, 3, 3, 3]

Output: 3

Explanation: The number 3 appears the most (3 times). It is the most frequent element.

Example 2:
Input: nums = [4, 4, 5, 5, 6]

Output: 4

Explanation: Both 4 and 5 appear twice, but 4 is smaller. So, 4 is the most frequent element.*/

public class Highest_Occurring_Element_in_an_Array {

    public int mostFrequentElement(int[] nums) {

        Map<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int max = 0;

        int ans = Integer.MAX_VALUE;;

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            int element = entry.getKey();
            int freq = entry.getValue();

            if (freq > max) {
                max = freq;
                ans = element;
            } else if (freq == max && element < ans) {

                ans = element;
            }

        }

        return ans;

    }
}
