package com.CompetativeJava.Basics;

import java.util.Scanner;

public class Loops {
    public static void main(String [] args){


        // Print from 1 to n where n will be taken as input

        Scanner scanner = new Scanner (System.in);

        System.out.print("Enter the number: ");
        long num = scanner.nextInt();

        // For Loop
//
//        for (long i = 1; i <= num ; i++){
//            System.out.println(i);
//        }

        //  While Loops
        int a = 1 ;
        while (a <= num ){
            System.out.println(a);
            a++;
        }



    }
}
