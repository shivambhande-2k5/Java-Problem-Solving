package com.CompetativeJava.Basics;

import java.util.Arrays;
import java.util.Scanner;

public class DemoArrays {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        int[] arr = new int[5];
        //OR
        int[] arr1 = {12,13,42,53,63,2,11};

        // int[] arr --> Compile time
        // new int[10] --> Runtime. Creating the object in the heap memory.
        arr[3] = 21;
        for (int i = 0; i < arr.length; i++){
            arr[i] = scanner.nextInt();

        }
        arr[3] = 50;
        System.out.println(Arrays.toString(arr));
    }
}
