package com.yesh.java.number.primerange;

import java.util.Scanner;

public class PrimeRange_BruteForce {

    public static boolean isPrime(int n){

        if(n==1){
            return false;
        }

        if(n==2 || n==3){
            return true;
        }

        if(n%2==0 || n%3==0){
            return false;
        }

        for(int i=5; i*i<=n;i=i+6){

            if(n%i==0 || n%(i+2)==0){
                return false;
            }
        }
        return true;
    }

    public static void printPrime(int number){

        for(int i=2; i<=number;i++){
            if(isPrime(i)){
                System.out.println(i);
            }
        }
    }



    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to print prime numbers: ");
        int number = sc.nextInt();
        printPrime(number);
    }
}
