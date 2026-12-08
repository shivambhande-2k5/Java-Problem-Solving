package com.CompetativeJava.Basics.PracticeQuestions.ConditionalStatements;

import java.util.Scanner;

public class TypeCheckOfChar {
    public static void main(String[] args){

        // Q. Check if the char is UpperCase or LowerCase

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a character: ");
        char ch = scanner.next().trim().charAt(0);

        if (ch >= 'a' && ch <= 'z'){
            System.out.print("Lowercase");
        }else {
            System.out.print("Uppercase");
        }

    }
}
