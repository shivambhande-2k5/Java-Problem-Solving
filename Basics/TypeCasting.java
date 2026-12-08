package com.CompetativeJava.Basics;

// Changing datatype one to another is type casting

import java.util.Scanner;

public class TypeCasting {
    public static void main(String [] args){

        Scanner scanner = new Scanner(System.in);

        float num1 = scanner.nextFloat();  // Input float
        float num2 = scanner.nextFloat();  // Input float

        float addition = num1 + num2 ;
        System.out.println ("Addition is : "+ addition);  // Narrowing Casting

        double a = 2323.23234241;
        int b = (int) a;
        System.out.println (b);


    }
}
