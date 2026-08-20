package com.yesh.java.number.primerange;

import java.util.Scanner;

public class PrimeRange_OptimizedV1 {

    public static void printPrime(int n){

        boolean[] prime = new boolean[n+1];

        for(int i=2; i<=n;i++){
            if(prime[i]==false){
                for(int j=i*2 ; j<=n;j=j+i){
                    prime[j]=true;
                }
            }
        }

        for(int i=2; i<=n;i++){
            if(prime[i]==false){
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
