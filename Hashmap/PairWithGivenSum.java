import java.util.HashMap;
import java.util.Scanner;

/*
 * Problem 2: Check for a Pair with Given Sum in an Array
 * Given an array and a target sum, find if there exists a pair of
 * elements whose sum is equal to the target.
 * 
 * Approach: Iterate through the array and for each element, check if
 * (target - current_element) already exists in the HashMap. If yes,
 * a valid pair is found. Otherwise, store the current element.
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */
public class PairWithGivenSum {

    public static boolean hasPairWithSum(int[] arr, int target) {
        // Map to store visited elements
        HashMap<Integer, Integer> visited = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];

            if (visited.containsKey(complement)) {
                System.out.println("Pair found: (" + complement + ", " + arr[i] + ") "
                        + "at indices (" + visited.get(complement) + ", " + i + ")");
                return true;
            }

            visited.put(arr[i], i);
        }

        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the target sum: ");
        int target = sc.nextInt();

        if (!hasPairWithSum(arr, target)) {
            System.out.println("No pair found with sum = " + target);
        }

        sc.close();
    }
}
