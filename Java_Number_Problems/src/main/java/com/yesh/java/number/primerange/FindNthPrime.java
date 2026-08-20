package com.yesh.java.number.primerange;

import java.util.Scanner;

public class FindNthPrime {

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

    public static int nthPrime(int n) {

        if (n <= 0) {
            return -1;
        }

        int count = 0;
        int number = 1;

        while (count < n) {
            number++;
            if (isPrime(number)) {
                count++;
            }
        }
        return number;
    }



    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to find Nth prime numbers: ");
        int number = sc.nextInt();
        System.out.println(nthPrime(number));
    }
}
