package com.yesh.java.number.countdigitinnumber;

import java.util.Scanner;

public class CountDigitInNumber_BruteForce {


    public static int countDigits(int number){

        if(number==0){
            return 1;
        }

        number = Math.abs(number);
        int count =0;

        while(number!=0){
            int last = number%10;
            count++;
            number=number/10;
        }

        return count;

    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number to count the number of digits: ");
        int number = sc.nextInt();

        System.out.println(countDigits(number));
    }
}
