package com.wisssin.prefixsum;

/**
 * Given an array of size N (initially all zeros or with existing values),
 * and Q queries each with (L, R, X), add X to all elements from index L to R.
 *
 * Approach: Difference Array
 * 1. Create difference array d[] where d[L] += X and d[R+1] -= X
 * 2. Take prefix sum of d[] to get the final additions
 * 3. If original array is non-zero, add the prefix sum result to original array
 *
 * TC: O(N + Q)  SC: O(N)
 */
public class RangeUpdateDifferenceArray {

    /**
     * Applies all range update queries to the array and returns the result.
     *
     * @param n       size of the array
     * @param queries each query is {L, R, X} meaning add X to elements from L to R
     * @return the resulting array after all updates
     */
    public static int[] applyUpdates(int n, int[][] queries) {
        int[] diff = new int[n + 1]; // extra space to handle R+1 == n

        // Step 1: Build difference array
        for (int[] q : queries) {
            int L = q[0], R = q[1], X = q[2];
            diff[L] += X;
            if (R + 1 < n) {
                diff[R + 1] -= X;
            }
        }

        // Step 2: Prefix sum on difference array to get final values
        int[] result = new int[n];
        result[0] = diff[0];
        for (int i = 1; i < n; i++) {
            result[i] = result[i - 1] + diff[i];
        }

        return result;
    }

    /**
     * Applies range updates on an existing non-zero array.
     */
    public static int[] applyUpdatesOnArray(int[] arr, int[][] queries) {
        int n = arr.length;
        int[] additions = applyUpdates(n, queries);
        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            result[i] = arr[i] + additions[i];
        }
        return result;
    }

    public static void main(String[] args) {
        // Example 1: Array initially all zeros, size 5
        int n = 5;
        int[][] queries = {
                {1, 3, 2},  // add 2 to indices 1..3
                {2, 4, -1}, // add -1 to indices 2..4
                {0, 2, 1}   // add 1 to indices 0..2
        };

        int[] result = applyUpdates(n, queries);
        System.out.print("Result (zero-init): ");
        printArray(result);

        // Example 2: Non-zero initial array
        int[] arr = {4, 2, 1, 2, 6};
        int[] result2 = applyUpdatesOnArray(arr, queries);
        System.out.print("Result (non-zero):  ");
        printArray(result2);
    }

    private static void printArray(int[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            if (i > 0) sb.append(", ");
            sb.append(arr[i]);
        }
        sb.append("]");
        System.out.println(sb);
    }
}
