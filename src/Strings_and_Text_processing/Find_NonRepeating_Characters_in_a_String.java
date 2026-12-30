package Strings_and_Text_processing;

import java.util.HashMap;
import java.util.Map;

/*You are given a string s. Your task is to find all characters that appear exactly once in the string and
return them in the order they appear in the original string.

Return the result as a comma-separated string of characters. If no non-repeating characters exist, return an empty string.

Example 1:
Input: s = "google"

Output: "l,e"

Explanation: Characters 'l' and 'e' appear only once and are in order.

Example 2:
Input: s = "yahoo"

Output: "y,a,h"

Explanation: Characters 'y', 'a', 'h' appear only once in order.*/

public class Find_NonRepeating_Characters_in_a_String {

    public String findNonRepeatingCharacters(String s) {

        Map<Character, Integer> map = new HashMap<>();

        StringBuilder ans = new StringBuilder(); // took a StrinBuilder to use .append() method

        for (int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);

            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);

            if (map.get(c) == 1) {

                if (ans.length() > 0) {

                    ans.append(",");
                }

                ans.append(c);
            }
        }

        /*
         * Comma-Separated Formatting Logic:

         * 1. Check frequency: `map.get(c) == 1` ensures only non-repeating characters are processed.
         * 2. Prevent leading comma: `ans.length() > 0` is false for the first unique character,
         *    so no comma is added before it. For every subsequent unique character, `ans` is
         *    non-empty, so a "," separator is prepended first.
         * 3. Append character: Adds `c` to the StringBuilder, preserving original string order.
         *
         * Example ("swiss"):
         * - 'w' (1st unique): ans is empty -> append 'w'       -> ans = "w"
         * - 'i' (2nd unique): ans has "w"  -> append "," + 'i' -> ans = "w,i"
         */

        return ans.toString(); // converts StringBuilder -> String to match the method return typereturn ans;
    }
}
