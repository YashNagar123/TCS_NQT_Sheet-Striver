package Arrays_and_Rearrangement;

/*Given an array of integers nums containing n + 1 integers where each integer is in the range [1, n] inclusive,
there is only one repeated number in nums (but can repeated more than once), return this duplicate number.

You must not modify the array (assume it is read-only), and you must use only constant extra space.

Your algorithm should run in less than O(n²) time.

Example 1:
Input: nums = [1,3,4,2,2]

Output: 2

Example 2:
Input: nums = [3,1,3,4,2]

Output: 3*/



/* MY APPROACH nut it has O(n) Space Complexity

    Map<Integer,Integer> map = new HashMap<>();

        for (int num : nums) {

            int count = map.getOrDefault(num, 0) + 1;

            if (count > 1) {

                return num;
        }

        map.put(num, count);
    }

    return -1;*/

public class Find_the_Duplicate_Number {

    /*
     * Problem: Find the Duplicate Number (O(n) Time, O(1) Extra Space)
     *
     * Explanation (Floyd's Tortoise and Hare Cycle Detection):
     * 1. Treat each array value nums[i] as a pointer to the next index (i -> nums[i]).
     * 2. Since there are n + 1 numbers in the range [1, n], index 0 can never be reached
     *    from any index, and at least two indices point to the same value. This creates a
     *    linked-list-like path with a cycle, where the cycle entrance is the duplicate.
     * 3. Phase 1 (Detect Cycle): Start slow and fast at nums[0]. Move slow by 1 step
     *    (nums[slow]) and fast by 2 steps (nums[nums[fast]]) until they collide inside the cycle.
     * 4. Phase 2 (Find Entrance): Reset slow to nums[0] and keep fast at the collision point.
     *    Move both 1 step at a time; the point where they meet is the duplicate number.
     *
     * ====================================================================================
     * Dry Run: nums = [1, 3, 4, 2, 2]
     * Index mapping: 0 -> 1 -> 3 -> 2 -> 4 -> 2 (Cycle: 2 <-> 4, entrance = 2)
     *
     * Initial:
     *   slow = nums[0] = 1
     *   fast = nums[0] = 1
     *
     * Phase 1 (Find intersection inside cycle):
     *   Iteration 1:
     *     slow = nums[1] = 3
     *     fast = nums[nums[1]] = nums[3] = 2   (slow != fast)
     *   Iteration 2:
     *     slow = nums[3] = 2
     *     fast = nums[nums[2]] = nums[4] = 2   (slow == fast -> Collision at 2!)
     *
     * Phase 2 (Find cycle entrance):
     *   Reset: slow = nums[0] = 1, fast = 2
     *   Check: slow (1) != fast (2)
     *   Iteration 1:
     *     slow = nums[1] = 3
     *     fast = nums[2] = 4   (slow != fast)
     *   Iteration 2:
     *     slow = nums[3] = 2
     *     fast = nums[4] = 2   (slow == fast -> Entrance found at 2!)
     *
     * Result: Returns 2.
     * ====================================================================================
     */

    public int findDuplicate(int[] nums) {
        int slow = nums[0];
        int fast = nums[0];

        // Phase 1: Detect cycle intersection
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        // Phase 2: Locate cycle entrance (duplicate value)
        slow = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }

        return slow;
    }
}
