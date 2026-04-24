package com.wisssin;

import java.util.Arrays;

public class RotateKElements {
    public static void main(String[] args) {
        int[] arr = new int[]{1, 2, 3, 4, 5, 6, 7, 8};
        int k = 13;
        System.out.println(Arrays.toString(arr));

        reverseArray(arr,0, k%arr.length);
        System.out.println(Arrays.toString(arr));

        reverseArray(arr,k,arr.length);
        System.out.println(Arrays.toString(arr));
    }

    public static void reverseArray(int[] arr,int i, int k) {

        int l = i, r = k - 1;
        while (l < r) {
            int swap = arr[l];
            arr[l] = arr[r];
            arr[r] = swap;
            l++;
            r--;
        }



    }

}
