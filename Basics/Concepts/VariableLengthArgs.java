package com.CompetativeJava.Basics.Concepts;

import java.util.Arrays;

public class VariableLengthArgs {
    public static void main (String[] args){
        method(2,442,52,656,2634,252,767,85243,63);
        multiple (34,41, "Shivam ", "Shubham", "Hero", "Iron Man");
    }

    static void method (int ...i){        // creates an array
        System.out.println(Arrays.toString(i));
    }

    static void multiple (int a , int b , String ...s) {
        System.out.println(a + " " + b);
        System.out.println(Arrays.toString(s));
    }
}
