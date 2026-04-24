package com.wisssin;

public class PrintSubArraysOfLengthK {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int k = 6;

        System.out.println("Subarrays of length " + k + " (Start Index, End Index):");
     //  printSubArrayIndices(arr, k);
        test();
    }

    /**
     * Prints the start and end indices of all subarrays of a specific length.
     *
     * @param arr The input array
     * @param k   The length of the subarrays
     */
    public static void printSubArrayIndices(int[] arr, int k) {
        int len = arr.length;

        // If k is greater than the array length, no such subarrays exist
        if (k > len || k <= 0) {
            System.out.println("Invalid subarray length k.");
            return;
        }

        // Loop from the first element to the last possible starting index
        for (int i = 0; i <= len - k; i++) {
            int startIndex = i;
            int endIndex = i + k - 1;
            System.out.printf("Start: %d, End: %d\n", startIndex, endIndex);
        }
    }
    public static void test(){

        int arr[] = new int[]{1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20};
                int k = 5;

        int n = arr.length;
        for(int i = 0; i < n-k; i++){
            System.out.println(i+" "+(i+k-1));

        }
    }
}
