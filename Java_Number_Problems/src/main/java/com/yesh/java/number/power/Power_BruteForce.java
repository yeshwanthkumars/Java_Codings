package com.yesh.java.number.power;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Power_BruteForce {

    public static Long power(int base, int exponent){

        Long result =1L;

        for(int i=1; i<=exponent;i++){
            result = result*base;
        }

        return result;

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
