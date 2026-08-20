package com.yesh.java.number.returnlastdigit;

import java.util.Scanner;

public class RemoveLastDigit {

    public static int removeLastDigit(int number){

        return (number/10);

    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number to remove last digit: ");
        int number = sc.nextInt();

        System.out.println(removeLastDigit(number));
    }
}
