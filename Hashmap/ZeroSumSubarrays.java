import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

/*
 * Problem 1: Find All Subarrays with Zero Sum
 * Given an array, find all subarrays whose elements sum up to zero.
 * 
 * Approach: Use a HashMap to store cumulative sum and the list of indices
 * where that sum occurred. If a cumulative sum repeats, it means the
 * subarray between those two indices has a zero sum.
 * 
 * Time Complexity: O(n^2) in worst case (many zero-sum subarrays)
 * Space Complexity: O(n)
 */
public class ZeroSumSubarrays {

    public static List<int[]> findZeroSumSubarrays(int[] arr) {
        List<int[]> result = new ArrayList<>();
        // Map: cumulative sum -> list of indices where this sum occurred
        HashMap<Integer, List<Integer>> sumMap = new HashMap<>();

        // Initialize: sum 0 occurs at index -1 (before array starts)
        sumMap.put(0, new ArrayList<>());
        sumMap.get(0).add(-1);

        int cumulativeSum = 0;

        for (int i = 0; i < arr.length; i++) {
            cumulativeSum += arr[i];

            if (sumMap.containsKey(cumulativeSum)) {
                // For each previous occurrence of this sum, we found a zero-sum subarray
                List<Integer> prevIndices = sumMap.get(cumulativeSum);
                for (int startIdx : prevIndices) {
                    result.add(new int[]{startIdx + 1, i});
                }
            }

            // Add current index to the list for this sum
            sumMap.computeIfAbsent(cumulativeSum, k -> new ArrayList<>()).add(i);
        }

        return result;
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

        List<int[]> subarrays = findZeroSumSubarrays(arr);

        if (subarrays.isEmpty()) {
            System.out.println("No zero-sum subarrays found.");
        } else {
            System.out.println("Zero-sum subarrays found (start index, end index):");
            for (int[] sub : subarrays) {
                System.out.print("  [" + sub[0] + " to " + sub[1] + "] -> { ");
                for (int i = sub[0]; i <= sub[1]; i++) {
                    System.out.print(arr[i] + (i < sub[1] ? ", " : ""));
                }
                System.out.println(" }");
            }
        }

        sc.close();
    }
}
