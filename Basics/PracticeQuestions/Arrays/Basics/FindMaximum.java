package com.CompetativeJava.Basics.PracticeQuestions.Arrays.Basics;

public class FindMaximum {

    static int solution (int[] arr) {

        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max ;
    }
    public static void main (String[] args) {
        int [] arr = {324,5,3414,5,23,41,2,346,35,6};
        System.out.println(solution(arr));
    }
}
