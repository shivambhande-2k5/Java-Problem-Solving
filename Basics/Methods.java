package com.CompetativeJava.Basics;

public class Methods {

//    static String greet (String message, String name){
//        String greeting = message + " " +name ;
//        return greeting;

    static void swap (int a, int b){
        int temp = a;
        a = b;
        b = temp;
    }

    public static void main(String[] args){

//        System.out.println(greet("Hello" , "Shivam Bhande"));
//        System.out.println(greet("Hello" , "Shubham Patil"));
        int a = 10;
        int b = 20;
        swap(a,b);
    }
}
