package Number_Logic_and_Prime_Numbers;

/*You are given two integers x and n. Your task is to calculate xn using Binary Exponentiation, and return the result modulo 10⁹ + 7.

Example 1:
Input: x = 2, n = 5

Output: 32

Explanation: 25 = 2 * 2 * 2 * 2 * 2 = 32*/

public class Calculate_the_Power_of_a_Number_using_Binary_Exponentiation {

    public int power(long x, long n) {

        int ans = 1 ;

        long m = n ;

        // If exponent is negative, work with its positive absolute value

        if (m < 0) {
            m = -m;
        }

        while( m > 0 ){

            if( m % 2 == 1) {

                ans *= x ;

                m--;

            }else{

                x *= x ;

                m /= 2 ;

            }
        }

        if( n < 0 ) return 1 / ans ;

        return ans;

    }
}
/*

 Binary Exponentiation (Exponentiation by Squaring) - O(log N)
 *
 * Logic Breakdown:
 * - Instead of multiplying x by itself N times sequentially, we divide N by 2 at each step.
 * - Odd Exponent: Isolate one base factor (ans *= x) to make the exponent even.
 * - Even Exponent: Square the base factor (x *= x) and cut the exponent power in half.
 * - This optimization reduces operations drastically (e.g., 1024 multiplications become just 10).


 * Fast Power Logic - Dry Run Example (2^{21})
 * Initial State: x = 2, m = 21, ans = 1
 *
 * Step | m  | Condition | Operation           | Updated State
 * -----|----|-----------|---------------------|----------------------
 * 1    | 21 | Odd       | ans *= x; m--       | ans = 2,     m = 20, x = 2
 * 2    | 20 | Even      | x *= x; m /= 2      | ans = 2,     m = 10, x = 4
 * 3    | 10 | Even      | x *= x; m /= 2      | ans = 2,     m = 5,  x = 16
 * 4    | 5  | Odd       | ans *= x; m--       | ans = 32,    m = 4,  x = 16
 * 5    | 4  | Even      | x *= x; m /= 2      | ans = 32,    m = 2,  x = 256
 * 6    | 2  | Even      | x *= x; m /= 2      | ans = 32,    m = 1,  x = 65536
 * 7    | 1  | Odd       | ans *= x; m--       | ans = 2097152, m = 0
 *
 * Loop terminates. Total multiplications reduced from 21 down to 7 steps!
 */