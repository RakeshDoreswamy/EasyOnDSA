package com.learn.arrays;

public class LeftRotationByOnePlace {

    public static void main(String[] args) {
        int[] arr = {1,2,3,8,89,56467,98609,98798};
        leftRotateByOncePlace(arr, arr.length);
    }

    public static void leftRotateByOncePlace(int[] arr, int n){

        int temp = arr[0];

        for (int i = 1; i < n; i++){
            arr[i-1] = arr[i];
        }
        arr[n-1]=temp;

        for (int a : arr){
            System.out.println(a);
        }
    }
}
