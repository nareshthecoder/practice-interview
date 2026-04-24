package com.wisssin;

public class PrintAllSubArray {
    public static void main(String[] args) {
        int[] arr =  { 2, 3, 1, 5 };
                //new int[]{1, 5, 9, 10, 11, 13, 15, 17, 19, 21};

        System.out.println("Brute Force Solution Total: " + bruteForceSubArraySum(arr));
        System.out.println("Optimized Solution Total: " + optimizedSubArraySum(arr));
    }

    /**
     * Optimized O(N) solution to find the sum of all subarrays.
     * Each element arr[i] appears in (i + 1) * (n - i) subarrays.
     */
    private static long optimizedSubArraySum(int[] arr) {
        long totalSum = 0;
        int n = arr.length;
        
        for (int i = 0; i < n; i++) {
            // Number of subarrays containing arr[i]
            long occurrences = (long) (i + 1) * (n - i);
            totalSum += arr[i] * occurrences;
        }
        return totalSum;
    }

    /**
     * Brute Force O(N^2) solution to find the sum of all subarrays.
     * (Improved from O(N^3) by keeping a running sum for the inner loop)
     */
    private static long bruteForceSubArraySum(int[] arr) {
        long totalSum = 0;
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            long currentSubArraySum = 0;
            for (int j = i; j < n; j++) {
                currentSubArraySum += arr[j];
                totalSum += currentSubArraySum;
            }
        }
        return totalSum;
    }
}
