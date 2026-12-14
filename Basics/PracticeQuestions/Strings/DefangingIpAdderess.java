package com.CompetativeJava.Basics.PracticeQuestions.Strings;

public class DefangingIpAdderess {

    static String solution(String address){
        String str = address;
        String result = str.replace(".", "[.]");
        return result;
    }
    public static void main(String[] args) {
        String address = "1.1.1.1";
        System.out.println(solution(address));
    }
}
