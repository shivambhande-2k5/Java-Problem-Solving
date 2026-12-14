package com.CompetativeJava.Basics;

import java.util.ArrayList;
import java.util.Scanner;

public class TwoDArrayList {
    public static void main (String[] args){

        Scanner scanner = new Scanner(System.in);
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        for (int row = 0; row < 3; row++){
            list.add(new ArrayList<>());
        }

        for (int row = 0; row < 3; row++){
            for (int col = 0; col < 3; col++){
                list.get(row).add(scanner.nextInt());
            }
        }

        System.out.print(list);
    }
}
