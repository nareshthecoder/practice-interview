package com.wisssin.prefixsum;

/**
 * Given an array, find the length of the smallest subarray
 * which contains both the minimum and maximum elements of the array.
 *
 * Approach:
 * 1. Find global min and max of the array.
 * 2. If min == max, all elements are same, answer is 1.
 * 3. Traverse the array, track the last seen index of min and max.
 *    Whenever we see either min or max, check if we've seen the other before.
 *    If yes, update answer with (current index - last index of other + 1).
 *
 * TC: O(N)  SC: O(1)
 */
public class SmallestSubarrayWithMinMax {

    public static int findSmallestSubarray(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array must not be null or empty");
        }

        // Find global min and max
        int min = arr[0], max = arr[0];
        for (int val : arr) {
            min = Math.min(min, val);
            max = Math.max(max, val);
        }

        // If all elements are the same
        if (min == max) {
            return 1;
        }

        int lastMinIdx = -1;
        int lastMaxIdx = -1;
        int ans = arr.length; // worst case: entire array

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == min) {
                lastMinIdx = i;
                if (lastMaxIdx != -1) {
                    ans = Math.min(ans, i - lastMaxIdx + 1);
                }
            }
            if (arr[i] == max) {
                lastMaxIdx = i;
                if (lastMinIdx != -1) {
                    ans = Math.min(ans, i - lastMinIdx + 1);
                }
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        // Example 1: {1, 2, 3, 1, 3, 4, 6, 4, 6}
        int[] arr1 = {1, 2, 3, 1, 3, 4, 6, 4, 6};
        System.out.println("Smallest subarray length: " + findSmallestSubarray(arr1));

        // Example 2: {2, 2, 6, 4, 5, 1, 5, 1, 4, 6}
        int[] arr2 = {2, 2, 6, 4, 5, 1, 5, 1, 4, 6};
        System.out.println("Smallest subarray length: " + findSmallestSubarray(arr2));

        // Example 3: {1, 2, 3, 1, 3, 4, 3}
        int[] arr3 = {1, 2, 3, 1, 3, 4, 3};
        System.out.println("Smallest subarray length: " + findSmallestSubarray(arr3));
    }
}
