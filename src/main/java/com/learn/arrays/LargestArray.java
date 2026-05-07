package com.learn.arrays;

public class LargestArray {

    public static void main(String[] args) {

        int[] arr = {1,2,3,8,89,56467,98609,98798};
        System.out.println("The largest element is : " + findLargest(arr, arr.length));

    }

    public static int findLargest(int[] elearray, int n){

        int largest = elearray[0];

        for (int i =1; i < n; i++) {
            if(elearray[i] > largest){
                largest = elearray[i];
            }
        }

        return largest;
    }

}
