package com.learn.arrays;

public class SecondLargestOptimized {

    public static void main(String[] args) {

        int[] inputArray = {1, 2, 37, 987, 7529, -45, -56421, 0, 52987, 23 , 45 };
        System.out.println("The second largest element in an array : "+secondLargest(inputArray,inputArray.length) );
    }

    public static int secondLargest(int[] arr, int n){
        int largest = arr[0];
        int secondLargest = Integer.MIN_VALUE;

        for (int i =0 ; i < n ; i ++){
            if (arr[i] > largest){
                secondLargest = largest;
                largest = arr[i];
            }
            else if(arr[i] < largest && arr[i] > secondLargest) {
                secondLargest = arr[i];
            }
        }

        return secondLargest;

    }
}
