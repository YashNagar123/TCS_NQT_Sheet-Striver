package Frequency_Counting_and_Hashing;

import java.util.HashMap;
import java.util.Map;

/*You are given two arrays arr1[] and arr2[], and you need to determine whether arr1[] is a subset of arr2[].

An array is considered a subset of another if every element of arr1[] exists in arr2[].

Example 1:
Input: arr1 = [1, 3, 4, 5, 2], arr2 = [2, 4, 3, 1, 7, 5, 15]

Output: true

Explanation: All elements of arr1 are present in arr2.

Example 2:
Input: arr1 = [1, 3, 4, 5, 2], arr2 = [4, 5, 2]

Output: false

Explanation: Elements like 1 and 3 are missing from arr2.*/

public class Check_if_Array_is_Subset_of_Another {

    public boolean isSubset(int[] arr1, int[] arr2) {

        int n = arr1.length;
        int m = arr2.length;

        if(n > m) return false;

        Map<Integer,Integer> map = new HashMap<>();

        for( int num : arr2){

            map.put(num , map.getOrDefault(num , 0) + 1);
        }

        for(int val : arr1){

            int count = map.getOrDefault(val , 0);

            if(count == 0) return false;

            map.put(val , count - 1);
        }

        return true;

        /*
        • Time Complexity: O(n + m) — One pass to populate the map from arr2 and one pass to check arr1.

        • Space Complexity: O(m) — Stores up to m unique elements from arr2.
        */

    }
}
