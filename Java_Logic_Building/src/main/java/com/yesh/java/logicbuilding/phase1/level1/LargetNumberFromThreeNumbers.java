package com.yesh.java.logicbuilding.phase1.level1;

import java.util.Scanner;

//7. Take three numbers and print the largest

public class LargetNumberFromThreeNumbers {

    public static String threeLarget(int a, int b,int c){

        return a > b
                ? (a>c ? a+" Number is greatest." : c+ " Number is greatest.")
                : (b>c ? b+" Number is greatest." : c+ " Number is greatest.")
                ;
    }

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a 1st Number: ");
        int a = sc.nextInt();
        System.out.println("Enter a 2nd Number: ");
        int b = sc.nextInt();
        System.out.println("Enter a 3rd Number: ");
        int c = sc.nextInt();
        System.out.println(threeLarget(a,b,c));



    }
}
