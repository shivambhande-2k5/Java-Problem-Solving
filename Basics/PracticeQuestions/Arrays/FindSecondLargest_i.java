package com.CompetativeJava.Basics.PracticeQuestions.Arrays;

public class FindSecondLargest_i {
    static void swap(int[] arr, int a ,int b){
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
    static int secondLargest(int[] arr){
        int start = arr[0];
        int end  = arr[arr.length-1];
        for(int i = 1; i < arr.length; i++){
//           if(start)
        }
        return 0;
    }
    public static void main (String[] args) {
        int[] arr = {42,34,31,1,4};
        System.out.println(secondLargest(arr));
    }
}
