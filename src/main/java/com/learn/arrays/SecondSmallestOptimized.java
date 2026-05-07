package com.learn.arrays;

public class SecondSmallestOptimized {

    public static void main(String[] args) {

        int[] inputArray = {1, 2, 37, 987, 7529, -45, -56421, 0, 52987, 23 , 45 };
        System.out.println("The second largest element in an array : "+secondSmallest(inputArray,inputArray.length) );
    }

    public static int secondSmallest(int[] arr, int n ){
      int smallest = arr[0];
      int secondSmallest = Integer.MAX_VALUE;

      for ( int i =0 ; i < n; i++){
          if(arr[i] < smallest){
              secondSmallest = smallest;
              smallest = arr[i];
          }
          else if (arr[i]!= smallest && arr[i] < secondSmallest){
              secondSmallest = arr[i];
          }
      }

      return secondSmallest;

    }
}
