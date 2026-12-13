package Number_Logic_and_Prime_Numbers;

import java.util.ArrayList;
import java.util.Arrays;

/*Given an integer n, determine whether it can be expressed as the sum of two prime numbers.

You must return true if such a pair exists, otherwise return false.

Example 1:
Input: n = 74

Output: True

Explanation: 74 = 71 + 3, and both 71 and 3 are prime numbers.

Example 2:
Input: n = 11

Output: False

Explanation: There are no two prime numbers whose sum is 11.*/

public class Express_Number_as_Sum_of_Two_Primes {

    public boolean isSumOfTwoPrimes(int n) {

        ArrayList<Integer> list = new ArrayList<>();

        // if( n <= 1 ) return list;

        boolean[] isPrime = new boolean[ n + 1 ];

        Arrays.fill( isPrime , true );

        isPrime[0] = false;
        isPrime[1] = false;

        for( int i = 2 ; i * i <= n ; i++){

            if( isPrime[i] ){

                for( int j = i * i ; j <= n ; j += i ){

                    isPrime[j] = false;
                }
            }
        }

        for( int i = 0 ; i <= n ; i++ ){

            if( isPrime[i] ) list.add(i);
        }

        for( int i = 0 ; i <= n ; i++ ){

            if( isPrime[i] && list.contains( n - i )) return true;
        }

        /*

        // O(1) Check using the boolean array instead of list.contains()
        // Only loop up to n / 2 to avoid redundant pair checking

        for (int i = 2; i <= n / 2; i++) {
            if (isPrime[i] && isPrime[n - i]) {
                return true;
            }
        }

        */

        return false;

    }
}
