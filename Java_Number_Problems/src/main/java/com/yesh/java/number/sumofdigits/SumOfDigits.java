package com.yesh.java.number.sumofdigits;

import java.util.*;

public class SumOfDigits {

    public static int sumOfDigits(int n) {

        int sum=0;
        while(n>0){
            int rem = n%10;
            sum+=rem;
            n=n/10;
        }
        return sum;
    }

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to find the sum of digits: ");
        int number = sc.nextInt();
        System.out.println(sumOfDigits(number));

    }

}
