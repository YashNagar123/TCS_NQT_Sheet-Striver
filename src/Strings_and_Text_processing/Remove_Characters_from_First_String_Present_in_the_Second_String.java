package Strings_and_Text_processing;

import java.util.HashSet;
import java.util.Set;

/*You are given two strings str1 and str2. Your task is to remove all characters from str1 that are present in str2,
and return the modified str1.

Characters in str2 can appear in any order and may repeat.

The relative order of characters in str1 must be preserved.

Example 1:
Input: str1 = "abcdef", str2 = "cefz"

Output: "abd"

Explanation: Characters 'c', 'e', and 'f' are in both strings, so removed from str1.

Example 2:
Input: str1 = "xyzpw", str2 = "lmno"

Output: "xyzpw"

Explanation: No characters are common, so str1 remains unchanged.*/

public class Remove_Characters_from_First_String_Present_in_the_Second_String {

    public String removeCommonCharacters(String str1, String str2) {

        Set<Character> set = new HashSet<>();

        for(int i = 0 ; i < str2.length() ; i++){

            set.add(str2.charAt(i));
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < str1.length(); i++) {

            char c = str1.charAt(i);

            if (!set.contains(c)) {

                sb.append(c);
            }
        }

        return sb.toString();

    }
}
