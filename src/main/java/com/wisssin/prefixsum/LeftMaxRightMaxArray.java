package com.wisssin.prefixsum;

/**
 * Given an array, build:
 * - left[i]  = max(arr[0], arr[1], ..., arr[i])       (prefix max)
 * - right[i] = max(arr[i], arr[i+1], ..., arr[N-1])   (suffix max)
 *
 * left[0] = arr[0],  left[i] = max(left[i-1], arr[i])
 * right[N-1] = arr[N-1],  right[i] = max(right[i+1], arr[i])
 *
 * TC: O(N)  SC: O(N)
 */
public class LeftMaxRightMaxArray {

    public static int[] buildLeftMax(int[] arr) {
        int n = arr.length;
        int[] left = new int[n];
        left[0] = arr[0];
        for (int i = 1; i < n; i++) {
            left[i] = Math.max(left[i - 1], arr[i]);
        }
        return left;
    }

    public static int[] buildRightMax(int[] arr) {
        int n = arr.length;
        int[] right = new int[n];
        right[n - 1] = arr[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            right[i] = Math.max(right[i + 1], arr[i]);
        }
        return right;
    }

    public static void main(String[] args) {
        int[] arr = {2, 6, 4, 3, 8, -1, 3, 2, 0};

        int[] leftMax = buildLeftMax(arr);
        int[] rightMax = buildRightMax(arr);

        System.out.print("arr:      ");
        printArray(arr);
        System.out.print("leftMax:  ");
        printArray(leftMax);
        System.out.print("rightMax: ");
        printArray(rightMax);

        // Expected leftMax:  [2, 6, 6, 6, 8, 8, 8, 8, 8]
        // Expected rightMax: [8, 8, 8, 8, 8, 3, 3, 2, 0]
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
