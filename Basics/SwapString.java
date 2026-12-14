package com.CompetativeJava.Basics;

public class SwapString {

    static String swap(String name){
        name = "Shubham";
        return name;
    }
    static int swapInt(int a){
        a = 10;
        return a;
    }

    public static void main (String[] args){
        String name = "Shivam Bhande";
        System.out.println(swap(name));

//        int b = 20;
//        int c = swapInt(b);
//        System.out.println(c);
    }
}
