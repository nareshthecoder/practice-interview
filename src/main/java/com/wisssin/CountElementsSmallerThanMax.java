package com.wisssin;

public class CountElementsSmallerThanMax {

    public static void main(String[] args) {
        int[] arr = {2, 8, 5, 8, 1, 3}; 
        System.out.println("Result: " + optimumSolution(arr));
    }

    /**
     * Optimum Solution (O(N) Time, O(1) Space).
     * The logic is that only the maximum element(s) in the array do not have
     * any element strictly greater than them. By finding the max and its frequency,
     * the answer is simply the total length minus the max's frequency.
     */
    public static int optimumSolution(int[] arr) {
        if (arr == null || arr.length == 0) return 0;

        int max = arr[0];
        int maxCount = 0;

        for (int num : arr) {
            if (num > max) {
                max = num;
                maxCount = 1;
            } else if (num == max) {
                maxCount++;
            }
        }

        return arr.length - maxCount;
    }
}
