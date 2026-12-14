package com.CompetativeJava.OOP;

public class DemoObjects {

    String name;     //Instance Variables (Outside methods inside class)
    int age;
    float marks;

    public static void main (String[] args){

        DemoObjects student1 = new DemoObjects(); // Creates Object using new Keyword

        // Yet No values are initialised.
        System.out.println(student1.name);
        System.out.println(student1.age);
        System.out.println(student1.marks);

        // Initialised Values here
        student1.name = "Shivam Bhande";
        student1.age = 21;
        student1.marks = 100;

        System.out.println(student1.name);
        System.out.println(student1.age);
        System.out.println(student1.marks);
    }
}
