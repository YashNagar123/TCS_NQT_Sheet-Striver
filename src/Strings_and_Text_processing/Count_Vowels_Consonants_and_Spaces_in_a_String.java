package Strings_and_Text_processing;

/*Given a string str, write a function to count the number of vowels, consonants, and whitespace characters in the string.

Return the result as an array of three integers: [vowel_count, consonant_count, space_count].

Example 1:
Input: str = "Take u forward is Awesome"

Output: [10, 11, 4]

Explanation:

Vowels: a, e, u, o, a, i, A, e, o, e → 10
Consonants: T, k, f, r, w, r, d, s, w, s, m → 11
Spaces: 4

Example 2:
Input: str = "India won the cricket match"

Output: [8, 15, 4]

Explanation:

Vowels: I, i, a, o, e, i, e, a → 8
Consonants: n, d, w, n, t, h, c, r, c, k, t, m, t, c, h → 15
Spaces: 4*/

public class Count_Vowels_Consonants_and_Spaces_in_a_String {

    public int[] countVowelsConsonantsSpaces(String str) {

        int vowel = 0;
        int consonant = 0;
        int space = 0;

        for (int i = 0; i < str.length(); i++) {

            char c = Character.toUpperCase(str.charAt(i));

            if (c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U') {

                vowel++;

            } else if (c == ' ') {

                space++;

            } else if (c >= 'A' && c <= 'Z') {

                consonant++;
            }
        }

        return new int[]{vowel, consonant, space};
    }
}
