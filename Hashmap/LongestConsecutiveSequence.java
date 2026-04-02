import java.util.HashMap;
import java.util.Scanner;

/*
 * Problem 3: Longest Consecutive Sequence
 * Given an unsorted array, find the length of the longest consecutive
 * elements sequence.
 * 
 * Approach: Store all elements in a HashMap. For each element, check if
 * it is the START of a sequence (i.e., element-1 does not exist in the map).
 * If it is, count consecutive elements forward.
 * 
 * Time Complexity: O(n) — each element is visited at most twice
 * Space Complexity: O(n)
 */
public class LongestConsecutiveSequence {

    public static int longestConsecutive(int[] arr) {
        if (arr.length == 0) return 0;

        // Store all elements in a HashMap for O(1) lookup
        HashMap<Integer, Boolean> map = new HashMap<>();
        for (int num : arr) {
            map.put(num, true);
        }

        int longestStreak = 0;
        int startOfLongest = 0;

        for (int num : arr) {
            // Only start counting if 'num' is the beginning of a sequence
            if (!map.containsKey(num - 1)) {
                int currentNum = num;
                int currentStreak = 1;

                // Count consecutive elements
                while (map.containsKey(currentNum + 1)) {
                    currentNum++;
                    currentStreak++;
                }

                if (currentStreak > longestStreak) {
                    longestStreak = currentStreak;
                    startOfLongest = num;
                }
            }
        }

        return longestStreak;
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

        int result = longestConsecutive(arr);
        System.out.println("Length of the longest consecutive sequence: " + result);

        // Also print the actual sequence
        HashMap<Integer, Boolean> map = new HashMap<>();
        for (int num : arr) {
            map.put(num, true);
        }
        for (int num : arr) {
            if (!map.containsKey(num - 1)) {
                int currentNum = num;
                int count = 0;
                while (map.containsKey(currentNum)) {
                    currentNum++;
                    count++;
                }
                if (count == result) {
                    System.out.print("Sequence: ");
                    for (int i = num; i < num + result; i++) {
                        System.out.print(i + (i < num + result - 1 ? " -> " : ""));
                    }
                    System.out.println();
                    break;
                }
            }
        }

        sc.close();
    }
}
