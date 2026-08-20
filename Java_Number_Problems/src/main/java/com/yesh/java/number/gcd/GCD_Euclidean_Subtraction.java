package com.yesh.java.number.gcd;

import java.util.Scanner;

public class GCD_Euclidean_Subtraction {

    public static int gcd(int a, int b){

        a=Math.abs(a);
        b=Math.abs(b);

        while(a!=b){
            if(a>b){
                a=a-b;
            }
            else{
                b=b-a;
            }
        }
        return a;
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
