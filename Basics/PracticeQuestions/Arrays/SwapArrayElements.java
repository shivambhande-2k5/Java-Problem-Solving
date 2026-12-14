package com.CompetativeJava.Basics.PracticeQuestions.Arrays;

import java.util.Arrays;

public class SwapArrayElements {

    static void swap(int[] arr, int num1 , int num2){
        int temp = arr[num1];
        arr[num1] = arr[num2];
        arr[num2] = temp;
    }
    public static void main(String[] args){

        int[] arr = {1 ,2, 3, 4, 5, 6, 7, 8};
        swap(arr,3,6);

        System.out.println(Arrays.toString(arr));
    }
}
