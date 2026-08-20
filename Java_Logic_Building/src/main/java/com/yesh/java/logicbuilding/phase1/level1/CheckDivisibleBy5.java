package com.yesh.java.logicbuilding.phase1.level1;

import java.util.Scanner;
//3. Check if a number is divisible by 5
public class CheckDivisibleBy5 {

    public static String isDivisibleBy5(int n){
        if(n%5==0) return "It is Divisible by 5";
        else return "Not Divisible by 5";
    }


    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to check number is divisible by 5: ");
        int number = sc.nextInt();
        System.out.println(isDivisibleBy5(number));

    }
}
