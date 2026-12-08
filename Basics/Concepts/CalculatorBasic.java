package com.CompetativeJava.Basics.Concepts;

import java.util.Scanner;

public class CalculatorBasic {
    public static void main (String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true){

            System.out.print("\nEnter the operation: ");
            char operation = scanner.next().trim().charAt(0);

            if (operation == '+' || operation == '-' || operation == '*' || operation == '/' || operation == ('%')) {
                // Take 2 numbers
                System.out.print("Enter the first number: ");
                int a = scanner.nextInt();

                System.out.print("Enter the second number: ");
                int b = scanner.nextInt();

                if (operation == '+'){
                    System.out.println(a + b);
                }
                if (operation == '-'){
                    System.out.println(a - b);
                }
                if (operation == '*'){
                    System.out.println(a * b);
                }
                if (operation == '/'){
                    if (b != 0){
                        System.out.println(a / b);
                    }else {
                        System.out.println("Cannot divide by zero");
                    }
                }
                if (operation == '%'){
                    System.out.println(a % b);
                }

            }
            else if (operation == 'x' || operation == 'X'){
                break;
            }
            else {
                System.out.println("Invalid input");
            }
        }
    }
}
