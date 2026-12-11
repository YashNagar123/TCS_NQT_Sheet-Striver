package Number_Logic_and_Prime_Numbers;

/*You are given a string s representing a large non-negative integer,
 return true if it is divisible by 9, otherwise return false.

Due to the large size of the number, you cannot store it in standard numeric
 data types like int, long, or long long. You must process it as a string.

A number is divisible by 9 if and only if the sum of its digits is divisible by 9.

Example 1:
Input: s = "69354"

Output: true

Explanation: 6+9+3+5+4 = 27, which is divisible by 9.*/

public class Check_if_a_Large_Number_is_Divisible_by_9 {

    public boolean isDivisibleBy9(String s) {

        if (s == null || s.isEmpty()) {
            return false;
        }

        int digitSum = 0;

        for (int i = 0; i < s.length(); i++) {

            // Fast char-to-int conversion by subtracting the ASCII value of '0'
            digitSum += s.charAt(i) - '0';
        }

        return digitSum % 9 == 0;
    }
}
