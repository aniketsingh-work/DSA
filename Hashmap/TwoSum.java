import java.util.HashMap;
import java.util.Scanner;

/*
 * Problem 5: Two Sum Problem
 * Given an array and a target sum, find two indices such that their
 * values add up to the target.
 * 
 * Approach: Iterate through the array. For each element, check if
 * (target - current_element) already exists in the HashMap. If yes,
 * return both indices. Otherwise, store the current element with its index.
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */
public class TwoSum {

    public static int[] twoSum(int[] nums, int target) {
        // Map: element value -> its index
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }

            map.put(nums[i], i);
        }

        return new int[]{}; // No solution found
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();
        int[] nums = new int[n];

        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        System.out.print("Enter the target sum: ");
        int target = sc.nextInt();

        int[] result = twoSum(nums, target);

        if (result.length == 2) {
            System.out.println("Indices: [" + result[0] + ", " + result[1] + "]");
            System.out.println("Values:  " + nums[result[0]] + " + " + nums[result[1]]
                    + " = " + target);
        } else {
            System.out.println("No two sum solution found.");
        }

        sc.close();
    }
}
