package com.yesh.java.number.factorial;

import java.util.Scanner;

public class Factorial_Iterative {

    public static int factorial(int n){

        if(n<0){
            return -1;
        }
        int fact =1;

        for(int i=1; i<=n;i++){
            fact*=i;
        }

        return fact;
    }


    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to find factorial: ");
        int n = sc.nextInt();

        System.out.println(factorial(n));

    }
}
