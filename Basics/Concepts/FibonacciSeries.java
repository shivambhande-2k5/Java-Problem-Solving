package com.CompetativeJava.Basics.Concepts;

import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter n: "); // index of the fibo series
        int n = scanner.nextInt();

        int first = 0;
        int second = 1;

        if (n == 0) {
            System.out.println(0);
        }
        else if (n == 1) {
            System.out.println(1);
        }
        else {
            for (int i = 2; i <= n; i++) {
                int third = first + second;

                first = second;
                second = third;
            }

            System.out.println(second);
        }
    }
}
