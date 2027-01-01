package Strings_and_Text_processing;

/*Given a string s, return the character that occurs the maximum number of times in the string.

If multiple characters have the same highest frequency, return the lexicographically smallest character among them.

Example 1:
Input: s = "takeuforward"

Output: "a"

Explanation: 'a' and 'r' appear 2 times each, but 'a' < 'r', so return 'a'.

Example 2:
Input: s = "apple"

Output: "p"

Explanation: 'p' occurs 2 times, more than others.*/

public class Maximum_Occurring_Character_in_a_String {

    public char maxOccurringChar(String s) {

        s = s.toLowerCase();

        int[] arr = new int[26];

        char ans = '\0';
        int max = 0;

        for(int i = 0 ; i < s.length() ; i++){

            arr[s.charAt(i) - 'a']++;
        }

        for(int i = 0 ; i < arr.length ; i++){

            int freq = arr[i];

            if (freq > max) {

                max = freq;
                ans = (char) ('a' + i);
            }
        }

        return ans;
    }
}
/*
    ================================================================================
    LOGIC EXPLANATION:
    ================================================================================
    1. Frequency Mapping:
       - An integer array of size 26 stores counts for 'a' through 'z'.
       - Subtracting 'a' maps each character to a 0-based index (e.g., 'a' - 'a' = 0).

    2. Finding Max & Lexicographical Tie-Breaking:
       - The second loop iterates from i = 0 ('a') to i = 25 ('z') in strict
         alphabetical order.
       - Using strict greater-than (freq > max) ensures that ONLY a strictly higher
         count updates 'ans'.
       - If a later character ties the current 'max' (freq == max), the condition is
         false and the earlier (lexicographically smaller) character stays in 'ans'.

    3. Complexity:
       - Time Complexity:  O(N) — One pass over string of length N + fixed 26-step loop.
       - Space Complexity: O(1) — Fixed-size array of 26 integers regardless of input size.

    ================================================================================
    DRY RUN (s = "zzbb"):
    ================================================================================
    Initial State:
      arr = [0, 0, ..., 0] (size 26)
      max = 0, ans = '\0'

    Pass 1 (Counting frequencies in "zzbb"):
      i = 0 ('z'): arr['z' - 'a'] -> arr[25] becomes 1
      i = 1 ('z'): arr['z' - 'a'] -> arr[25] becomes 2
      i = 2 ('b'): arr['b' - 'a'] -> arr[1]  becomes 1
      i = 3 ('b'): arr['b' - 'a'] -> arr[1]  becomes 2
      Resulting non-zero counts: arr[1] ('b') = 2, arr[25] ('z') = 2

    Pass 2 (Scanning i = 0 to 25):
      i = 0 ('a'): freq = 0 -> (0 > 0) is false -> skip
      i = 1 ('b'): freq = 2 -> (2 > 0) is true  -> max = 2, ans = (char)('a' + 1) = 'b'
      i = 2..24  : freq = 0 -> (0 > 2) is false -> skip
      i = 25 ('z'): freq = 2 -> (2 > 2) is false -> skip (tie ignored; 'b' stays)

    Final Return: 'b'
    ================================================================================
*/