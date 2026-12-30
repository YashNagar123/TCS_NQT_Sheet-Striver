package Frequency_Counting_and_Hashing;

import java.util.*;

/*You are given an array of integer pairs, where each pair is represented as a 2-element array [a, b].
A pair [a, b] is said to be symmetric to another pair [c, d] if a == d and b == c.

Return all symmetric pairs from the input array. If multiple symmetric pairs exist,
include each only once and in the order they appear in the input. Return each symmetric pair in the format [a, b], where a > b.

Example 1:
Input: pairs = [[1,2],[2,1],[3,4],[4,5],[5,4]]

Output: [[2,1],[5,4]]

Explanation:

[1,2] and [2,1] → symmetric
[4,5] and [5,4] → symmetric
Result includes [2,1] and [5,4].
Example 2:
Input: pairs = [[1,5],[2,3],[4,2],[5,1],[2,4]]

Output: [[2,4],[5,1]]

Explanation:

[4,2] and [2,4] → symmetric
[1,5] and [5,1] → symmetric*/

public class Find_All_Symmetric_Pairs {

    public List<int[]> findSymmetricPairs(List<int[]> pairs) {

        List<int[]> ans = new ArrayList<>();

        Map<Integer,Integer> map = new HashMap<>();

        for(int[] pair : pairs){

            int first = pair[0];
            int second = pair[1];

            if(map.containsKey(second) && map.get(second) == first){

                if(first > second) ans.add(new int[] {first , second});

                else ans.add(new int[] {second , first});

                map.remove(second);

            }else{

                map.put(first , second);
            }
        }

        return ans;

    }
}
/*
 * Problem: Find all symmetric pairs [a, b] and [b, a] in a list of pairs.
 *
 * Approach: One-Pass HashMap Lookup
 * 1. Store each pair as (first -> second) in a HashMap as we iterate.
 * 2. For the current pair [first, second], check if `second` already exists
 *    as a key in the map with value equal to `first` (meaning [second, first] was seen earlier).
 * 3. If found:
 *    - Add the pair to `ans` in descending order [larger, smaller].
 *    - Remove `second` from the map so repeated reverse pairs don't create duplicates.
 * 4. Otherwise, store (first -> second) in the map for future lookups.
 *
 * Complexity:
 * - Time:  O(n) — single pass through the list with O(1) average HashMap operations.
 * - Space: O(n) — HashMap stores at most n pairs.
 *
 * Dry Run:
 * Input: pairs = [[1, 2], [3, 4], [2, 1], [5, 6], [2, 1]]
 *
 * 1. pair = [1, 2]
 *    - Is 2 in map? No.
 *    - map.put(1, 2) -> map = {1: 2}
 *
 * 2. pair = [3, 4]
 *    - Is 4 in map? No.
 *    - map.put(3, 4) -> map = {1: 2, 3: 4}
 *
 * 3. pair = [2, 1]
 *    - Is 1 in map and map.get(1) == 2? Yes!
 *    - first (2) > second (1) -> ans.add([2, 1]) -> ans = [[2, 1]]
 *    - map.remove(1) -> map = {3: 4}
 *
 * 4. pair = [5, 6]
 *    - Is 6 in map? No.
 *    - map.put(5, 6) -> map = {3: 4, 5: 6}
 *
 * 5. pair = [2, 1] (duplicate reverse pair)
 *    - Is 1 in map? No (removed in step 3).
 *    - map.put(2, 1) -> map = {3: 4, 5: 6, 2: 1}
 *
 * Final Output: [[2, 1]]
 */