package com.yesh.java.number.reversenumber;

import java.util.*;

public class ReverseNumber {

    public static void main(String args[]){

        System.out.println("Enter a Number: ");
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        System.out.println("Reversed Number: "+reverseNumber(number));


    }

    public static int reverseNumber(int number){
        int reversed = 0;
        int lastDigit;

        while(number!=0){

            lastDigit = number%10;
            number =number/10;

            // Positive overflow
            if (reversed > Integer.MAX_VALUE / 10 ||
                    (reversed == Integer.MAX_VALUE / 10 && lastDigit > 7)) {
                return 0;
            }

            // Negative overflow
            if (reversed < Integer.MIN_VALUE / 10 ||
                    (reversed == Integer.MIN_VALUE / 10 && lastDigit < -8)) {
                return 0;
            }

            reversed = (reversed*10)+lastDigit;

        }

        return reversed;
    }
}
