package com.CompetativeJava.Basics.PracticeQuestions.ConditionalStatements;

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {

        Scanner scanner =  new Scanner(System.in);

        System.out.print("Enter a number: ");   // 34567 -- > 76543
        int number = scanner.nextInt();

        int result = 0;

        while (number > 0){
            int reminder = number % 10;
            if (reminder >=0 ){
                result = result * 10 + reminder;
            }
            number /= 10;
        }
        System.out.println("Reversed number : " + result);

    }
}
