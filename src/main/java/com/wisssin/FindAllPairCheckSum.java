package com.wisssin;

import java.util.HashSet;
import java.util.Set;

public class FindAllPairCheckSum {

    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 7, 4, 1};
        int targetSum = 5;
        
        System.out.println("Optimum Solution:");
        optimumSolution(arr, targetSum);
        
        System.out.println("\nBrute Force Solution:");
        bruteforcemethod(arr, targetSum);
    }

    private static void optimumSolution(int[] arr, int targetSum) {
        // A HashSet is more optimal here since we don't need to store the index of elements
        Set<Integer> seenNumbers = new HashSet<>();

        for (int num : arr) {
            int complement = targetSum - num;
            
            if (seenNumbers.contains(complement)) {
                System.out.printf("Pair found: (%d, %d)\n", num, complement);
                // Remove the complement to avoid reusing it if there are duplicates
                seenNumbers.remove(complement);
            } else {
                seenNumbers.add(num);
            }
        }
    }

    private static void bruteforcemethod(int[] arr, int targetSum) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == targetSum) {
                    System.out.printf("Pair found: (%d, %d)\n", arr[i], arr[j]);
                }
            }
        }
    }
}
