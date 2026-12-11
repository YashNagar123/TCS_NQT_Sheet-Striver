package Number_Logic_and_Prime_Numbers;

/*Given an integer num, repeatedly add all its digits until
 the result has only one digit, and return it.

Example 1:
Input : num = 529

Output : 7

Explanation : In first iteration the digits sum will be = 5 + 2 + 9 => 16

In second iteration the digits sum will be 1 + 6 => 7.

Now single digit is remaining , so we return it.*/

public class Sum_of_Digits_in_a_Given_Number {

    public int addDigits(int num) {

        while (((int) Math.log10(Math.abs(num)) + 1) > 1) {
            int sum = 0;
            int t = num;

            while (t > 0) {
                int digit = t % 10;
                sum += digit;
                t /= 10;
            }

            num = sum; //
        }

        return num;
    }
}
