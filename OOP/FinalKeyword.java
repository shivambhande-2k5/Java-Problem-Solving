package com.CompetativeJava.OOP;

public class FinalKeyword {

    String name;
    final int BONUS = 2000;   // Cant Change its value
    int salary ;

    FinalKeyword(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    public static void main(String[] args){

        FinalKeyword obj = new FinalKeyword("Shivam", 30000 );
        obj.salary = obj.salary + obj.BONUS;
        System.out.println("Total salary is "+ obj.salary);
    }
}
