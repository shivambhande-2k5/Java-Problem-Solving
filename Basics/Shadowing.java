package com.CompetativeJava.Basics;

public class Shadowing {

    static int age = 22;
    static int marks = 88;

    public static void main (String[] args){
        System.out.println(age);   // 22

        int age = 35;
        System.out.println(age);   // 35

        int marks;
//        System.out.print(marks); // error because you must initialize the value first after declaring variable.
        marks = 90;
        System.out.println(marks); // 90

        display();
    }

    static void display() {
        System.out.println(age);  // 22
    }
}
