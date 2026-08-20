package com.yesh.java.number.countfactors;

import java.util.Scanner;

public class CountFactors_Optimized {

    public static int countFactors(int n){

        int count=0;
        for(int i=1;i*i<=n;i++){

            if(n%i==0){
                count++;
                if(i!=n/i){
                    count++;
                }
            }
        }
        return count;
    }


    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to find count of all factors: ");
        int n= sc.nextInt();
        System.out.println(countFactors(n));

    }
}
