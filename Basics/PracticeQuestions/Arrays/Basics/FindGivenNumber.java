package com.CompetativeJava.Basics.PracticeQuestions.Arrays.Basics;

public class FindGivenNumber {

    static int solution (int[] arr, int num){

        for (int i = 0; i < arr.length; i++){
            if (arr[i] == num){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        int[] arr = {324,5,3414,5,23,41,2,346,35,6};
        System.out.println(solution(arr, 5345));
    }
}
