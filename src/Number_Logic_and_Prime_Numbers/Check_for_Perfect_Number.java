package Number_Logic_and_Prime_Numbers;

public class Check_for_Perfect_Number {

    public boolean isPerfect(int n) {

        if (n <= 1) return false;

        int ans = 0;

        for( int i = 1 ; i < n ; i++ ){

            if(n % i == 0) ans += i;

        }

        return ans == n;
    }

    /**
     * Checks if a number is a perfect number.
     *
     * Optimization:
     * Iterates only up to sqrt(n) because divisors always come in pairs.
     * If 'i' is a divisor, then 'n / i' is also a divisor. This drastically
     * reduces the number of operations for large inputs.
     *
     * Example for n = 36:
     * When i = 2, it adds 2 and (36 / 2 = 18) to the sum. Loop stops at i = 6.
     *
     * Time Complexity:  O(sqrt(n)) - significantly faster than brute-force O(n)
     * Space Complexity: O(1)
     */

    /* * DRY RUN EXAMPLES:
     *
     * Example 1: n = 6 (Perfect Number) -> Expected: true
     * - Initial: ans = 1
     * - i = 2: (6 % 2 == 0) -> True.
     *          ans += 2 -> ans = 3
     *          (2 * 2 != 6) -> True. ans += (6 / 2) -> ans = 3 + 3 = 6
     * - i = 3: (3 * 3 <= 6) -> False. Loop ends.
     * - Return: (6 == 6) -> returns true
     *
     * Example 2: n = 12 (Non-Perfect Number) -> Expected: false
     * - Initial: ans = 1
     * - i = 2: (12 % 2 == 0) -> True.
     *          ans += 2 -> ans = 3
     *          (2 * 2 != 12) -> True. ans += (12 / 2) -> ans = 3 + 6 = 9
     * - i = 3: (3 * 3 <= 12) -> True. (12 % 3 == 0) -> True.
     *          ans += 3 -> ans = 12
     *          (3 * 3 != 12) -> True. ans += (12 / 3) -> ans = 12 + 4 = 16
     * - i = 4: (4 * 4 <= 12) -> False. Loop ends.
     * - Return: (16 == 12) -> returns false*/

    /*public boolean isPerfect(int n) {
        if (n <= 1) return false; // 1 and negative numbers are not perfect

        int ans = 1; // 1 is always a divisor for n > 1

        // Loop stops when i * i > n (effectively checking up to sqrt(n))
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                ans += i; // Add the smaller divisor

                if (i * i != n) {
                    ans += n / i; // Add the companion divisor (e.g., if i=2, add n/2)
                }
            }
        }
        return ans == n;
    }*/

}
