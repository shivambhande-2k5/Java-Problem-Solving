package com.CompetativeJava.Basics.PracticeQuestions.Arrays;

public class MinimumCostToMoveChips_i {

    static int counts(int[] nums){
        int evenCount = 0;
        int oddCount = 0;
        for (int i = 0; i < nums.length; i++){
            if (i % 2 == 0){
                evenCount ++;

            }else{
                oddCount ++;
            }
        }
        return oddCount;
    }
    public static void main(String[] args) {
        int[] nums = {1,2,3};
        System.out.println(counts(nums));

    }
}
