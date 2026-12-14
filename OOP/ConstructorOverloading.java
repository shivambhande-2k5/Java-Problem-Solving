package com.CompetativeJava.OOP;

public class ConstructorOverloading {

    String name;
    int age;
    float marks;

    ConstructorOverloading() {

        // Calling other constructor using this() keyword
        this("shubham bhande", 23, 76);
    }

    ConstructorOverloading (String name){
        this.name = name;
    }
    ConstructorOverloading (String name, int age){
        this.name = name;
        this.age = age;
    }
    ConstructorOverloading (String name, int age, float marks){
        this.name = name;
        this.age = age;
        this.marks = marks;
    }
    ConstructorOverloading (ConstructorOverloading c){
        this.name = c.name;
        this.age = c.age;
        this.marks = c.marks;
    }

    public static void main(String[] args){
        ConstructorOverloading a = new ConstructorOverloading("Shivam Bhande", 2, 54);
        ConstructorOverloading b = new ConstructorOverloading();

        System.out.println(b.name + " " + b.age + " "+ b.marks);

    }
}
