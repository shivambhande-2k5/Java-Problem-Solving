package com.CompetativeJava.OOP;

import java.lang.reflect.Array;
import java.util.Arrays;

public class MethodOverLoading {     // Compile Time

    static void method(int a){
        System.out.println("a = " + a);
    }

    static void method(int a , int b){
        System.out.println("a = " + a + " b = " + b);
    }

    static void method(String name, int age) {
        System.out.println("name = " + name + " age = " + age);
    }

    static void method2(String ...names){
        System.out.println("Array of names = " + Arrays.toString(names));
    }

    static void method2(int ...age) {
        System.out.println(Arrays.toString(age));
    }

    public static void main(String[] args){
        method(1);
        method(2,3);
        method("Shubham" ,23);
//        method2();   // variable args (...v) cant be empty while method overloading.
    }
}
