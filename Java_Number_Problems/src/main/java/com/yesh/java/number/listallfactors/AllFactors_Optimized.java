package com.yesh.java.number.listallfactors;

import java.util.Scanner;

public class AllFactors_Optimized {

    public static void factor(int n){

        for(int i=1;i*i<=n;i++){

            if(n%i==0){
                System.out.print(i+" ");

                if(i!=n/i){
                    System.out.print(n/i+" ");
                }
            }
        }
    }


    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to find list of all factors: ");
        int n= sc.nextInt();
        factor(n);

    }
}
