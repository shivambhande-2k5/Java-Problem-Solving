package com.CompetativeJava.Basics.PracticeQuestions.Arrays.Basics;

public class PrintAvg {

    static double solution(int[] arr) {
        double total = 0;
        for (int i = 0; i< arr.length; i++) {
            total += arr[i];
        }
        double avg = total / arr.length;
        return avg;
    }
    public static void main(String[] args) {
        int[] arr = {10,20,30,40, 342};
        double ans = solution(arr);
        System.out.println(ans);
    }
}
