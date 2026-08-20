package com.yesh.java.number.armstrongnumber;

import java.util.*;

public class ArmStrongNumber_BruteForce {

    public static boolean armStrongNumber(int n){

        int duplicate = n;
        int sum =0;

        while(n>0){

            int last = n%10;
            sum = sum+(last*last*last);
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
