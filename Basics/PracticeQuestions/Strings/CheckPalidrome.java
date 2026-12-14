package com.CompetativeJava.Basics.PracticeQuestions.Strings;

import java.util.Scanner;
public class CheckPalidrome {

    static boolean checkPalindromeOrNot(String str) {
        int start = 0;
        int end = str.length() - 1;

        while (start < end) {
            if (str.charAt(start) != str.charAt(end)) {
                return false; // Exit immediately on mismatch
            }
            start++;
            end--;
        }
        return true; // All characters matched
    }
    public static void main (String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a string: ");
        String str = scanner.nextLine();
        System.out.println(checkPalindromeOrNot(str));

    }
}
