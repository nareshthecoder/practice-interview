package com.wisssin;

public class Solution {

    public int maxSubarraySum(int[] arr, int k) {
        if (arr == null || arr.length == 0 || k <= 0 || k > arr.length) {
            throw new IllegalArgumentException("k must be between 1 and arr.length, and arr must not be null/empty");
        }

        int windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        int maxSum = windowSum;
        for (int i = k; i < arr.length; i++) {
            windowSum = windowSum - arr[i - k] + arr[i];
            maxSum = Math.max(maxSum, windowSum);
        }

        return maxSum;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8};
        int k = 6;

        int result = solution.maxSubarraySum(arr, k);
        System.out.println("Max subarray sum of length " + k + " = " + result);
    }
}

