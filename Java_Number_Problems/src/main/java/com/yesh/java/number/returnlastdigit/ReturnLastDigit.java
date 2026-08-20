package com.yesh.java.number.returnlastdigit;

import java.util.Scanner;

public class ReturnLastDigit {


    public static int lastDigit(int number){

        return (number%10);

    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number to find last digit: ");
        int number = sc.nextInt();

        System.out.println(lastDigit(number));
    }
}
