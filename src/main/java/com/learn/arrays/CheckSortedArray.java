package com.learn.arrays;

public class CheckSortedArray {

    public static void main(String[] args) {
        int[] arr = {1,2,3,8,89,56467,98609,98798};
        System.out.println("The largest element is : " + checkForSortedArray(arr, arr.length));
    }

    public static boolean checkForSortedArray (int[] arr, int n){

        for (int i = 1 ;  i < n ; i++){
            if(arr[i] >= arr[i-1]){
            }
            else {
                return false;
            }

        }
        return true;
    }
}
