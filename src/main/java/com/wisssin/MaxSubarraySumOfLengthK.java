package com.wisssin;

/**
 * Finds the maximum sum among all contiguous subarrays of a fixed length {@code k}.
 *
 * <p>This implementation uses a sliding window so each element is processed once.
 * The running window sum is stored in a {@code long} to reduce overflow risk when
 * adding many {@code int} values.
 */
public class MaxSubarraySumOfLengthK {

    public static void main(String[] args) {
        int[] arr = {2, 1, 5, 1, 3, 2};
        int k = 3;

        long maxSum = findMaxSubarraySum(arr, k);
        System.out.println("Maximum sum of subarray of length " + k + " is: " + maxSum);
    }

    /**
     * Returns the largest sum of any contiguous subarray with exact length {@code k}.
     *
     * <p>Example: for {@code arr = [2,1,5,1,3,2]} and {@code k = 3}, valid windows are
     * {@code [2,1,5]}, {@code [1,5,1]}, {@code [5,1,3]}, {@code [1,3,2]} and the method
     * returns {@code 9}.
     *
     * @param arr input array of integers
     * @param k required window length
     * @return maximum window sum across all contiguous windows of length {@code k}
     * @throws IllegalArgumentException if {@code arr} is null/empty, or if {@code k <= 0}
     *                                  or {@code k > arr.length}
     */
    public static long findMaxSubarraySum(int[] arr, int k) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array must not be null or empty.");
        }
        if (k <= 0 || k > arr.length) {
            throw new IllegalArgumentException("k must be between 1 and array length.");
        }

        long windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        long maxSum = windowSum;
        for (int right = k; right < arr.length; right++) {
            windowSum += arr[right] - arr[right - k];
            maxSum = Math.max(maxSum, windowSum);
        }

        return maxSum;
    }
}
