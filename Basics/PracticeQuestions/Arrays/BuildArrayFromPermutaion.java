package com.CompetativeJava.Basics.PracticeQuestions.Arrays;

import java.util.Arrays;

public class BuildArrayFromPermutaion {
    static int[] solution(int[] nums) {

        int[] array = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            array[i] = nums[nums[i]];
        }
        return array;
    }
    public static void main(String[] args) {
        int[] nums = {0, 2, 1, 5, 3, 4};
        int[] sol = solution(nums);
        System.out.println(Arrays.toString(sol));
    }
}
