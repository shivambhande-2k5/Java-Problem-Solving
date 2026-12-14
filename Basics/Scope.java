package com.CompetativeJava.Basics;

public class Scope {
    public static void main (String[] args){

        int a = 10;
        int b = 50 ;

        {
            // int a = 230;     // Cant initialize the value again to the same variable
            a = 100;            // but value can be changed using reference variable
            System.out.println(a);

            int c = 34;         // Value assigned inside this block is only accessible for this block only.
            System.out.println(c);
        }

        System.out.println(a);
        // System.out.println(c); // cant access the variables defined inside the block

        for (int i = 0; i <= 10; i++){
            System.out.println(i);
//            int a = 45;
            int d = 64 ;
            int e = 29 ;
        }
        //        System.out.println(i);  Cant accessible outside the for loop
        //        System.out.println(d);  Cant accessible outside the for loop
        //        System.out.println(e);  Cant accessible outside the for loop
    }
}
