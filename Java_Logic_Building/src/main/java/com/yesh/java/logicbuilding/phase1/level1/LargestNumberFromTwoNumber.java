package com.yesh.java.logicbuilding.phase1.level1;
import java.util.*;

//6.Take two numbers and print the larger one

public class LargestNumberFromTwoNumber {

    public static String twoLarget(int a, int b){

        return a > b ? a+ " Number is greatest." : b+" Number is greatest.";
    }

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a 1st Number: ");
        int a = sc.nextInt();
        System.out.println("Enter a 2nd Number: ");
        int b = sc.nextInt();
        System.out.println(twoLarget(a,b));



    }

}
