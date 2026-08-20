package com.yesh.java.number.armstrongnumber;

import java.util.Scanner;

public class ArmStrongNumber_MathPow {

    public static boolean armStrongNumber(int n){

        int duplicate = n;
        double sum =0;
        int digits = String.valueOf(n).length();

        while(n>0){
            int last = n%10;
            sum = sum+Math.pow(last,digits);
            n=n/10;
        }

        return duplicate==sum;
    }

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to check armstrong number: ");
        int number = sc.nextInt();
        System.out.println(armStrongNumber(number));
    }
}
