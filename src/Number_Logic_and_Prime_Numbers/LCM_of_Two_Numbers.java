package Number_Logic_and_Prime_Numbers;

/*You are given two integers n1 and n2. You need find the Lowest Common Multiple (LCM) of the two given numbers. Return the LCM of the two numbers.

The Lowest Common Multiple (LCM) of two integers is the lowest positive integer that is divisible by both the integers.

Example 1:
Input: n1 = 4, n2 = 6

Output: 12

Explanation: 4 * 3 = 12, 6 * 2 = 12.

12 is the lowest integer that is divisible both 4 and 6.*/

public class LCM_of_Two_Numbers {

    public int LCM(int n1, int n2) {

        // LCM(a, b) = (a * b) / GCD(a, b)

        int ans = 0;

        int total = n1 * n2 ;

        int max = Math.max( n1 , n2 );

        for(int i = max ; i <= total ; i++){ // here we can use i += max in place of i++ for optimization

            if( i % n1 == 0 && i % n2 == 0){

                ans = i;
                break;
            }
        }

        return ans;

    }
}
