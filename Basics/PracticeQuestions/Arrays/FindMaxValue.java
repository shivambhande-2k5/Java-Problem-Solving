package com.CompetativeJava.Basics.PracticeQuestions.Arrays;

public class FindMaxValue {

    static int findMax (int[] arr){
        int max = 0;
        for (int i = 0; i <arr.length; i++){
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }
    public static void main(String[] args){

        int[] arr = {42,12,1};
        System.out.println(findMax(arr));
    }
}
