package com.yesh.java.number.power;

import java.util.Scanner;

public class Power_MathPower {

    public static double power(int base,int exponent){

        return Math.pow(base,exponent);

    }



    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a base number: ");
        int base = sc.nextInt();

        System.out.println("Enter a exponent number: ");
        int exponent = sc.nextInt();

        System.out.println(power(2,5));
    }
}
