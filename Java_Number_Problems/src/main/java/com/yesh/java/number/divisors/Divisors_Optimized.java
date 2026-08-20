package com.yesh.java.number.divisors;

import java.util.Scanner;

public class Divisors_Optimized {

    public static void divisor(int number){

        int i=0;
        for(i=1; i*i<=number;i++){
            if(number%i==0){
                System.out.println(i);
            }
        }

        for(; i>=1;i--){
            if(number%i==0 && i!=number/i){
                System.out.println(number/i);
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
