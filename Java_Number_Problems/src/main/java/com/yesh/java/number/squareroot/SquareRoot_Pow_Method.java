package com.yesh.java.number.squareroot;

import java.util.*;

public class SquareRoot_Pow_Method {

    public static double squareRoot(int n){
        return Math.sqrt(n);
    }

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to find square root: ");
        int number = sc.nextInt();
        System.out.println(squareRoot(number));

    }
}
