package com.yesh.java.logicbuilding.phase1.level1;

import java.util.Scanner;

//4.Check if a number is divisible by both 3 and 5
public class CheckDivisibleBy3and5 {

    public static String isDivisibleBy3and5(int n){
        if(n%5==0 && n%3==0) return "It is Divisible by 3 and 5";
        else return "Not Divisible by 3 and 5";
    }


    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to check number is divisible by 3 and 5: ");
        int number = sc.nextInt();
        System.out.println(isDivisibleBy3and5(number));

    }
}
