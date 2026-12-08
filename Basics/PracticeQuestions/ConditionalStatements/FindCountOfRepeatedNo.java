package com.CompetativeJava.Basics.PracticeQuestions.ConditionalStatements;

import java.util.Scanner;

public class FindCountOfRepeatedNo {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");  // 13308
        int number = scanner.nextInt();

        System.out.print("Which number you want to count: ");
        int find = scanner.nextInt();         // 3

        int count = 0 ;
        while (number > 0){
            int reminder = number % 10;
            if (reminder == find){
                count++;
            }
            number = number / 10;
        }
        System.out.println(count);
    }
}
