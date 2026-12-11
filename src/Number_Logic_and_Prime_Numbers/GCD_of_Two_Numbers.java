package Number_Logic_and_Prime_Numbers;

/*You are given two integers n1 and n2. You need find the Greatest Common Divisor (GCD) of the two given numbers. Return the GCD of the two numbers.

The Greatest Common Divisor (GCD) of two integers is the largest positive integer that divides both of the integers.

Example 1:
Input: n1 = 4, n2 = 6

Output: 2

Explanation: Divisors of n1 = 1, 2, 4, Divisors of n2 = 1, 2, 3, 6

Greatest Common divisor = 2.*/

public class GCD_of_Two_Numbers {

    public int GCD(int n1, int n2) {

        int min = Math.min(n1,n2);

        int ans = 0;

        for( int i = min ; i >= 1 ; i--){

            if( n1 % i == 0 && n2 % i == 0){
                ans = i;
                break;
            }

        }

        return ans;

    }
}
