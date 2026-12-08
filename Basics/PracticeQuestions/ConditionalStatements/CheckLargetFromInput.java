package com.CompetativeJava.Basics.PracticeQuestions.ConditionalStatements;

import java.util.Scanner;

public class CheckLargetFromInput {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();
        int max = a ;

        if (b > max){
            max = b;
            System.out.println("Max : " + max);
        }
        else if (c > max){
            max = c;
            System.out.println("Max : " + max);
        }
    }
}
