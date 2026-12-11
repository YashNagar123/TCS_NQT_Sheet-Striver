package Number_Logic_and_Prime_Numbers;

/*You are given two integers N and R representing the number of people and the number of available seats respectively. Your task is to find the number of permutations in which these N people can occupy the R seats.

Please provide your answer with mod of (109 + 7).

Example 1:
Input: N = 5, R = 3

Output: 60

Explanation: P(5, 3) = 5! / (5 - 3)! = 120 / 2 = 60*/

public class Permutations_in_which_N_people_can_occupy_R_seats {

    /*
     * APPROACH EXPLANATION (For Future Reference):
     *
     * 1. Why the traditional formula P(N,R) = N! / (N-R)! fails:
     *    - Calculating N! directly causes massive 'long' integer overflow (N > 20).
     *    - Applying modulo inside the factorial breaks the division step because
     *      (A / B) % mod != (A % mod) / (B % mod).
     *
     * 2. Optimized Solution Strategy:
     *    - Mathematically expand and cancel out the denominator:
     *      N! / (N-R)! simplifies to multiplying exactly R descending terms starting from N.
     *    - Example: P(5,3) = (5 * 4 * 3 * 2 * 1) / (2 * 1) = 5 * 4 * 3.
     *      { (2 * 1) of denominator , cuts the (2 * 1) of numerator }
     *    - Since we only use multiplication, we can safely apply the modulo operator
     *      at EVERY step to keep the running product small and completely prevent overflow.
     *
     * Time Complexity: O(R) | Space Complexity: O(1)
     */


    long permutations(int n, int r) {

        if (r > n) return 0;

        long ans = 1;
        long mod = 1000000007; // 10^9 + 7

        for (int i = 0; i < r; i++) {

            ans = (ans * (n - i)) % mod;
        }

        return ans;
    }
}
