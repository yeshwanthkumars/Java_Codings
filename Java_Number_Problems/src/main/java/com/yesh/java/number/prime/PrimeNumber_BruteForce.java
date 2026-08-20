package com.yesh.java.number.prime;

import java.util.Scanner;

public class PrimeNumber_BruteForce {

    public static boolean isPrime(int n){

        for(int i=2; i<=n/2;i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }



    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to find prime or not: ");
        int number = sc.nextInt();
        System.out.println(isPrime(number));

    }
}
