package com.yesh.java.number.divisors;

import java.util.*;

public class Divisors_BruteForce {

    public static void divisor(int number){

        for(int i=1; i<=number;i++){
            if(number%i==0){
                System.out.println(i);
            }
        }
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to find divisor: ");
        int number = sc.nextInt();
        divisor(number);


    }
}
