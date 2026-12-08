package com.CompetativeJava.Basics;

import java.util.Scanner;

public class NestedSwitch {
    public static void main(String[] args) {

        // Switch cases inside a switch

        Scanner scanner = new Scanner(System.in);

        switch (scanner.nextInt()){
            case 1:
                System.out.println("Shivam Bhande");
                switch("ENTC"){
                    case "IT":
                        System.out.println("IT Department");
                        break;
                    case "ENTC":
                        System.out.println("ENTC Department");
                        break;
                }
            break;
            default:
                System.out.println("Invalid input");
        }
    }
}
