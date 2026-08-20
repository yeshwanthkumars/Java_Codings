package com.yesh.java.number.perfectnumber;

import java.util.Scanner;

public class PerfectNumber_Optimized {

    public static boolean isPerfect(int n){

        int sum=0;

        for(int i=1; i<Math.sqrt(n);i++){
            if(n%i==0){
                sum += i;
                if(n!=n/i){
                    sum+=n/i;
                }
            }
        }

        return sum==n;
    }



    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to check perfect number: ");
        int number = sc.nextInt();
        System.out.println(isPerfect(number));


    }
}
