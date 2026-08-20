package com.yesh.java.number.countdigitinnumber;

import java.util.Scanner;

public class CountDigitNumber_StringMethod {


    public static int countDigits(int number){

        if (number == 0)
            return 1;

        return String.valueOf(Math.abs(number)).length();
    }


    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number to count the number of digits: ");
        int number = sc.nextInt();

        System.out.println(countDigits(number));
    }
}
