package com.learn.arrays;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicates {

    public static void main(String[] args) {
        int[] arr = {1,1,2,2,2,2,3,3,3,3,3,8,0,0,0};
        System.out.println("The number of unique elements in arrays are : " + removeDuplicates(arr, arr.length));

        int[] arr1 = {1,1,2,2,2,2,3,3,3,3,3,8,0,0,0};
        System.out.println("The number of unique elements in arrays are : " + removeDuplicatesWithSet(arr1, arr1.length));
    }

    public static int removeDuplicates (int[] arr, int n ){
        int i = 0;
        for (int j = 1; j<n ; j++){
            if(arr[i] != arr[j]){
                arr[i+1] = arr[j];
                i++;
            }
        }
        return i+1;
    }

    public static int removeDuplicatesWithSet(int[] arr, int n ){

        Set<Integer> intSet = new HashSet<>();

        for (int i =0; i<n ; i++){
            intSet.add(arr[i]);
        }

        for (int uniqueEle : intSet){
            System.out.println(uniqueEle);
        }

        int index = 0;
        for (int uniqueEle : intSet){
            arr[index] = uniqueEle;
            index++;
        }

        return index;
    }



}
