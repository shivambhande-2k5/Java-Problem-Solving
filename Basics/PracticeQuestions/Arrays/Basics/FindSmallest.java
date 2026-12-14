package com.CompetativeJava.Basics.PracticeQuestions.Arrays.Basics;

public class FindSmallest {

    static int solution(int[] arr) {
        int min = arr[0];

        for (int i = 0; i < arr.length; i++) {
            if  (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }

    public static void main(String[] args) {
        int[] arr = {324,5,3414,5,23,41,2,346,35,6};
        System.out.println(solution(arr));
    }
}
