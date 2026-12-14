package com.CompetativeJava.Basics;

import java.util.Scanner;

public class ColNoFixed {
    public static void main(String[] args){

//        Scanner scnaner = new Scanner(System.in);

        int[][] numbers = {
                {1,2,3,4,5},
                {6,7,8,9,10},
                {11,12,13,14,15}
        };

        for (int row = 0; row < numbers.length; row++){
            for (int col = 0; col <numbers[row].length; col++){
                System.out.print(numbers[row][col] + " ");
            }
            System.out.println();
        }
    }
}
