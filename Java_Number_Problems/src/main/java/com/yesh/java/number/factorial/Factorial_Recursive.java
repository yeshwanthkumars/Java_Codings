package com.yesh.java.number.factorial;

import java.util.Scanner;

public class Factorial_Recursive {

    public static int factorial(int n){

        if(n<0){
            return -1;
        }

        if(n==0 || n==1){
            return 1;
        }

        return n * factorial(n-1);
    }


    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to find factorial: ");
        int n = sc.nextInt();

        System.out.println(factorial(n));

    }
}
