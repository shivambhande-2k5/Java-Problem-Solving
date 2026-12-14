package com.CompetativeJava.Basics;

import java.util.Arrays;
import java.util.Scanner;

public class TwoDArrays {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Fixed Columns Size
        int[][] nums = new int[2][2];

        // input
        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums[i].length; j++){
                nums[i][j]= scanner.nextInt();
            }
        }

        // output
        for (int i = 0; i < nums.length; i++) {
           System.out.println(Arrays.toString(nums[i]));

           //Check file ColNoFixed
        }
    }
}
