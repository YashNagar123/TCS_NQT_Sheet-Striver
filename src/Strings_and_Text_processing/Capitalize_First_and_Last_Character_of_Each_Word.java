package Strings_and_Text_processing;

/*You are given a string s consisting of one or more words separated by single spaces.
Your task is to capitalize the first and last character of each word in the string.

If a word contains only one character, capitalize that character.

Return the transformed string after applying the operation to all words.

Example 1:
Input: s = "take u forward is awesome"

Output: "TakE U ForwarD IS AwesomE"

Explanation: Each word's first and last characters are capitalized.

Example 2:
Input: s = "Take u Forward is Awesome"

Output: "TakE U ForwarD IS AwesomE"

Explanation: Already capitalized characters remain, others are capitalized.*/

public class Capitalize_First_and_Last_Character_of_Each_Word {

    public String capitalizeFirstLast(String s) {

        if (s == null || s.isEmpty()) {

            return s;
        }

        char[] arr = s.toCharArray();
        int n = arr.length;

        for(int i = 0 ; i < arr.length ; i++){

            char c = arr[i];

            if(c == ' '){

                if (i > 0) arr[i - 1] = Character.toUpperCase(arr[i - 1]);

                if (i < n - 1) arr[i + 1] = Character.toUpperCase(arr[i + 1]);
            }
        }

        arr[0] = Character.toUpperCase(arr[0]);
        arr[n-1] = Character.toUpperCase(arr[n-1]);

        return new String(arr);
    }
}
/*
    ================================================================================
    WHY WE NEED `if (i > 0)` AND `if (i < n - 1)`:
    ================================================================================
    When we find a space at index `i`, we want to capitalize:
      - The character right BEFORE the space (end of previous word) -> arr[i - 1]
      - The character right AFTER the space  (start of next word)   -> arr[i + 1]

    1. `if (i > 0)` (Left-Boundary Guard):
       - Prevents `i - 1` from becoming `-1` when a space is at index `0` (leading space).
       - Without it, `arr[0 - 1]` -> `arr[-1]` throws ArrayIndexOutOfBoundsException.

    2. `if (i < n - 1)` (Right-Boundary Guard):
       - Prevents `i + 1` from becoming `n` when a space is at index `n - 1` (trailing space).
       - Without it, `arr[(n - 1) + 1]` -> `arr[n]` throws ArrayIndexOutOfBoundsException.

    Note: What if there are two spaces in a row (e.g., "a  b")?
      - Character.toUpperCase(' ') safely returns ' ' without crashing.

    ================================================================================
    DRY RUN 1: Normal String -> s = "hi java" (n = 7)
    ================================================================================
    Indices:  0:'h'  1:'i'  2:' '  3:'j'  4:'a'  5:'v'  6:'a'

    Loop execution:
      i = 0 ('h'): not a space -> skip
      i = 1 ('i'): not a space -> skip
      i = 2 (' '): SPACE FOUND!
                   - Check `i > 0` (2 > 0 is TRUE):
                     arr[2 - 1] = arr[1] = Character.toUpperCase('i') -> 'I'
                   - Check `i < n - 1` (2 < 6 is TRUE):
                     arr[2 + 1] = arr[3] = Character.toUpperCase('j') -> 'J'
      i = 3..6   : none are spaces -> skip

    After loop (handle very first and very last characters of string):
      arr[0] = Character.toUpperCase('h') -> 'H'
      arr[6] = Character.toUpperCase('a') -> 'A'

    Final String: "HI JavA"

    ================================================================================
    DRY RUN 2: Leading & Trailing Spaces -> s = " go " (n = 4)
    ================================================================================
    Indices:  0:' '  1:'g'  2:'o'  3:' '

    Loop execution:
      i = 0 (' '): SPACE FOUND at start!
                   - Check `i > 0` (0 > 0 is FALSE) -> safely skips `arr[-1]` (NO CRASH!)
                   - Check `i < n - 1` (0 < 3 is TRUE):
                     arr[0 + 1] = arr[1] = Character.toUpperCase('g') -> 'G'
      i = 1 ('G'): not a space -> skip
      i = 2 ('o'): not a space -> skip
      i = 3 (' '): SPACE FOUND at end!
                   - Check `i > 0` (3 > 0 is TRUE):
                     arr[3 - 1] = arr[2] = Character.toUpperCase('o') -> 'O'
                   - Check `i < n - 1` (3 < 3 is FALSE) -> safely skips `arr[4]` (NO CRASH!)

    After loop:
      arr[0] = Character.toUpperCase(' ') -> ' '
      arr[3] = Character.toUpperCase(' ') -> ' '

    Final String: " GO "
    ================================================================================
*/