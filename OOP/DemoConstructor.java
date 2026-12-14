package com.CompetativeJava.OOP;

import java.util.Arrays;

public class DemoConstructor {
    String name;
    int age;
    float marks;
    String[] random;

    DemoConstructor (String name, int age, float marks, String ...c) {
        this.name = name;
        this.age = age;
        this.marks = marks;
        this.random = c;
    }

    public static void main (String[] args){
        DemoConstructor student1 = new DemoConstructor("Shivam", 21, 90.1f, "a" ,"b", "c");
        DemoConstructor student2 = new DemoConstructor("Shubham", 23, 88f);
        DemoConstructor student3 = new DemoConstructor("Riya", 21, 60.9f);

        System.out.println(student1.name);
        System.out.println(student1.age);
        System.out.println(student1.marks);
        System.out.println(Arrays.toString(student1.random));

        System.out.println(student2.name);
        System.out.println(student2.age);
        System.out.println(student2.marks);

        System.out.println(student3.name);
        System.out.println(student3.age);
        System.out.println(student3.marks);

    }
}
