package com.wisssin;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class RemoveDuplicatesFromSortedArray {
    public static void main(String[] args) {

        int[] arr = {1, 1, 2, 2, 3,4,5,6,6,7,8,9,9};

        int n = arr.length;
        int i = 0;
        for(int j=0;j<n;j++){
            if(arr[i] != arr[j]){
                i++;
                arr[i] = arr[j];
            }
        }
        for(int k=0;k<=i;k++){
            System.out.print(arr[k]+" ");
        }
    }
}
