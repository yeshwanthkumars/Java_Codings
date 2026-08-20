package com.yesh.java.number.gcd;

import java.util.*;

public class GCD_BruteForce {


    public static int gcd(int a, int b){

        a = Math.abs(a);
        b= Math.abs(b);

        int gcd =1;

        int min = Math.min(a,b);

        for(int i=1; i<=min;i++){

            if(a%i==0 && b%i==0){
                gcd = i;
            }
        }

        return gcd;
    }

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a first number: ");
        int a = sc.nextInt();
        System.out.println("Enter a second number: ");
        int b = sc.nextInt();

        System.out.println(gcd(a,b));

    }
}
