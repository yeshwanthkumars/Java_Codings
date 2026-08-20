package com.yesh.java.logicbuilding.phase1.level1;

import java.util.Scanner;

//2. Check if a number is even or odd
public class EvenOrOdd {

    public static String EvenOrOddNumber(int n){
        if(n%2==0) return "Even";
        else return "Odd";
    }


    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to check even or odd: ");
        int number = sc.nextInt();
        System.out.println(EvenOrOddNumber(number));

    }
}
