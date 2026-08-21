package com.yesh.java.logicbuilding.phase1.level2;

import java.util.*;

//7. Take two numbers and determine whether both are even, both are odd, or one is even and one is odd.

public class BothEvenBothOddorNot {

    public static void bothEvenOrOdd(int a, int b){

        if(a%2==0 && b%2==0){
            System.out.println("Both are even numbers");
        }
        else if(a%2!=0 && b%2!=0){
            System.out.println("Both are odd numbers");
        }
        else{
            System.out.println("Nither Odd or Even Numbers");
        }

    }



    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a 1st number: ");
        int a = sc.nextInt();
        System.out.println("Enter a 2nd number: ");
        int b = sc.nextInt();
        bothEvenOrOdd(a,b);
    }



}
