package com.CompetativeJava.Basics.PracticeQuestions.Arrays.Basics;

import java.util.Arrays;

public class CheckSorted {

    static boolean isAscending(int[] arr){
        int start = arr[0] ;

        for (int i = 1; i < arr.length; i++){
            if (start < arr[i]){
                start = arr[i];
            }
            if (arr[i-1] > arr[i]){
                return false;
            }
            if (arr == null || arr.length == 0){
                return true;
            }
        }
        return true;
    }
    public static void main(String[] args){
        int[] arr = {0,12,34,34,63412,4};
        System.out.println(isAscending(arr));
    }
}
