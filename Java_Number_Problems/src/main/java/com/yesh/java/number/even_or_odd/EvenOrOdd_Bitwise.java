package com.yesh.java.number.even_or_odd;

import java.util.Scanner;

public class EvenOrOdd_Bitwise {

    public static String isEvenOrOdd(int number){

        if((number&1)==0){
            return number+" This Number is Even";
        }
        else{
            return number+" This Number is Odd";
        }

    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number to check Even or Odd: ");
        int number = sc.nextInt();

        System.out.println(isEvenOrOdd(number));
    }
}
