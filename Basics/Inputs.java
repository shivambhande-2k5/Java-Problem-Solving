package com.CompetativeJava.Basics;

import java.util.Scanner;

public class Inputs {
    public static void main (String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your Full name: ");
        String fullName = scanner.nextLine();

        System.out.print("Enter your Roll number: ");
        short rollNo = scanner.nextShort();

        System.out.print("Your seat number is : " + (rollNo - 1));


    }
}
