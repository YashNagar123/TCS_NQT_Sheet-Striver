package Number_Logic_and_Prime_Numbers;

import java.util.ArrayList;
import java.util.Arrays;

/*You are given an integer n.

Print all the prime numbers till n (including n).

A prime number is a number that has only two divisors 1 and the number itself.

Example 1:
Input : n = 7

Output : [2, 3, 5, 7]

Explanation : The number 2 has only two divisors 1 and 2.

The number 3 has only two divisors 1 and 3.

The number 5 has only two divisors 1 and 5.

The number 7 has only two divisors 1 and 7.*/

public class Print_all_primes_till_N {

    public ArrayList<Integer> primeTillN(int n) {

        ArrayList<Integer> list = new ArrayList<>();

        if( n <= 1 ) return list;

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

        return list;

    }
}
/*
 * DRY RUN (Example with n = 10):
 * Outer loop runs while i * i <= 10 (checks i = 2 and i = 3).
 *
 * i = 2 (Prime):
 * - Inner loop starts at j = i * i (4)
 * - Marks multiples: 4, 6, 8, 10
 *
 * i = 3 (Prime):
 * - Inner loop starts at j = i * i (9)
 * - Marks multiples: 9 (skips 6, already marked by 2)
 *
 * i = 4:
 * - Breaks loop (4 * 4 > 10)
 *
 * Resulting primes remaining unmarked: 2, 3, 5, 7
 */

