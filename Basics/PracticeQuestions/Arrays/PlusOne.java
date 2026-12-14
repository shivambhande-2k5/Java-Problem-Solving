package com.CompetativeJava.Basics.PracticeQuestions.Arrays;

import java.math.BigDecimal;
import java.util.Arrays;

public class PlusOne {

    static int[] solution(int[] digits) {
        BigDecimal addition = BigDecimal.ZERO;
        BigDecimal plusOne = BigDecimal.ZERO;

        for(int i = 0; i < digits.length; i++){
            addition = addition.multiply(BigDecimal.TEN).add(BigDecimal.valueOf(digits[i]));
        }
        plusOne = addition.add(BigDecimal.ONE);

        String str = plusOne.toString();
        int[] arr = new int[str.length()];

        for (int i = 0; i < arr.length; i++){
            arr[i] = str.charAt(i) - '0';
        }
        return arr;
    }
    public static void main(String[] args) {
        int[] digits = {1,2,3};
        System.out.println(Arrays.toString(solution(digits)));
    }
}
