package com.yesh.java.number.countdigitinnumber;

import java.util.Scanner;

import static java.lang.Math.log;

public class CountDigitNumber_LogMethod {

    public static int countDigits(int number){

        if (number == 0)
            return 1;

        return (int)Math.floor(Math.log10(Math.abs(number))) + 1;

    }




    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number to count the number of digits: ");
        int number = sc.nextInt();

        System.out.println(countDigits(number));
    }
}
