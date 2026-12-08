package com.CompetativeJava.Basics;

public class Conditionals {
    public static void main(String[] args){

        /*
        if (condition True){
            Do this
        }
        else {
            Do this
        }
        */
        int salary = 35000 ;

        if (salary < 30000){
            salary += 3000;
        }
        else {
            salary += 2000;
        }

        System.out.println(salary);
    }
}
