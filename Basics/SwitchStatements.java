package com.CompetativeJava.Basics;

import java.util.Scanner;

public class SwitchStatements {
    public static void main (String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the name of fruit: ");
        String name = scanner.next();
//
//        if (name.equals("Apple")){
//            System.out.println("A sweet red fruit");
//        }
//
//        if (name.equals("Mango")){
//            System.out.println("King of Fruits");
//        }

//        switch(name) {
//            case "Apple":
//                System.out.println("Apple");
//                break;
//            case "Orange":
//                System.out.println("A round orange Colored fruit");
//                break;
//            case "Banana":
//                System.out.println("A long yellow fruit");
//             break;
//            case "Watermelon":
//                System.out.println("A huge green fruit");
//                break;
//            default:
//                System.out.println("Invalid fruit");
//        }

        // Enhanced switch case
//        switch (name){
//            case "Apple" -> System.out.println("Red sweet fruit");
//            case "Orange" -> System.out.println("a round orange colored fruit");
//            case "Watermelon" -> System.out.println("A big green round fruit");
//            case "Pineapple" -> System.out.println("A yellow Sweet fruit");
//            case "Strawberry" -> System.out.println("A small unique red fruit");
//            case "Mango" -> System.out.println("The king of fruits");
//            default -> System.out.println("Invalid Input");
//        }

        int day = scanner.nextInt();

        switch(day){
            case 1:
            case 2:
            case 3:
            case 4:
            case 5 :
                System.out.println("Weekdays");
                break;
            case 6:
            case 7:
                System.out.println("Weekends");
                break;
        }

    }
}
