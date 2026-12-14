package com.CompetativeJava.Basics.PracticeQuestions.Methods;

import java.util.Scanner;

public class ArmStrongNumber {
    static boolean armsStrongNumber(int num){
        int original = num;
        int ans = 0;

        while(num>0){
            int reminder = num % 10;
            num = num/10;
            ans = ans + reminder*reminder*reminder;
        }
        return ans == original;
    }

    public static void main(String[] args) {

        // 153 -> 1^3 + 5^3 + 3^3 = 153 (i/p == o/p then it is an Armstrong number)

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number : ");
        int num = scanner.nextInt();

        System.out.print(armsStrongNumber(num));

    }
}
