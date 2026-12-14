package com.CompetativeJava.OOP;

public class ThisKeyword {

    long userID;
    String firstName;
    String lastName;

    ThisKeyword() {
        this.userID = 24242423;
        this.firstName = "Shubham";
        this.lastName = "Bhande";

    }

    void greet(){
        System.out.println("Welcome to this application " +  firstName);
    }

    public static void main(String[] args){

        ThisKeyword obj1 = new ThisKeyword();
        ThisKeyword obj2 = new ThisKeyword();

        obj1.greet();
        System.out.println(obj2.userID);
        System.out.println(obj2.firstName);
        System.out.println(obj2.lastName);

    }
}
