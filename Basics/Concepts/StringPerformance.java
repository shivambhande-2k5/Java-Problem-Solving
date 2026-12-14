package com.CompetativeJava.Basics.Concepts;

public class StringPerformance {
    public static void main(String[] args){

        String series = "";
        for (int i = 0; i<26; i++){
            char ch = (char)('A'+ i);
            System.out.println(ch);
            series += ch;
        }
        System.out.println(series);
    }
}
